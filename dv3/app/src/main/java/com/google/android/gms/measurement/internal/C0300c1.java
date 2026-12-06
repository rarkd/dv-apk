package com.google.android.gms.measurement.internal;

import F.AbstractC0055c;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0300c1 extends AbstractC0055c {
    public C0300c1(Context context, Looper looper, AbstractC0055c.a aVar, AbstractC0055c.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // F.AbstractC0055c
    protected final String E() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // F.AbstractC0055c
    protected final String F() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // F.AbstractC0055c, D.a.f
    public final int p() {
        return 12451000;
    }

    @Override // F.AbstractC0055c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof V.f ? (V.f) iInterfaceQueryLocalInterface : new W0(iBinder);
    }
}
