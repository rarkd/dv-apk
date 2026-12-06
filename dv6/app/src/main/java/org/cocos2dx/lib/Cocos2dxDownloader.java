package org.cocos2dx.lib;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.cocos2dx.okhttp3.Call;
import org.cocos2dx.okhttp3.Callback;
import org.cocos2dx.okhttp3.OkHttpClient;
import org.cocos2dx.okhttp3.Request;
import org.cocos2dx.okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class Cocos2dxDownloader {
    private static ConcurrentHashMap<String, Boolean> _resumingSupport = new ConcurrentHashMap<>();
    private int _countOfMaxProcessingTasks;
    private int _id;
    private String _tempFileNameSuffix;
    private OkHttpClient _httpClient = null;
    private ConcurrentHashMap<Integer, Call> _taskMap = new ConcurrentHashMap<>();
    private Queue<Runnable> _taskQueue = new LinkedList();
    private int _runningTaskCount = 0;

    class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3319i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ long f3320j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ long f3321k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f3322l;

        a(int i2, long j2, long j3, long j4) {
            this.f3319i = i2;
            this.f3320j = j2;
            this.f3321k = j3;
            this.f3322l = j4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxDownloader cocos2dxDownloader = Cocos2dxDownloader.this;
            cocos2dxDownloader.nativeOnProgress(cocos2dxDownloader._id, this.f3319i, this.f3320j, this.f3321k, this.f3322l);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3324i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f3325j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f3326k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ byte[] f3327l;

        b(int i2, int i3, String str, byte[] bArr) {
            this.f3324i = i2;
            this.f3325j = i3;
            this.f3326k = str;
            this.f3327l = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxDownloader cocos2dxDownloader = Cocos2dxDownloader.this;
            cocos2dxDownloader.nativeOnFinish(cocos2dxDownloader._id, this.f3324i, this.f3325j, this.f3326k, this.f3327l);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        String f3329i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f3330j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        File f3331k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        File f3332l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f3333m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f3334n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ String f3335o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Cocos2dxDownloader f3336p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String[] f3337q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f3338r;

        class a implements Callback {
            a() {
            }

            @Override // org.cocos2dx.okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                c cVar = c.this;
                cVar.f3336p.onFinish(cVar.f3338r, 0, iOException.toString(), null);
            }

            /* JADX WARN: Code duplicated, block: B:112:? A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:55:0x011f A[Catch: all -> 0x00d0, IOException -> 0x00d3, TryCatch #11 {IOException -> 0x00d3, all -> 0x00d0, blocks: (B:38:0x00c6, B:47:0x00e1, B:49:0x00f0, B:58:0x012b, B:59:0x013c, B:52:0x00fb, B:54:0x0105, B:55:0x011f), top: B:101:0x00c6 }] */
            /* JADX WARN: Code duplicated, block: B:92:0x01dd A[Catch: IOException -> 0x01d9, TRY_LEAVE, TryCatch #0 {IOException -> 0x01d9, blocks: (B:88:0x01d5, B:92:0x01dd), top: B:96:0x01d5 }] */
            /* JADX WARN: Code duplicated, block: B:96:0x01d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // org.cocos2dx.okhttp3.Callback
            public void onResponse(Call call, Response response) throws Throwable {
                Throwable th;
                FileOutputStream fileOutputStream;
                InputStream inputStreamByteStream;
                FileOutputStream fileOutputStream2;
                String str;
                byte[] bArr = new byte[4096];
                InputStream inputStream = null;
                FileOutputStream fileOutputStream3 = null;
                try {
                    try {
                        if (response.code() >= 200 && response.code() <= 206) {
                            long jContentLength = response.body().contentLength();
                            if (c.this.f3334n.length() > 0 && !Cocos2dxDownloader._resumingSupport.containsKey(c.this.f3330j)) {
                                if (jContentLength > 0) {
                                    Cocos2dxDownloader._resumingSupport.put(c.this.f3330j, Boolean.TRUE);
                                } else {
                                    Cocos2dxDownloader._resumingSupport.put(c.this.f3330j, Boolean.FALSE);
                                }
                            }
                            long j2 = c.this.f3333m;
                            inputStreamByteStream = response.body().byteStream();
                            try {
                                if (c.this.f3334n.length() > 0) {
                                    fileOutputStream2 = c.this.f3333m > 0 ? new FileOutputStream(c.this.f3331k, true) : new FileOutputStream(c.this.f3331k, false);
                                    while (true) {
                                        try {
                                            int i2 = inputStreamByteStream.read(bArr);
                                            if (i2 == -1) {
                                                break;
                                            }
                                            long j3 = i2;
                                            long j4 = j2 + j3;
                                            fileOutputStream2.write(bArr, 0, i2);
                                            c cVar = c.this;
                                            fileOutputStream = fileOutputStream2;
                                            long j5 = jContentLength;
                                            try {
                                                cVar.f3336p.onProgress(cVar.f3338r, j3, j4, jContentLength);
                                                jContentLength = j5;
                                                j2 = j4;
                                                fileOutputStream2 = fileOutputStream;
                                            } catch (IOException e2) {
                                                e = e2;
                                                fileOutputStream2 = fileOutputStream;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                th = th;
                                                inputStream = inputStreamByteStream;
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (IOException e3) {
                                                        Log.e("Cocos2dxDownloader", e3.toString());
                                                        throw th;
                                                    }
                                                }
                                                if (fileOutputStream != null) {
                                                    throw th;
                                                }
                                                fileOutputStream.close();
                                                throw th;
                                            }
                                        } catch (IOException e4) {
                                            e = e4;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            fileOutputStream = fileOutputStream2;
                                        }
                                        try {
                                            e.printStackTrace();
                                            c cVar2 = c.this;
                                            cVar2.f3336p.onFinish(cVar2.f3338r, 0, e.toString(), null);
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (fileOutputStream2 != null) {
                                                fileOutputStream2.close();
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            inputStream = inputStreamByteStream;
                                            fileOutputStream = fileOutputStream2;
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (fileOutputStream != null) {
                                                throw th;
                                            }
                                            fileOutputStream.close();
                                            throw th;
                                        }
                                    }
                                    FileOutputStream fileOutputStream4 = fileOutputStream2;
                                    fileOutputStream4.flush();
                                    if (!c.this.f3332l.exists()) {
                                        c cVar3 = c.this;
                                        cVar3.f3331k.renameTo(cVar3.f3332l);
                                        str = null;
                                    } else if (c.this.f3332l.isDirectory()) {
                                        str = null;
                                    } else if (c.this.f3332l.delete()) {
                                        c cVar4 = c.this;
                                        cVar4.f3331k.renameTo(cVar4.f3332l);
                                        str = null;
                                    } else {
                                        str = "Can't remove old file:" + c.this.f3332l.getAbsolutePath();
                                    }
                                    if (str == null) {
                                        c cVar5 = c.this;
                                        cVar5.f3336p.onFinish(cVar5.f3338r, 0, null, null);
                                        c.this.f3336p.runNextTaskIfExists();
                                    } else {
                                        c cVar6 = c.this;
                                        cVar6.f3336p.onFinish(cVar6.f3338r, 0, str, null);
                                    }
                                    fileOutputStream3 = fileOutputStream4;
                                } else {
                                    ByteArrayOutputStream byteArrayOutputStream = jContentLength > 0 ? new ByteArrayOutputStream((int) jContentLength) : new ByteArrayOutputStream(4096);
                                    while (true) {
                                        int i3 = inputStreamByteStream.read(bArr);
                                        if (i3 == -1) {
                                            break;
                                        }
                                        long j6 = i3;
                                        long j7 = j2 + j6;
                                        byteArrayOutputStream.write(bArr, 0, i3);
                                        c cVar7 = c.this;
                                        cVar7.f3336p.onProgress(cVar7.f3338r, j6, j7, jContentLength);
                                        j2 = j7;
                                        jContentLength = jContentLength;
                                    }
                                    c cVar8 = c.this;
                                    cVar8.f3336p.onFinish(cVar8.f3338r, 0, null, byteArrayOutputStream.toByteArray());
                                    c.this.f3336p.runNextTaskIfExists();
                                }
                                if (inputStreamByteStream != null) {
                                    inputStreamByteStream.close();
                                }
                                if (fileOutputStream3 != null) {
                                    fileOutputStream3.close();
                                    return;
                                }
                                return;
                            } catch (IOException e5) {
                                e = e5;
                                fileOutputStream2 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                fileOutputStream = null;
                            }
                        }
                        c cVar9 = c.this;
                        cVar9.f3336p.onFinish(cVar9.f3338r, -2, response.message(), null);
                    } catch (IOException e6) {
                        e = e6;
                        inputStreamByteStream = null;
                        fileOutputStream2 = null;
                    } catch (Throwable th6) {
                        th = th6;
                        fileOutputStream = null;
                    }
                } catch (IOException e7) {
                    Log.e("Cocos2dxDownloader", e7.toString());
                }
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ String f3340i;

            b(String str) {
                this.f3340i = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Cocos2dxDownloader cocos2dxDownloader = c.this.f3336p;
                cocos2dxDownloader.nativeOnFinish(cocos2dxDownloader._id, c.this.f3338r, 0, this.f3340i, null);
            }
        }

        c(String str, String str2, Cocos2dxDownloader cocos2dxDownloader, String[] strArr, int i2) {
            this.f3334n = str;
            this.f3335o = str2;
            this.f3336p = cocos2dxDownloader;
            this.f3337q = strArr;
            this.f3338r = i2;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00d2 A[LOOP:0: B:37:0x00cb->B:39:0x00d2, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:53:0x00e0 A[EDGE_INSN: B:53:0x00e0->B:40:0x00e0 BREAK  A[LOOP:0: B:37:0x00cb->B:39:0x00d2], SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:42:0x00e6, please report this as an issue */
        @Override // java.lang.Runnable
        public void run() {
            Call callNewCall;
            Request.Builder builderUrl;
            int i2;
            String[] strArr;
            if (this.f3334n.length() > 0) {
                try {
                    this.f3329i = new URI(this.f3335o).getHost();
                    File file = new File(this.f3334n + this.f3336p._tempFileNameSuffix);
                    this.f3331k = file;
                    if (!file.isDirectory()) {
                        File parentFile = this.f3331k.getParentFile();
                        if (parentFile.isDirectory() || parentFile.mkdirs()) {
                            File file2 = new File(this.f3334n);
                            this.f3332l = file2;
                            if (!file2.isDirectory()) {
                                long length = this.f3331k.length();
                                this.f3330j = this.f3329i.startsWith("www.") ? this.f3329i.substring(4) : this.f3329i;
                                if (length > 0) {
                                    if (Cocos2dxDownloader._resumingSupport.containsKey(this.f3330j) && ((Boolean) Cocos2dxDownloader._resumingSupport.get(this.f3330j)).booleanValue()) {
                                        this.f3333m = length;
                                    } else {
                                        try {
                                            PrintWriter printWriter = new PrintWriter(this.f3331k);
                                            printWriter.print("");
                                            printWriter.close();
                                        } catch (FileNotFoundException unused) {
                                        }
                                    }
                                }
                                builderUrl = new Request.Builder().url(this.f3335o);
                                i2 = 0;
                                while (true) {
                                    strArr = this.f3337q;
                                    if (i2 < strArr.length / 2) {
                                        break;
                                    }
                                    int i3 = i2 * 2;
                                    builderUrl.addHeader(strArr[i3], strArr[i3 + 1]);
                                    i2++;
                                }
                                if (this.f3333m > 0) {
                                    builderUrl.addHeader("RANGE", "bytes=" + this.f3333m + "-");
                                }
                                callNewCall = this.f3336p._httpClient.newCall(builderUrl.build());
                                callNewCall.enqueue(new a());
                            }
                        }
                    }
                } catch (NullPointerException e2) {
                    e2.printStackTrace();
                } catch (URISyntaxException e3) {
                    e3.printStackTrace();
                }
                callNewCall = null;
            } else {
                builderUrl = new Request.Builder().url(this.f3335o);
                i2 = 0;
                while (true) {
                    strArr = this.f3337q;
                    if (i2 < strArr.length / 2) {
                        break;
                        break;
                    } else {
                        int i4 = i2 * 2;
                        builderUrl.addHeader(strArr[i4], strArr[i4 + 1]);
                        i2++;
                    }
                }
                if (this.f3333m > 0) {
                    builderUrl.addHeader("RANGE", "bytes=" + this.f3333m + "-");
                }
                callNewCall = this.f3336p._httpClient.newCall(builderUrl.build());
                callNewCall.enqueue(new a());
            }
            if (callNewCall != null) {
                this.f3336p._taskMap.put(Integer.valueOf(this.f3338r), callNewCall);
                return;
            }
            Cocos2dxHelper.runOnGLThread(new b("Can't create DownloadTask for " + this.f3335o));
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f3343j;

        d(int i2) {
            this.f3343j = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Map.Entry entry : Cocos2dxDownloader.this._taskMap.entrySet()) {
                Object key = entry.getKey();
                Call call = (Call) entry.getValue();
                if (call != null && Integer.parseInt(key.toString()) == this.f3343j) {
                    call.cancel();
                    Cocos2dxDownloader.this._taskMap.remove(Integer.valueOf(this.f3343j));
                    Cocos2dxDownloader.this.runNextTaskIfExists();
                    return;
                }
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = Cocos2dxDownloader.this._taskMap.entrySet().iterator();
            while (it.hasNext()) {
                Call call = (Call) ((Map.Entry) it.next()).getValue();
                if (call != null) {
                    call.cancel();
                }
            }
        }
    }

    public static void abort(Cocos2dxDownloader cocos2dxDownloader, int i2) {
        Cocos2dxHelper.getActivity().runOnUiThread(cocos2dxDownloader.new d(i2));
    }

    public static void cancelAllRequests(Cocos2dxDownloader cocos2dxDownloader) {
        Cocos2dxHelper.getActivity().runOnUiThread(cocos2dxDownloader.new e());
    }

    public static Cocos2dxDownloader createDownloader(int i2, int i3, String str, int i4) {
        Cocos2dxDownloader cocos2dxDownloader = new Cocos2dxDownloader();
        cocos2dxDownloader._id = i2;
        if (i3 > 0) {
            cocos2dxDownloader._httpClient = new OkHttpClient().newBuilder().followRedirects(true).followSslRedirects(true).callTimeout(i3, TimeUnit.SECONDS).build();
        } else {
            cocos2dxDownloader._httpClient = new OkHttpClient().newBuilder().followRedirects(true).followSslRedirects(true).build();
        }
        cocos2dxDownloader._tempFileNameSuffix = str;
        cocos2dxDownloader._countOfMaxProcessingTasks = i4;
        return cocos2dxDownloader;
    }

    public static void createTask(Cocos2dxDownloader cocos2dxDownloader, int i2, String str, String str2, String[] strArr) {
        cocos2dxDownloader.enqueueTask(new c(str2, str, cocos2dxDownloader, strArr, i2));
    }

    private void enqueueTask(Runnable runnable) {
        synchronized (this._taskQueue) {
            try {
                if (this._runningTaskCount < this._countOfMaxProcessingTasks) {
                    Cocos2dxHelper.getActivity().runOnUiThread(runnable);
                    this._runningTaskCount++;
                } else {
                    this._taskQueue.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFinish(int i2, int i3, String str, byte[] bArr) {
        if (this._taskMap.get(Integer.valueOf(i2)) == null) {
            return;
        }
        this._taskMap.remove(Integer.valueOf(i2));
        this._runningTaskCount--;
        Cocos2dxHelper.runOnGLThread(new b(i2, i3, str, bArr));
        runNextTaskIfExists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(int i2, long j2, long j3, long j4) {
        Cocos2dxHelper.runOnGLThread(new a(i2, j2, j3, j4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runNextTaskIfExists() {
        synchronized (this._taskQueue) {
            while (this._runningTaskCount < this._countOfMaxProcessingTasks && this._taskQueue.size() > 0) {
                try {
                    Cocos2dxHelper.getActivity().runOnUiThread(this._taskQueue.poll());
                    this._runningTaskCount++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    native void nativeOnFinish(int i2, int i3, int i4, String str, byte[] bArr);

    native void nativeOnProgress(int i2, int i3, long j2, long j3, long j4);
}
