package com.unity3d.player;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    static final boolean a = true;
    static final boolean b;
    static final boolean c;
    static final g d;

    static {
        boolean z = Build.VERSION.SDK_INT >= 23;
        b = z;
        c = Build.VERSION.SDK_INT >= 24;
        d = z ? new j() : null;
    }
}
