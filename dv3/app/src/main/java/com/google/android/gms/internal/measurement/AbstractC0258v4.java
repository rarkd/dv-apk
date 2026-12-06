package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0258v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0251u4 f1603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0251u4 f1604b;

    static {
        C0251u4 c0251u4 = null;
        try {
            c0251u4 = (C0251u4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1603a = c0251u4;
        f1604b = new C0251u4();
    }

    static C0251u4 a() {
        return f1603a;
    }

    static C0251u4 b() {
        return f1604b;
    }
}
