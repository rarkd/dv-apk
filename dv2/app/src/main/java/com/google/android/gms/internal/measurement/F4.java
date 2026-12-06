package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
abstract class F4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final E4 f1042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final E4 f1043b;

    static {
        E4 e4 = null;
        try {
            e4 = (E4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1042a = e4;
        f1043b = new E4();
    }

    static E4 a() {
        return f1042a;
    }

    static E4 b() {
        return f1043b;
    }
}
