package org.cocos2dx.okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.cocos2dx.okhttp3.Protocol;
import org.cocos2dx.okhttp3.internal.NamedRunnable;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.platform.Platform;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSink;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Connection implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    private static final ExecutorService listenerExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Http2Connection", true));
    private boolean awaitingPong;
    long bytesLeftInWriteWindow;
    final boolean client;
    final Set<Integer> currentPushRequests;
    final String hostname;
    int lastGoodStreamId;
    final Listener listener;
    int nextStreamId;
    final Settings peerSettings;
    private final ExecutorService pushExecutor;
    final PushObserver pushObserver;
    final h readerRunnable;
    boolean shutdown;
    final Socket socket;
    final org.cocos2dx.okhttp3.internal.http2.c writer;
    private final ScheduledExecutorService writerExecutor;
    final Map<Integer, Http2Stream> streams = new LinkedHashMap();
    long unacknowledgedBytesRead = 0;
    Settings okHttpSettings = new Settings();

    public static abstract class Listener {
        public static final Listener REFUSE_INCOMING_STREAMS = new a();

        class a extends Listener {
            a() {
            }

            @Override // org.cocos2dx.okhttp3.internal.http2.Http2Connection.Listener
            public void onStream(Http2Stream http2Stream) {
                http2Stream.close(ErrorCode.REFUSED_STREAM);
            }
        }

        public void onSettings(Http2Connection http2Connection) {
        }

        public abstract void onStream(Http2Stream http2Stream);
    }

    class a extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3589i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ ErrorCode f3590j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i2, ErrorCode errorCode) {
            super(str, objArr);
            this.f3589i = i2;
            this.f3590j = errorCode;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        public void execute() {
            try {
                Http2Connection.this.writeSynReset(this.f3589i, this.f3590j);
            } catch (IOException unused) {
                Http2Connection.this.failConnection();
            }
        }
    }

    class b extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3592i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ long f3593j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i2, long j2) {
            super(str, objArr);
            this.f3592i = i2;
            this.f3593j = j2;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        public void execute() {
            try {
                Http2Connection.this.writer.x(this.f3592i, this.f3593j);
            } catch (IOException unused) {
                Http2Connection.this.failConnection();
            }
        }
    }

    class c extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3595i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ List f3596j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Object[] objArr, int i2, List list) {
            super(str, objArr);
            this.f3595i = i2;
            this.f3596j = list;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        public void execute() {
            if (Http2Connection.this.pushObserver.onRequest(this.f3595i, this.f3596j)) {
                try {
                    Http2Connection.this.writer.t(this.f3595i, ErrorCode.CANCEL);
                    synchronized (Http2Connection.this) {
                        try {
                            Http2Connection.this.currentPushRequests.remove(Integer.valueOf(this.f3595i));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    class d extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3598i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ List f3599j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f3600k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i2, List list, boolean z2) {
            super(str, objArr);
            this.f3598i = i2;
            this.f3599j = list;
            this.f3600k = z2;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        public void execute() {
            boolean zOnHeaders = Http2Connection.this.pushObserver.onHeaders(this.f3598i, this.f3599j, this.f3600k);
            if (zOnHeaders) {
                try {
                    Http2Connection.this.writer.t(this.f3598i, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zOnHeaders || this.f3600k) {
                synchronized (Http2Connection.this) {
                    try {
                        Http2Connection.this.currentPushRequests.remove(Integer.valueOf(this.f3598i));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    class e extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3602i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Buffer f3603j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f3604k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f3605l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Object[] objArr, int i2, Buffer buffer, int i3, boolean z2) {
            super(str, objArr);
            this.f3602i = i2;
            this.f3603j = buffer;
            this.f3604k = i3;
            this.f3605l = z2;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        public void execute() {
            try {
                boolean zOnData = Http2Connection.this.pushObserver.onData(this.f3602i, this.f3603j, this.f3604k, this.f3605l);
                if (zOnData) {
                    Http2Connection.this.writer.t(this.f3602i, ErrorCode.CANCEL);
                }
                if (zOnData || this.f3605l) {
                    synchronized (Http2Connection.this) {
                        Http2Connection.this.currentPushRequests.remove(Integer.valueOf(this.f3602i));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    class f extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3607i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ ErrorCode f3608j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i2, ErrorCode errorCode) {
            super(str, objArr);
            this.f3607i = i2;
            this.f3608j = errorCode;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        public void execute() {
            Http2Connection.this.pushObserver.onReset(this.f3607i, this.f3608j);
            synchronized (Http2Connection.this) {
                Http2Connection.this.currentPushRequests.remove(Integer.valueOf(this.f3607i));
            }
        }
    }

    final class g extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final boolean f3610i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final int f3611j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final int f3612k;

        g(boolean z2, int i2, int i3) {
            super("OkHttp %s ping %08x%08x", Http2Connection.this.hostname, Integer.valueOf(i2), Integer.valueOf(i3));
            this.f3610i = z2;
            this.f3611j = i2;
            this.f3612k = i3;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        public void execute() {
            Http2Connection.this.writePing(this.f3610i, this.f3611j, this.f3612k);
        }
    }

    class h extends NamedRunnable implements org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final org.cocos2dx.okhttp3.internal.http2.b f3614i;

        class a extends NamedRunnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Http2Stream f3616i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, Http2Stream http2Stream) {
                super(str, objArr);
                this.f3616i = http2Stream;
            }

            @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
            public void execute() {
                try {
                    Http2Connection.this.listener.onStream(this.f3616i);
                } catch (IOException e2) {
                    Platform.get().log(4, "Http2Connection.Listener failure for " + Http2Connection.this.hostname, e2);
                    try {
                        this.f3616i.close(ErrorCode.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        class b extends NamedRunnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ boolean f3618i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ Settings f3619j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str, Object[] objArr, boolean z2, Settings settings) {
                super(str, objArr);
                this.f3618i = z2;
                this.f3619j = settings;
            }

            @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
            public void execute() {
                h.this.k(this.f3618i, this.f3619j);
            }
        }

        class c extends NamedRunnable {
            c(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
            public void execute() {
                Http2Connection http2Connection = Http2Connection.this;
                http2Connection.listener.onSettings(http2Connection);
            }
        }

        h(org.cocos2dx.okhttp3.internal.http2.b bVar) {
            super("OkHttp %s", Http2Connection.this.hostname);
            this.f3614i = bVar;
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void a(boolean z2, int i2, int i3, List list) {
            if (Http2Connection.this.pushedStream(i2)) {
                Http2Connection.this.pushHeadersLater(i2, list, z2);
                return;
            }
            synchronized (Http2Connection.this) {
                try {
                    Http2Stream stream = Http2Connection.this.getStream(i2);
                    if (stream != null) {
                        stream.receiveHeaders(list);
                        if (z2) {
                            stream.receiveFin();
                            return;
                        }
                        return;
                    }
                    Http2Connection http2Connection = Http2Connection.this;
                    if (http2Connection.shutdown) {
                        return;
                    }
                    if (i2 <= http2Connection.lastGoodStreamId) {
                        return;
                    }
                    if (i2 % 2 == http2Connection.nextStreamId % 2) {
                        return;
                    }
                    Http2Stream http2Stream = new Http2Stream(i2, Http2Connection.this, Http2Connection.$assertionsDisabled, z2, Util.toHeaders(list));
                    Http2Connection http2Connection2 = Http2Connection.this;
                    http2Connection2.lastGoodStreamId = i2;
                    http2Connection2.streams.put(Integer.valueOf(i2), http2Stream);
                    Http2Connection.listenerExecutor.execute(new a("OkHttp %s stream %d", new Object[]{Http2Connection.this.hostname, Integer.valueOf(i2)}, http2Stream));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void b() {
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void c(int i2, long j2) {
            if (i2 == 0) {
                synchronized (Http2Connection.this) {
                    Http2Connection http2Connection = Http2Connection.this;
                    http2Connection.bytesLeftInWriteWindow += j2;
                    http2Connection.notifyAll();
                }
                return;
            }
            Http2Stream stream = Http2Connection.this.getStream(i2);
            if (stream != null) {
                synchronized (stream) {
                    stream.addBytesToWriteWindow(j2);
                }
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void d(boolean z2, Settings settings) {
            try {
                Http2Connection.this.writerExecutor.execute(new b("OkHttp %s ACK Settings", new Object[]{Http2Connection.this.hostname}, z2, settings));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void e(int i2, int i3, List list) {
            Http2Connection.this.pushRequestLater(i3, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        protected void execute() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.f3614i.f(this);
                        while (this.f3614i.e(Http2Connection.$assertionsDisabled, this)) {
                        }
                        ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                        try {
                            errorCode2 = ErrorCode.CANCEL;
                            Http2Connection.this.close(errorCode3, errorCode2);
                            errorCode = errorCode3;
                        } catch (IOException unused) {
                            errorCode2 = ErrorCode.PROTOCOL_ERROR;
                            Http2Connection http2Connection = Http2Connection.this;
                            http2Connection.close(errorCode2, errorCode2);
                            errorCode = http2Connection;
                        }
                    } catch (IOException unused2) {
                    } catch (Throwable th) {
                        th = th;
                        errorCode = errorCode2;
                        try {
                            Http2Connection.this.close(errorCode, errorCode2);
                        } catch (IOException unused3) {
                        }
                        Util.closeQuietly(this.f3614i);
                        throw th;
                    }
                    Util.closeQuietly(this.f3614i);
                } catch (Throwable th2) {
                    th = th2;
                    Http2Connection.this.close(errorCode, errorCode2);
                    Util.closeQuietly(this.f3614i);
                    throw th;
                }
            } catch (IOException unused4) {
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void f(int i2, ErrorCode errorCode, ByteString byteString) {
            Http2Stream[] http2StreamArr;
            byteString.size();
            synchronized (Http2Connection.this) {
                http2StreamArr = (Http2Stream[]) Http2Connection.this.streams.values().toArray(new Http2Stream[Http2Connection.this.streams.size()]);
                Http2Connection.this.shutdown = true;
            }
            for (Http2Stream http2Stream : http2StreamArr) {
                if (http2Stream.getId() > i2 && http2Stream.isLocallyInitiated()) {
                    http2Stream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.removeStream(http2Stream.getId());
                }
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void g(int i2, ErrorCode errorCode) {
            if (Http2Connection.this.pushedStream(i2)) {
                Http2Connection.this.pushResetLater(i2, errorCode);
                return;
            }
            Http2Stream http2StreamRemoveStream = Http2Connection.this.removeStream(i2);
            if (http2StreamRemoveStream != null) {
                http2StreamRemoveStream.receiveRstStream(errorCode);
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void h(boolean z2, int i2, int i3) {
            if (!z2) {
                try {
                    Http2Connection.this.writerExecutor.execute(Http2Connection.this.new g(true, i2, i3));
                } catch (RejectedExecutionException unused) {
                }
            } else {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.awaitingPong = Http2Connection.$assertionsDisabled;
                    Http2Connection.this.notifyAll();
                }
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void i(int i2, int i3, int i4, boolean z2) {
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.b.InterfaceC0023b
        public void j(boolean z2, int i2, BufferedSource bufferedSource, int i3) throws IOException {
            if (Http2Connection.this.pushedStream(i2)) {
                Http2Connection.this.pushDataLater(i2, bufferedSource, i3, z2);
                return;
            }
            Http2Stream stream = Http2Connection.this.getStream(i2);
            if (stream == null) {
                Http2Connection.this.writeSynResetLater(i2, ErrorCode.PROTOCOL_ERROR);
                long j2 = i3;
                Http2Connection.this.updateConnectionFlowControl(j2);
                bufferedSource.skip(j2);
                return;
            }
            stream.receiveData(bufferedSource, i3);
            if (z2) {
                stream.receiveFin();
            }
        }

        void k(boolean z2, Settings settings) {
            Http2Stream[] http2StreamArr;
            long j2;
            synchronized (Http2Connection.this.writer) {
                synchronized (Http2Connection.this) {
                    try {
                        int initialWindowSize = Http2Connection.this.peerSettings.getInitialWindowSize();
                        if (z2) {
                            Http2Connection.this.peerSettings.clear();
                        }
                        Http2Connection.this.peerSettings.merge(settings);
                        int initialWindowSize2 = Http2Connection.this.peerSettings.getInitialWindowSize();
                        http2StreamArr = null;
                        if (initialWindowSize2 == -1 || initialWindowSize2 == initialWindowSize) {
                            j2 = 0;
                        } else {
                            j2 = initialWindowSize2 - initialWindowSize;
                            if (!Http2Connection.this.streams.isEmpty()) {
                                http2StreamArr = (Http2Stream[]) Http2Connection.this.streams.values().toArray(new Http2Stream[Http2Connection.this.streams.size()]);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    Http2Connection http2Connection = Http2Connection.this;
                    http2Connection.writer.a(http2Connection.peerSettings);
                } catch (IOException unused) {
                    Http2Connection.this.failConnection();
                }
            }
            if (http2StreamArr != null) {
                for (Http2Stream http2Stream : http2StreamArr) {
                    synchronized (http2Stream) {
                        http2Stream.addBytesToWriteWindow(j2);
                    }
                }
            }
            Http2Connection.listenerExecutor.execute(new c("OkHttp %s settings", Http2Connection.this.hostname));
        }
    }

    Http2Connection(Builder builder) {
        Settings settings = new Settings();
        this.peerSettings = settings;
        this.currentPushRequests = new LinkedHashSet();
        this.pushObserver = builder.pushObserver;
        boolean z2 = builder.client;
        this.client = z2;
        this.listener = builder.listener;
        int i2 = z2 ? 1 : 2;
        this.nextStreamId = i2;
        if (z2) {
            this.nextStreamId = i2 + 2;
        }
        if (z2) {
            this.okHttpSettings.set(7, OKHTTP_CLIENT_WINDOW_SIZE);
        }
        String str = builder.hostname;
        this.hostname = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, Util.threadFactory(Util.format("OkHttp %s Writer", str), $assertionsDisabled));
        this.writerExecutor = scheduledThreadPoolExecutor;
        if (builder.pingIntervalMillis != 0) {
            g gVar = new g($assertionsDisabled, 0, 0);
            int i3 = builder.pingIntervalMillis;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(gVar, i3, i3, TimeUnit.MILLISECONDS);
        }
        this.pushExecutor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory(Util.format("OkHttp %s Push Observer", str), true));
        settings.set(7, 65535);
        settings.set(5, 16384);
        this.bytesLeftInWriteWindow = settings.getInitialWindowSize();
        this.socket = builder.socket;
        this.writer = new org.cocos2dx.okhttp3.internal.http2.c(builder.sink, z2);
        this.readerRunnable = new h(new org.cocos2dx.okhttp3.internal.http2.b(builder.source, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failConnection() {
        try {
            ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
            close(errorCode, errorCode);
        } catch (IOException unused) {
        }
    }

    private synchronized void pushExecutorExecute(NamedRunnable namedRunnable) {
        if (!isShutdown()) {
            this.pushExecutor.execute(namedRunnable);
        }
    }

    synchronized void awaitPong() {
        while (this.awaitingPong) {
            wait();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        close(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    public void flush() {
        this.writer.flush();
    }

    public Protocol getProtocol() {
        return Protocol.HTTP_2;
    }

    synchronized Http2Stream getStream(int i2) {
        return this.streams.get(Integer.valueOf(i2));
    }

    public synchronized boolean isShutdown() {
        return this.shutdown;
    }

    public synchronized int maxConcurrentStreams() {
        return this.peerSettings.getMaxConcurrentStreams(Integer.MAX_VALUE);
    }

    public Http2Stream newStream(List<Header> list, boolean z2) {
        return newStream(0, list, z2);
    }

    public synchronized int openStreamCount() {
        return this.streams.size();
    }

    void pushDataLater(int i2, BufferedSource bufferedSource, int i3, boolean z2) throws IOException {
        Buffer buffer = new Buffer();
        long j2 = i3;
        bufferedSource.require(j2);
        bufferedSource.read(buffer, j2);
        if (buffer.size() == j2) {
            pushExecutorExecute(new e("OkHttp %s Push Data[%s]", new Object[]{this.hostname, Integer.valueOf(i2)}, i2, buffer, i3, z2));
            return;
        }
        throw new IOException(buffer.size() + " != " + i3);
    }

    void pushHeadersLater(int i2, List<Header> list, boolean z2) {
        try {
            pushExecutorExecute(new d("OkHttp %s Push Headers[%s]", new Object[]{this.hostname, Integer.valueOf(i2)}, i2, list, z2));
        } catch (RejectedExecutionException unused) {
        }
    }

    void pushRequestLater(int i2, List<Header> list) {
        synchronized (this) {
            try {
                if (this.currentPushRequests.contains(Integer.valueOf(i2))) {
                    writeSynResetLater(i2, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                this.currentPushRequests.add(Integer.valueOf(i2));
                try {
                    pushExecutorExecute(new c("OkHttp %s Push Request[%s]", new Object[]{this.hostname, Integer.valueOf(i2)}, i2, list));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void pushResetLater(int i2, ErrorCode errorCode) {
        pushExecutorExecute(new f("OkHttp %s Push Reset[%s]", new Object[]{this.hostname, Integer.valueOf(i2)}, i2, errorCode));
    }

    public Http2Stream pushStream(int i2, List<Header> list, boolean z2) {
        if (this.client) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        return newStream(i2, list, z2);
    }

    boolean pushedStream(int i2) {
        if (i2 == 0 || (i2 & 1) != 0) {
            return $assertionsDisabled;
        }
        return true;
    }

    synchronized Http2Stream removeStream(int i2) {
        Http2Stream http2StreamRemove;
        http2StreamRemove = this.streams.remove(Integer.valueOf(i2));
        notifyAll();
        return http2StreamRemove;
    }

    public void setSettings(Settings settings) {
        synchronized (this.writer) {
            synchronized (this) {
                if (this.shutdown) {
                    throw new ConnectionShutdownException();
                }
                this.okHttpSettings.merge(settings);
            }
            this.writer.u(settings);
        }
    }

    public void shutdown(ErrorCode errorCode) {
        synchronized (this.writer) {
            synchronized (this) {
                if (this.shutdown) {
                    return;
                }
                this.shutdown = true;
                this.writer.o(this.lastGoodStreamId, errorCode, Util.EMPTY_BYTE_ARRAY);
            }
        }
    }

    public void start() {
        start(true);
    }

    synchronized void updateConnectionFlowControl(long j2) {
        long j3 = this.unacknowledgedBytesRead + j2;
        this.unacknowledgedBytesRead = j3;
        if (j3 >= this.okHttpSettings.getInitialWindowSize() / 2) {
            writeWindowUpdateLater(0, this.unacknowledgedBytesRead);
            this.unacknowledgedBytesRead = 0L;
        }
    }

    public void writeData(int i2, boolean z2, Buffer buffer, long j2) {
        long j3;
        int iMin;
        long j4;
        if (j2 == 0) {
            this.writer.f(z2, i2, buffer, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j3 = this.bytesLeftInWriteWindow;
                            if (j3 <= 0) {
                                if (!this.streams.containsKey(Integer.valueOf(i2))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j2, j3), this.writer.q());
                j4 = iMin;
                this.bytesLeftInWriteWindow -= j4;
            }
            j2 -= j4;
            this.writer.f((z2 && j2 == 0) ? true : $assertionsDisabled, i2, buffer, iMin);
        }
    }

    void writePing(boolean z2, int i2, int i3) {
        boolean z3;
        if (!z2) {
            synchronized (this) {
                z3 = this.awaitingPong;
                this.awaitingPong = true;
            }
            if (z3) {
                failConnection();
                return;
            }
        }
        try {
            this.writer.r(z2, i2, i3);
        } catch (IOException unused) {
            failConnection();
        }
    }

    void writePingAndAwaitPong() {
        writePing($assertionsDisabled, 1330343787, -257978967);
        awaitPong();
    }

    void writeSynReply(int i2, boolean z2, List<Header> list) {
        this.writer.v(z2, i2, list);
    }

    void writeSynReset(int i2, ErrorCode errorCode) {
        this.writer.t(i2, errorCode);
    }

    void writeSynResetLater(int i2, ErrorCode errorCode) {
        try {
            this.writerExecutor.execute(new a("OkHttp %s stream %d", new Object[]{this.hostname, Integer.valueOf(i2)}, i2, errorCode));
        } catch (RejectedExecutionException unused) {
        }
    }

    void writeWindowUpdateLater(int i2, long j2) {
        try {
            this.writerExecutor.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.hostname, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    private Http2Stream newStream(int i2, List<Header> list, boolean z2) {
        int i3;
        Http2Stream http2Stream;
        boolean z3;
        boolean z4 = !z2;
        synchronized (this.writer) {
            try {
                synchronized (this) {
                    try {
                        if (this.nextStreamId > 1073741823) {
                            shutdown(ErrorCode.REFUSED_STREAM);
                        }
                        if (this.shutdown) {
                            throw new ConnectionShutdownException();
                        }
                        i3 = this.nextStreamId;
                        this.nextStreamId = i3 + 2;
                        http2Stream = new Http2Stream(i3, this, z4, $assertionsDisabled, null);
                        z3 = (!z2 || this.bytesLeftInWriteWindow == 0 || http2Stream.bytesLeftInWriteWindow == 0) ? true : $assertionsDisabled;
                        if (http2Stream.isOpen()) {
                            this.streams.put(Integer.valueOf(i3), http2Stream);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 == 0) {
                    this.writer.w(z4, i3, i2, list);
                } else {
                    if (this.client) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    this.writer.s(i2, i3, list);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z3) {
            this.writer.flush();
        }
        return http2Stream;
    }

    void close(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        Http2Stream[] http2StreamArr = null;
        try {
            shutdown(errorCode);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            try {
                if (!this.streams.isEmpty()) {
                    http2StreamArr = (Http2Stream[]) this.streams.values().toArray(new Http2Stream[this.streams.size()]);
                    this.streams.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.close(errorCode2);
                } catch (IOException e3) {
                    if (e != null) {
                        e = e3;
                    }
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException e4) {
            if (e == null) {
                e = e4;
            }
        }
        try {
            this.socket.close();
        } catch (IOException e5) {
            e = e5;
        }
        this.writerExecutor.shutdown();
        this.pushExecutor.shutdown();
        if (e != null) {
            throw e;
        }
    }

    void start(boolean z2) {
        if (z2) {
            this.writer.e();
            this.writer.u(this.okHttpSettings);
            int initialWindowSize = this.okHttpSettings.getInitialWindowSize();
            if (initialWindowSize != 65535) {
                this.writer.x(0, initialWindowSize - 65535);
            }
        }
        new Thread(this.readerRunnable).start();
    }

    public static class Builder {
        boolean client;
        String hostname;
        int pingIntervalMillis;
        BufferedSink sink;
        Socket socket;
        BufferedSource source;
        Listener listener = Listener.REFUSE_INCOMING_STREAMS;
        PushObserver pushObserver = PushObserver.CANCEL;

        public Builder(boolean z2) {
            this.client = z2;
        }

        public Http2Connection build() {
            return new Http2Connection(this);
        }

        public Builder listener(Listener listener) {
            this.listener = listener;
            return this;
        }

        public Builder pingIntervalMillis(int i2) {
            this.pingIntervalMillis = i2;
            return this;
        }

        public Builder pushObserver(PushObserver pushObserver) {
            this.pushObserver = pushObserver;
            return this;
        }

        public Builder socket(Socket socket) {
            return socket(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), Okio.buffer(Okio.source(socket)), Okio.buffer(Okio.sink(socket)));
        }

        public Builder socket(Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink) {
            this.socket = socket;
            this.hostname = str;
            this.source = bufferedSource;
            this.sink = bufferedSink;
            return this;
        }
    }
}
