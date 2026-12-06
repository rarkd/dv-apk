package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0192m0 extends P implements InterfaceC0199n0 {
    C0192m0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0199n0
    public final int d() {
        Parcel parcelE = e(2, a());
        int i2 = parcelE.readInt();
        parcelE.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0199n0
    public final void j(String str, String str2, Bundle bundle, long j2) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        S.e(parcelA, bundle);
        parcelA.writeLong(j2);
        f(1, parcelA);
    }
}
