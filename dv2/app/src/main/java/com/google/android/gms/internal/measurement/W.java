package com.google.android.gms.internal.measurement;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f1336a;

    static {
        f1336a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
