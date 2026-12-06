package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class n extends R.a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final M.a L(M.a aVar, String str, int i2, M.a aVar2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        R.c.e(parcelE, aVar2);
        Parcel parcelA = a(3, parcelE);
        M.a aVarE = M.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final M.a f(M.a aVar, String str, int i2, M.a aVar2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        R.c.e(parcelE, aVar2);
        Parcel parcelA = a(2, parcelE);
        M.a aVarE = M.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }
}
