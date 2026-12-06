package com.vuplex.webview;

import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes.dex */
public class f {
    g a;

    public f(g gVar) {
        this.a = gVar;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        this.a.handleBridgeMessage(str);
    }
}
