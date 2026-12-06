package X;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends G.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Intent f473k;

    b(int i2, int i3, Intent intent) {
        this.f471i = i2;
        this.f472j = i3;
        this.f473k = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f471i);
        G.c.i(parcel, 2, this.f472j);
        G.c.m(parcel, 3, this.f473k, i2, false);
        G.c.b(parcel, iA);
    }
}
