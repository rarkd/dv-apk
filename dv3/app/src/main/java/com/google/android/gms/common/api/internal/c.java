package com.google.android.gms.common.api.internal;

import C.C0040d;
import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0040d[] f888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f890c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private E.i f891a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0040d[] f893c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f892b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f894d = 0;

        /* synthetic */ a(E.w wVar) {
        }

        public c a() {
            AbstractC0066n.b(this.f891a != null, "execute parameter required");
            return new s(this, this.f893c, this.f892b, this.f894d);
        }

        public a b(E.i iVar) {
            this.f891a = iVar;
            return this;
        }

        public a c(boolean z2) {
            this.f892b = z2;
            return this;
        }

        public a d(C0040d... c0040dArr) {
            this.f893c = c0040dArr;
            return this;
        }
    }

    protected c(C0040d[] c0040dArr, boolean z2, int i2) {
        this.f888a = c0040dArr;
        boolean z3 = false;
        if (c0040dArr != null && z2) {
            z3 = true;
        }
        this.f889b = z3;
        this.f890c = i2;
    }

    public static a a() {
        return new a(null);
    }

    protected abstract void b(D.a.b bVar, Z.j jVar);

    public boolean c() {
        return this.f889b;
    }

    public final int d() {
        return this.f890c;
    }

    public final C0040d[] e() {
        return this.f888a;
    }
}
