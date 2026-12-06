package org.cocos2dx.lib;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CountDownLatch f3475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f3476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f3477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f3478l;

    b(CountDownLatch countDownLatch, boolean[] zArr, int i2, String str) {
        this.f3475i = countDownLatch;
        this.f3476j = zArr;
        this.f3477k = i2;
        this.f3478l = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3476j[0] = Cocos2dxWebViewHelper._shouldStartLoading(this.f3477k, this.f3478l);
        this.f3475i.countDown();
    }
}
