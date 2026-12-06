package org.cocos2dx.okio;

import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes.dex */
public final class DeflaterSink implements Sink {
    private boolean closed;
    private final Deflater deflater;
    private final BufferedSink sink;

    public DeflaterSink(Sink sink, Deflater deflater) {
        this(Okio.buffer(sink), deflater);
    }

    @IgnoreJRERequirement
    private void deflate(boolean z2) {
        f fVarWritableSegment;
        int iDeflate;
        Buffer buffer = this.sink.buffer();
        while (true) {
            fVarWritableSegment = buffer.writableSegment(1);
            if (z2) {
                Deflater deflater = this.deflater;
                byte[] bArr = fVarWritableSegment.f3766a;
                int i2 = fVarWritableSegment.f3768c;
                iDeflate = deflater.deflate(bArr, i2, 8192 - i2, 2);
            } else {
                Deflater deflater2 = this.deflater;
                byte[] bArr2 = fVarWritableSegment.f3766a;
                int i3 = fVarWritableSegment.f3768c;
                iDeflate = deflater2.deflate(bArr2, i3, 8192 - i3);
            }
            if (iDeflate > 0) {
                fVarWritableSegment.f3768c += iDeflate;
                buffer.size += (long) iDeflate;
                this.sink.emitCompleteSegments();
            } else if (this.deflater.needsInput()) {
                break;
            }
        }
        if (fVarWritableSegment.f3767b == fVarWritableSegment.f3768c) {
            buffer.head = fVarWritableSegment.b();
            g.a(fVarWritableSegment);
        }
    }

    @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        finishDeflate();
        th = null;
        try {
            this.deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.sink.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.closed = true;
        if (th != null) {
            i.f(th);
        }
    }

    void finishDeflate() {
        this.deflater.finish();
        deflate(false);
    }

    @Override // org.cocos2dx.okio.Sink, java.io.Flushable
    public void flush() {
        deflate(true);
        this.sink.flush();
    }

    @Override // org.cocos2dx.okio.Sink
    public Timeout timeout() {
        return this.sink.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.sink + ")";
    }

    @Override // org.cocos2dx.okio.Sink
    public void write(Buffer buffer, long j2) {
        i.b(buffer.size, 0L, j2);
        while (j2 > 0) {
            f fVar = buffer.head;
            int iMin = (int) Math.min(j2, fVar.f3768c - fVar.f3767b);
            this.deflater.setInput(fVar.f3766a, fVar.f3767b, iMin);
            deflate(false);
            long j3 = iMin;
            buffer.size -= j3;
            int i2 = fVar.f3767b + iMin;
            fVar.f3767b = i2;
            if (i2 == fVar.f3768c) {
                buffer.head = fVar.b();
                g.a(fVar);
            }
            j2 -= j3;
        }
    }

    DeflaterSink(BufferedSink bufferedSink, Deflater deflater) {
        if (bufferedSink == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.sink = bufferedSink;
        this.deflater = deflater;
    }
}
