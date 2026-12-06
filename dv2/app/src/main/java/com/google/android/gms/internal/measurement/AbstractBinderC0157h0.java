package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC0157h0 extends Q implements InterfaceC0164i0 {
    public AbstractBinderC0157h0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC0164i0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC0164i0 ? (InterfaceC0164i0) iInterfaceQueryLocalInterface : new C0150g0(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.Q
    protected final boolean a(int i2, Parcel parcel, Parcel parcel2, int i3) {
        InterfaceC0185l0 c0171j0;
        InterfaceC0185l0 c0171j1 = null;
        InterfaceC0185l0 c0171j2 = null;
        InterfaceC0185l0 c0171j3 = null;
        InterfaceC0185l0 c0171j4 = null;
        InterfaceC0199n0 c0192m0 = null;
        InterfaceC0199n0 c0192m1 = null;
        InterfaceC0199n0 c0192m2 = null;
        InterfaceC0185l0 c0171j5 = null;
        InterfaceC0185l0 c0171j6 = null;
        InterfaceC0185l0 c0171j7 = null;
        InterfaceC0185l0 c0171j8 = null;
        InterfaceC0185l0 c0171j9 = null;
        InterfaceC0185l0 c0171j10 = null;
        InterfaceC0213p0 c0206o0 = null;
        InterfaceC0185l0 c0171j11 = null;
        InterfaceC0185l0 c0171j12 = null;
        InterfaceC0185l0 c0171j13 = null;
        InterfaceC0185l0 c0171j14 = null;
        switch (i2) {
            case 1:
                M.a aVarE = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                C0220q0 c0220q0 = (C0220q0) S.a(parcel, C0220q0.CREATOR);
                long j2 = parcel.readLong();
                S.c(parcel);
                initialize(aVarE, c0220q0, j2);
                break;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) S.a(parcel, Bundle.CREATOR);
                boolean zG = S.g(parcel);
                boolean zG2 = S.g(parcel);
                long j3 = parcel.readLong();
                S.c(parcel);
                logEvent(string, string2, bundle, zG, zG2, j3);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) S.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    c0171j0 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j0 = iInterfaceQueryLocalInterface instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface : new C0171j0(strongBinder);
                }
                long j4 = parcel.readLong();
                S.c(parcel);
                logEventAndBundle(string3, string4, bundle2, c0171j0, j4);
                break;
            case Platform.INFO /* 4 */:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                M.a aVarE2 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                boolean zG3 = S.g(parcel);
                long j5 = parcel.readLong();
                S.c(parcel);
                setUserProperty(string5, string6, aVarE2, zG3, j5);
                break;
            case Platform.WARN /* 5 */:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zG4 = S.g(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j1 = iInterfaceQueryLocalInterface2 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface2 : new C0171j0(strongBinder2);
                }
                S.c(parcel);
                getUserProperties(string7, string8, zG4, c0171j1);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j14 = iInterfaceQueryLocalInterface3 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface3 : new C0171j0(strongBinder3);
                }
                S.c(parcel);
                getMaxUserProperties(string9, c0171j14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j6 = parcel.readLong();
                S.c(parcel);
                setUserId(string10, j6);
                break;
            case 8:
                Bundle bundle3 = (Bundle) S.a(parcel, Bundle.CREATOR);
                long j7 = parcel.readLong();
                S.c(parcel);
                setConditionalUserProperty(bundle3, j7);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) S.a(parcel, Bundle.CREATOR);
                S.c(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j13 = iInterfaceQueryLocalInterface4 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface4 : new C0171j0(strongBinder4);
                }
                S.c(parcel);
                getConditionalUserProperties(string13, string14, c0171j13);
                break;
            case 11:
                boolean zG5 = S.g(parcel);
                long j8 = parcel.readLong();
                S.c(parcel);
                setMeasurementEnabled(zG5, j8);
                break;
            case 12:
                long j9 = parcel.readLong();
                S.c(parcel);
                resetAnalyticsData(j9);
                break;
            case 13:
                long j10 = parcel.readLong();
                S.c(parcel);
                setMinimumSessionDuration(j10);
                break;
            case 14:
                long j11 = parcel.readLong();
                S.c(parcel);
                setSessionTimeoutDuration(j11);
                break;
            case 15:
                M.a aVarE3 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j12 = parcel.readLong();
                S.c(parcel);
                setCurrentScreen(aVarE3, string15, string16, j12);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j12 = iInterfaceQueryLocalInterface5 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface5 : new C0171j0(strongBinder5);
                }
                S.c(parcel);
                getCurrentScreenName(c0171j12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j11 = iInterfaceQueryLocalInterface6 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface6 : new C0171j0(strongBinder6);
                }
                S.c(parcel);
                getCurrentScreenClass(c0171j11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    c0206o0 = iInterfaceQueryLocalInterface7 instanceof InterfaceC0213p0 ? (InterfaceC0213p0) iInterfaceQueryLocalInterface7 : new C0206o0(strongBinder7);
                }
                S.c(parcel);
                setInstanceIdProvider(c0206o0);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j10 = iInterfaceQueryLocalInterface8 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface8 : new C0171j0(strongBinder8);
                }
                S.c(parcel);
                getCachedAppInstanceId(c0171j10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j9 = iInterfaceQueryLocalInterface9 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface9 : new C0171j0(strongBinder9);
                }
                S.c(parcel);
                getAppInstanceId(c0171j9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j8 = iInterfaceQueryLocalInterface10 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface10 : new C0171j0(strongBinder10);
                }
                S.c(parcel);
                getGmpAppId(c0171j8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j7 = iInterfaceQueryLocalInterface11 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface11 : new C0171j0(strongBinder11);
                }
                S.c(parcel);
                generateEventId(c0171j7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j13 = parcel.readLong();
                S.c(parcel);
                beginAdUnitExposure(string17, j13);
                break;
            case 24:
                String string18 = parcel.readString();
                long j14 = parcel.readLong();
                S.c(parcel);
                endAdUnitExposure(string18, j14);
                break;
            case 25:
                M.a aVarE4 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                S.c(parcel);
                onActivityStarted(aVarE4, j15);
                break;
            case 26:
                M.a aVarE5 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                long j16 = parcel.readLong();
                S.c(parcel);
                onActivityStopped(aVarE5, j16);
                break;
            case 27:
                M.a aVarE6 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) S.a(parcel, Bundle.CREATOR);
                long j17 = parcel.readLong();
                S.c(parcel);
                onActivityCreated(aVarE6, bundle5, j17);
                break;
            case 28:
                M.a aVarE7 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                S.c(parcel);
                onActivityDestroyed(aVarE7, j18);
                break;
            case 29:
                M.a aVarE8 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                S.c(parcel);
                onActivityPaused(aVarE8, j19);
                break;
            case 30:
                M.a aVarE9 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                long j20 = parcel.readLong();
                S.c(parcel);
                onActivityResumed(aVarE9, j20);
                break;
            case 31:
                M.a aVarE10 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j6 = iInterfaceQueryLocalInterface12 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface12 : new C0171j0(strongBinder12);
                }
                long j21 = parcel.readLong();
                S.c(parcel);
                onActivitySaveInstanceState(aVarE10, c0171j6, j21);
                break;
            case 32:
                Bundle bundle6 = (Bundle) S.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j5 = iInterfaceQueryLocalInterface13 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface13 : new C0171j0(strongBinder13);
                }
                long j22 = parcel.readLong();
                S.c(parcel);
                performAction(bundle6, c0171j5, j22);
                break;
            case 33:
                int i4 = parcel.readInt();
                String string19 = parcel.readString();
                M.a aVarE11 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                M.a aVarE12 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                M.a aVarE13 = M.a.AbstractBinderC0003a.e(parcel.readStrongBinder());
                S.c(parcel);
                logHealthData(i4, string19, aVarE11, aVarE12, aVarE13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c0192m2 = iInterfaceQueryLocalInterface14 instanceof InterfaceC0199n0 ? (InterfaceC0199n0) iInterfaceQueryLocalInterface14 : new C0192m0(strongBinder14);
                }
                S.c(parcel);
                setEventInterceptor(c0192m2);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c0192m1 = iInterfaceQueryLocalInterface15 instanceof InterfaceC0199n0 ? (InterfaceC0199n0) iInterfaceQueryLocalInterface15 : new C0192m0(strongBinder15);
                }
                S.c(parcel);
                registerOnMeasurementEventListener(c0192m1);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c0192m0 = iInterfaceQueryLocalInterface16 instanceof InterfaceC0199n0 ? (InterfaceC0199n0) iInterfaceQueryLocalInterface16 : new C0192m0(strongBinder16);
                }
                S.c(parcel);
                unregisterOnMeasurementEventListener(c0192m0);
                break;
            case 37:
                HashMap mapB = S.b(parcel);
                S.c(parcel);
                initForTests(mapB);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j4 = iInterfaceQueryLocalInterface17 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface17 : new C0171j0(strongBinder17);
                }
                int i5 = parcel.readInt();
                S.c(parcel);
                getTestFlag(c0171j4, i5);
                break;
            case 39:
                boolean zG6 = S.g(parcel);
                S.c(parcel);
                setDataCollectionEnabled(zG6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j3 = iInterfaceQueryLocalInterface18 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface18 : new C0171j0(strongBinder18);
                }
                S.c(parcel);
                isDataCollectionEnabled(c0171j3);
                break;
            case 41:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) S.a(parcel, Bundle.CREATOR);
                S.c(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j23 = parcel.readLong();
                S.c(parcel);
                clearMeasurementEnabled(j23);
                break;
            case 44:
                Bundle bundle8 = (Bundle) S.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                S.c(parcel);
                setConsent(bundle8, j24);
                break;
            case 45:
                Bundle bundle9 = (Bundle) S.a(parcel, Bundle.CREATOR);
                long j25 = parcel.readLong();
                S.c(parcel);
                setConsentThirdParty(bundle9, j25);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c0171j2 = iInterfaceQueryLocalInterface19 instanceof InterfaceC0185l0 ? (InterfaceC0185l0) iInterfaceQueryLocalInterface19 : new C0171j0(strongBinder19);
                }
                S.c(parcel);
                getSessionId(c0171j2);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
