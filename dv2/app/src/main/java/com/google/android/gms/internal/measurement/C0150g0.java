package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0150g0 extends P implements InterfaceC0164i0 {
    C0150g0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void beginAdUnitExposure(String str, long j2) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeLong(j2);
        f(23, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        S.e(parcelA, bundle);
        f(9, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void endAdUnitExposure(String str, long j2) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeLong(j2);
        f(24, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void generateEventId(InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        S.f(parcelA, interfaceC0185l0);
        f(22, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void getCachedAppInstanceId(InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        S.f(parcelA, interfaceC0185l0);
        f(19, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void getConditionalUserProperties(String str, String str2, InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        S.f(parcelA, interfaceC0185l0);
        f(10, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void getCurrentScreenClass(InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        S.f(parcelA, interfaceC0185l0);
        f(17, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void getCurrentScreenName(InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        S.f(parcelA, interfaceC0185l0);
        f(16, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void getGmpAppId(InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        S.f(parcelA, interfaceC0185l0);
        f(21, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void getMaxUserProperties(String str, InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        S.f(parcelA, interfaceC0185l0);
        f(6, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void getUserProperties(String str, String str2, boolean z2, InterfaceC0185l0 interfaceC0185l0) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        S.d(parcelA, z2);
        S.f(parcelA, interfaceC0185l0);
        f(5, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void initialize(M.a aVar, C0220q0 c0220q0, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        S.e(parcelA, c0220q0);
        parcelA.writeLong(j2);
        f(1, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z3, long j2) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        S.e(parcelA, bundle);
        S.d(parcelA, z2);
        S.d(parcelA, z3);
        parcelA.writeLong(j2);
        f(2, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void logHealthData(int i2, String str, M.a aVar, M.a aVar2, M.a aVar3) {
        Parcel parcelA = a();
        parcelA.writeInt(5);
        parcelA.writeString(str);
        S.f(parcelA, aVar);
        S.f(parcelA, aVar2);
        S.f(parcelA, aVar3);
        f(33, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void onActivityCreated(M.a aVar, Bundle bundle, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        S.e(parcelA, bundle);
        parcelA.writeLong(j2);
        f(27, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void onActivityDestroyed(M.a aVar, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        parcelA.writeLong(j2);
        f(28, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void onActivityPaused(M.a aVar, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        parcelA.writeLong(j2);
        f(29, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void onActivityResumed(M.a aVar, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        parcelA.writeLong(j2);
        f(30, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void onActivitySaveInstanceState(M.a aVar, InterfaceC0185l0 interfaceC0185l0, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        S.f(parcelA, interfaceC0185l0);
        parcelA.writeLong(j2);
        f(31, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void onActivityStarted(M.a aVar, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        parcelA.writeLong(j2);
        f(25, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void onActivityStopped(M.a aVar, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        parcelA.writeLong(j2);
        f(26, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void setConditionalUserProperty(Bundle bundle, long j2) {
        Parcel parcelA = a();
        S.e(parcelA, bundle);
        parcelA.writeLong(j2);
        f(8, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void setCurrentScreen(M.a aVar, String str, String str2, long j2) {
        Parcel parcelA = a();
        S.f(parcelA, aVar);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeLong(j2);
        f(15, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void setDataCollectionEnabled(boolean z2) {
        Parcel parcelA = a();
        S.d(parcelA, z2);
        f(39, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public final void setUserProperty(String str, String str2, M.a aVar, boolean z2, long j2) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        S.f(parcelA, aVar);
        S.d(parcelA, z2);
        parcelA.writeLong(j2);
        f(4, parcelA);
    }
}
