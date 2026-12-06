package com.vuplex.webview;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.Process;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private LocalSocket a;

    public void b() throws IOException {
        String str = "webview_devtools_remote_" + Process.myPid();
        LocalSocket localSocket = new LocalSocket();
        this.a = localSocket;
        localSocket.connect(new LocalSocketAddress(str));
        this.a.setReceiveBufferSize(500000);
        this.a.setSendBufferSize(500000);
    }

    public ArrayList<b> c() {
        return b.a(a("/json/list").a(), this.a);
    }

    private c a() {
        return new c(this.a.getInputStream());
    }

    private c a(String str) throws IOException {
        b("GET " + str + " HTTP/1.1\r\n\r\n");
        return a();
    }

    private void b(String str) throws IOException {
        this.a.getOutputStream().write(str.getBytes());
    }
}
