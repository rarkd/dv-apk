package com.vuplex.android_websockets;

import android.net.LocalSocket;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public class b extends Socket {
    private LocalSocket a;

    public b(LocalSocket localSocket) {
        this.a = localSocket;
    }

    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // java.net.Socket
    public InputStream getInputStream() {
        return this.a.getInputStream();
    }

    @Override // java.net.Socket
    public OutputStream getOutputStream() {
        return this.a.getOutputStream();
    }
}
