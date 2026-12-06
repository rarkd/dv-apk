package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
abstract class N3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final L3 f1121a = new M3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final L3 f1122b;

    static {
        L3 l3 = null;
        try {
            l3 = (L3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1122b = l3;
    }

    static L3 a() {
        L3 l3 = f1122b;
        if (l3 != null) {
            return l3;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static L3 b() {
        return f1121a;
    }
}
