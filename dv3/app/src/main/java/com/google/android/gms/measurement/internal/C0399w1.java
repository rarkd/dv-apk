package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0399w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final K1 f2540a;

    C0399w1(b4 b4Var) {
        this.f2540a = b4Var.c0();
    }

    final boolean a() {
        try {
            L.d dVarA = L.e.a(this.f2540a.d());
            if (dVarA != null) {
                return dVarA.e("com.android.vending", 128).versionCode >= 80837300;
            }
            this.f2540a.f().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e2) {
            this.f2540a.f().v().b("Failed to retrieve Play Store version for Install Referrer", e2);
            return false;
        }
    }
}
