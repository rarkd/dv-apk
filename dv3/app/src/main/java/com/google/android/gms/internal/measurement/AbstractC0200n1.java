package com.google.android.gms.internal.measurement;

import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0200n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final X3 f1464a = new C0186l1();

    public static int a(int i2) {
        switch (i2) {
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                return 1;
            case 1:
                return 2;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                return 3;
            case 3:
                return 4;
            case Platform.INFO /* 4 */:
                return 5;
            case Platform.WARN /* 5 */:
                return 6;
            case 6:
                return 7;
            default:
                return 0;
        }
    }
}
