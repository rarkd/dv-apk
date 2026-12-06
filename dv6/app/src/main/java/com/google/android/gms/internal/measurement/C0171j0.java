package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0171j0 extends P implements InterfaceC0185l0 {
    C0171j0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0185l0
    public final void o(Bundle bundle) {
        Parcel parcelA = a();
        S.e(parcelA, bundle);
        f(1, parcelA);
    }
}
