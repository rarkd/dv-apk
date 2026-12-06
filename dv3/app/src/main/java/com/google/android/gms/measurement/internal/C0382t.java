package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0382t extends G.a implements Iterable {
    public static final Parcelable.Creator<C0382t> CREATOR = new C0387u();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bundle f2480i;

    C0382t(Bundle bundle) {
        this.f2480i = bundle;
    }

    public final int d() {
        return this.f2480i.size();
    }

    public final Bundle h() {
        return new Bundle(this.f2480i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0377s(this);
    }

    final Double j(String str) {
        return Double.valueOf(this.f2480i.getDouble("value"));
    }

    final Long k(String str) {
        return Long.valueOf(this.f2480i.getLong("value"));
    }

    final Object l(String str) {
        return this.f2480i.get(str);
    }

    final String p(String str) {
        return this.f2480i.getString(str);
    }

    public final String toString() {
        return this.f2480i.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.e(parcel, 2, h(), false);
        G.c.b(parcel, iA);
    }
}
