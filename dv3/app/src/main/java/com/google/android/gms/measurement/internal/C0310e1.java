package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0310e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0320g1 f2167d;

    C0310e1(C0320g1 c0320g1, int i2, boolean z2, boolean z3) {
        this.f2167d = c0320g1;
        this.f2164a = i2;
        this.f2165b = z2;
        this.f2166c = z3;
    }

    public final void a(String str) {
        this.f2167d.F(this.f2164a, this.f2165b, this.f2166c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.f2167d.F(this.f2164a, this.f2165b, this.f2166c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.f2167d.F(this.f2164a, this.f2165b, this.f2166c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f2167d.F(this.f2164a, this.f2165b, this.f2166c, str, obj, obj2, obj3);
    }
}
