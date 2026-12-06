package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class m extends R.a implements IInterface {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int L(M.a aVar, String str, boolean z2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        R.c.c(parcelE, z2);
        Parcel parcelA = a(3, parcelE);
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }

    public final int M(M.a aVar, String str, boolean z2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        R.c.c(parcelE, z2);
        Parcel parcelA = a(5, parcelE);
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }

    public final M.a N(M.a aVar, String str, int i2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        Parcel parcelA = a(2, parcelE);
        M.a aVarE = M.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final M.a O(M.a aVar, String str, int i2, M.a aVar2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        R.c.e(parcelE, aVar2);
        Parcel parcelA = a(8, parcelE);
        M.a aVarE = M.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final M.a P(M.a aVar, String str, int i2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        Parcel parcelA = a(4, parcelE);
        M.a aVarE = M.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final M.a Q(M.a aVar, String str, boolean z2, long j2) {
        Parcel parcelE = e();
        R.c.e(parcelE, aVar);
        parcelE.writeString(str);
        R.c.c(parcelE, z2);
        parcelE.writeLong(j2);
        Parcel parcelA = a(7, parcelE);
        M.a aVarE = M.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final int f() {
        Parcel parcelA = a(6, e());
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }
}
