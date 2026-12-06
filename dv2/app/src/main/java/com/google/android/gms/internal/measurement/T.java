package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class T extends P implements V {
    T(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final Bundle v(Bundle bundle) {
        Parcel parcelA = a();
        S.e(parcelA, bundle);
        Parcel parcelE = e(1, parcelA);
        Bundle bundle2 = (Bundle) S.a(parcelE, Bundle.CREATOR);
        parcelE.recycle();
        return bundle2;
    }
}
