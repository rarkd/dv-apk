package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0156h implements r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r f1435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f1436j;

    public C0156h(String str) {
        this.f1435i = r.f1537a;
        this.f1436j = str;
    }

    public final r a() {
        return this.f1435i;
    }

    public final String b() {
        return this.f1436j;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        return new C0156h(this.f1436j, this.f1435i.d());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0156h)) {
            return false;
        }
        C0156h c0156h = (C0156h) obj;
        return this.f1436j.equals(c0156h.f1436j) && this.f1435i.equals(c0156h.f1435i);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return (this.f1436j.hashCode() * 31) + this.f1435i.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public C0156h(String str, r rVar) {
        this.f1435i = rVar;
        this.f1436j = str;
    }
}
