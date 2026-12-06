package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0287z5 implements InterfaceC0280y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1642a = new R2(J2.a("com.google.android.gms.measurement")).a().f("measurement.client.firebase_feature_rollout.v1.enable", true);

    @Override // com.google.android.gms.internal.measurement.InterfaceC0280y5
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0280y5
    public final boolean b() {
        return ((Boolean) f1642a.b()).booleanValue();
    }
}
