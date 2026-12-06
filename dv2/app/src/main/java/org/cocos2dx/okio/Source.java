package org.cocos2dx.okio;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface Source extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long read(Buffer buffer, long j2);

    Timeout timeout();
}
