package B;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: B.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0033a extends G.a {
    public static final Parcelable.Creator<C0033a> CREATOR = new C0036d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Intent f22i;

    public C0033a(Intent intent) {
        this.f22i = intent;
    }

    public Intent d() {
        return this.f22i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.m(parcel, 1, this.f22i, i2, false);
        G.c.b(parcel, iA);
    }
}
