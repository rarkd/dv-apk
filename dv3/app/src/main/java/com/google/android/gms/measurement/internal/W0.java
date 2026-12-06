package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends com.google.android.gms.internal.measurement.P implements V.f {
    W0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // V.f
    public final List A(String str, String str2, boolean z2, o4 o4Var) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        com.google.android.gms.internal.measurement.S.d(parcelA, z2);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        Parcel parcelE = e(14, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(e4.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // V.f
    public final String B(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        Parcel parcelE = e(11, parcelA);
        String string = parcelE.readString();
        parcelE.recycle();
        return string;
    }

    @Override // V.f
    public final void C(C0392v c0392v, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, c0392v);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(1, parcelA);
    }

    @Override // V.f
    public final void G(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(4, parcelA);
    }

    @Override // V.f
    public final List H(String str, String str2, o4 o4Var) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        Parcel parcelE = e(16, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(C0303d.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // V.f
    public final List K(String str, String str2, String str3) {
        Parcel parcelA = a();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        Parcel parcelE = e(17, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(C0303d.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // V.f
    public final void h(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(18, parcelA);
    }

    @Override // V.f
    public final void i(long j2, String str, String str2, String str3) {
        Parcel parcelA = a();
        parcelA.writeLong(j2);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        f(10, parcelA);
    }

    @Override // V.f
    public final void m(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(6, parcelA);
    }

    @Override // V.f
    public final void n(e4 e4Var, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, e4Var);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(2, parcelA);
    }

    @Override // V.f
    public final void p(C0303d c0303d, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, c0303d);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(12, parcelA);
    }

    @Override // V.f
    public final void r(Bundle bundle, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, bundle);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(19, parcelA);
    }

    @Override // V.f
    public final List s(String str, String str2, String str3, boolean z2) {
        Parcel parcelA = a();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        com.google.android.gms.internal.measurement.S.d(parcelA, z2);
        Parcel parcelE = e(15, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(e4.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // V.f
    public final byte[] x(C0392v c0392v, String str) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, c0392v);
        parcelA.writeString(str);
        Parcel parcelE = e(9, parcelA);
        byte[] bArrCreateByteArray = parcelE.createByteArray();
        parcelE.recycle();
        return bArrCreateByteArray;
    }

    @Override // V.f
    public final void y(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(20, parcelA);
    }
}
