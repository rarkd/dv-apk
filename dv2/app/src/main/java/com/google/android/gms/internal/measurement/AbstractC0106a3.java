package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0106a3 implements Serializable {
    AbstractC0106a3() {
    }

    public static AbstractC0106a3 c() {
        return Y2.f1346i;
    }

    public static AbstractC0106a3 d(Object obj) {
        return new C0114b3(obj);
    }

    public abstract Object a();

    public abstract boolean b();
}
