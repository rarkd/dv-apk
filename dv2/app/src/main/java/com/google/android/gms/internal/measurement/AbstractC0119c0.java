package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0119c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Z f1381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Z f1382b;

    static {
        C0111b0 c0111b0 = new C0111b0(null);
        f1381a = c0111b0;
        f1382b = c0111b0;
    }

    public static Z a() {
        return f1382b;
    }
}
