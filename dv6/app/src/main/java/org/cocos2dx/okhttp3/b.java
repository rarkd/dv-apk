package org.cocos2dx.okhttp3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.cocos2dx.okhttp3.internal.NamedRunnable;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.cache.CacheInterceptor;
import org.cocos2dx.okhttp3.internal.connection.ConnectInterceptor;
import org.cocos2dx.okhttp3.internal.connection.StreamAllocation;
import org.cocos2dx.okhttp3.internal.http.BridgeInterceptor;
import org.cocos2dx.okhttp3.internal.http.CallServerInterceptor;
import org.cocos2dx.okhttp3.internal.http.RealInterceptorChain;
import org.cocos2dx.okhttp3.internal.http.RetryAndFollowUpInterceptor;
import org.cocos2dx.okhttp3.internal.platform.Platform;
import org.cocos2dx.okio.AsyncTimeout;
import org.cocos2dx.okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
final class b implements Call {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final OkHttpClient f3531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final RetryAndFollowUpInterceptor f3532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final AsyncTimeout f3533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private EventListener f3534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Request f3535m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f3536n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3537o;

    class a extends AsyncTimeout {
        a() {
        }

        @Override // org.cocos2dx.okio.AsyncTimeout
        protected void timedOut() {
            b.this.cancel();
        }
    }

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.b$b, reason: collision with other inner class name */
    final class C0021b extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Callback f3539i;

        C0021b(Callback callback) {
            super("OkHttp %s", b.this.i());
            this.f3539i = callback;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        protected void execute() {
            Throwable th;
            boolean z2;
            IOException e2;
            b.this.f3533k.enter();
            try {
                try {
                    z2 = true;
                    try {
                        this.f3539i.onResponse(b.this, b.this.d());
                    } catch (IOException e3) {
                        e2 = e3;
                        IOException iOExceptionK = b.this.k(e2);
                        if (z2) {
                            Platform.get().log(4, "Callback failure for " + b.this.l(), iOExceptionK);
                        } else {
                            b.this.f3534l.callFailed(b.this, iOExceptionK);
                            this.f3539i.onFailure(b.this, iOExceptionK);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        b.this.cancel();
                        if (!z2) {
                            this.f3539i.onFailure(b.this, new IOException("canceled due to " + th));
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                    e2 = e4;
                    z2 = false;
                } catch (Throwable th3) {
                    th = th3;
                    z2 = false;
                }
                b.this.f3531i.dispatcher().finished(this);
            } catch (Throwable th4) {
                b.this.f3531i.dispatcher().finished(this);
                throw th4;
            }
        }

        void k(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e2) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e2);
                    b.this.f3534l.callFailed(b.this, interruptedIOException);
                    this.f3539i.onFailure(b.this, interruptedIOException);
                    b.this.f3531i.dispatcher().finished(this);
                }
            } catch (Throwable th) {
                b.this.f3531i.dispatcher().finished(this);
                throw th;
            }
        }

        b l() {
            return b.this;
        }

        String m() {
            return b.this.f3535m.url().host();
        }
    }

    private b(OkHttpClient okHttpClient, Request request, boolean z2) {
        this.f3531i = okHttpClient;
        this.f3535m = request;
        this.f3536n = z2;
        this.f3532j = new RetryAndFollowUpInterceptor(okHttpClient, z2);
        a aVar = new a();
        this.f3533k = aVar;
        aVar.timeout(okHttpClient.callTimeoutMillis(), TimeUnit.MILLISECONDS);
    }

    private void b() {
        this.f3532j.setCallStackTrace(Platform.get().getStackTraceForCloseable("response.body().close()"));
    }

    static b g(OkHttpClient okHttpClient, Request request, boolean z2) {
        b bVar = new b(okHttpClient, request, z2);
        bVar.f3534l = okHttpClient.eventListenerFactory().create(bVar);
        return bVar;
    }

    @Override // org.cocos2dx.okhttp3.Call
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b mo0clone() {
        return g(this.f3531i, this.f3535m, this.f3536n);
    }

    @Override // org.cocos2dx.okhttp3.Call
    public void cancel() {
        this.f3532j.cancel();
    }

    Response d() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f3531i.interceptors());
        arrayList.add(this.f3532j);
        arrayList.add(new BridgeInterceptor(this.f3531i.cookieJar()));
        arrayList.add(new CacheInterceptor(this.f3531i.internalCache()));
        arrayList.add(new ConnectInterceptor(this.f3531i));
        if (!this.f3536n) {
            arrayList.addAll(this.f3531i.networkInterceptors());
        }
        arrayList.add(new CallServerInterceptor(this.f3536n));
        Response responseProceed = new RealInterceptorChain(arrayList, null, null, null, 0, this.f3535m, this, this.f3534l, this.f3531i.connectTimeoutMillis(), this.f3531i.readTimeoutMillis(), this.f3531i.writeTimeoutMillis()).proceed(this.f3535m);
        if (!this.f3532j.isCanceled()) {
            return responseProceed;
        }
        Util.closeQuietly(responseProceed);
        throw new IOException("Canceled");
    }

    @Override // org.cocos2dx.okhttp3.Call
    public void enqueue(Callback callback) {
        synchronized (this) {
            if (this.f3537o) {
                throw new IllegalStateException("Already Executed");
            }
            this.f3537o = true;
        }
        b();
        this.f3534l.callStart(this);
        this.f3531i.dispatcher().enqueue(new C0021b(callback));
    }

    @Override // org.cocos2dx.okhttp3.Call
    public Response execute() {
        synchronized (this) {
            if (this.f3537o) {
                throw new IllegalStateException("Already Executed");
            }
            this.f3537o = true;
        }
        b();
        this.f3533k.enter();
        this.f3534l.callStart(this);
        try {
            try {
                this.f3531i.dispatcher().executed(this);
                Response responseD = d();
                if (responseD == null) {
                    throw new IOException("Canceled");
                }
                this.f3531i.dispatcher().finished(this);
                return responseD;
            } catch (IOException e2) {
                IOException iOExceptionK = k(e2);
                this.f3534l.callFailed(this, iOExceptionK);
                throw iOExceptionK;
            }
        } catch (Throwable th) {
            this.f3531i.dispatcher().finished(this);
            throw th;
        }
        this.f3531i.dispatcher().finished(this);
        throw th;
    }

    String i() {
        return this.f3535m.url().redact();
    }

    @Override // org.cocos2dx.okhttp3.Call
    public boolean isCanceled() {
        return this.f3532j.isCanceled();
    }

    @Override // org.cocos2dx.okhttp3.Call
    public synchronized boolean isExecuted() {
        return this.f3537o;
    }

    StreamAllocation j() {
        return this.f3532j.streamAllocation();
    }

    IOException k(IOException iOException) {
        if (!this.f3533k.exit()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    String l() {
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "canceled " : "");
        sb.append(this.f3536n ? "web socket" : "call");
        sb.append(" to ");
        sb.append(i());
        return sb.toString();
    }

    @Override // org.cocos2dx.okhttp3.Call
    public Request request() {
        return this.f3535m;
    }

    @Override // org.cocos2dx.okhttp3.Call
    public Timeout timeout() {
        return this.f3533k;
    }
}
