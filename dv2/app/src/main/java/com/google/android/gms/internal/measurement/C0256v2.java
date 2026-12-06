package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0256v2 extends S2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0122c3 f1601b;

    C0256v2(Context context, InterfaceC0122c3 interfaceC0122c3) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.f1600a = context;
        this.f1601b = interfaceC0122c3;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final Context a() {
        return this.f1600a;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final InterfaceC0122c3 b() {
        return this.f1601b;
    }

    public final boolean equals(Object obj) {
        InterfaceC0122c3 interfaceC0122c3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof S2) {
            S2 s2 = (S2) obj;
            if (this.f1600a.equals(s2.a()) && ((interfaceC0122c3 = this.f1601b) != null ? interfaceC0122c3.equals(s2.b()) : s2.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f1600a.hashCode() ^ 1000003) * 1000003;
        InterfaceC0122c3 interfaceC0122c3 = this.f1601b;
        return iHashCode ^ (interfaceC0122c3 == null ? 0 : interfaceC0122c3.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f1600a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f1601b) + "}";
    }
}
