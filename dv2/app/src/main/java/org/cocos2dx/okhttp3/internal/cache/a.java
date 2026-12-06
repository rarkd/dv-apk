package org.cocos2dx.okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.ForwardingSink;
import org.cocos2dx.okio.Sink;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends ForwardingSink {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3563i;

    a(Sink sink) {
        super(sink);
    }

    protected abstract void a(IOException iOException);

    @Override // org.cocos2dx.okio.ForwardingSink, org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f3563i) {
            return;
        }
        try {
            super.close();
        } catch (IOException e2) {
            this.f3563i = true;
            a(e2);
        }
    }

    @Override // org.cocos2dx.okio.ForwardingSink, org.cocos2dx.okio.Sink, java.io.Flushable
    public void flush() {
        if (this.f3563i) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e2) {
            this.f3563i = true;
            a(e2);
        }
    }

    @Override // org.cocos2dx.okio.ForwardingSink, org.cocos2dx.okio.Sink
    public void write(Buffer buffer, long j2) throws EOFException {
        if (this.f3563i) {
            buffer.skip(j2);
            return;
        }
        try {
            super.write(buffer, j2);
        } catch (IOException e2) {
            this.f3563i = true;
            a(e2);
        }
    }
}
