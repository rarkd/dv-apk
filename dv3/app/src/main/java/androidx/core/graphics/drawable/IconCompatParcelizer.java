package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f634a = aVar.p(iconCompat.f634a, 1);
        iconCompat.f636c = aVar.j(iconCompat.f636c, 2);
        iconCompat.f637d = aVar.r(iconCompat.f637d, 3);
        iconCompat.f638e = aVar.p(iconCompat.f638e, 4);
        iconCompat.f639f = aVar.p(iconCompat.f639f, 5);
        iconCompat.f640g = (ColorStateList) aVar.r(iconCompat.f640g, 6);
        iconCompat.f642i = aVar.t(iconCompat.f642i, 7);
        iconCompat.i();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.j(aVar.f());
        int i2 = iconCompat.f634a;
        if (-1 != i2) {
            aVar.F(i2, 1);
        }
        byte[] bArr = iconCompat.f636c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f637d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i3 = iconCompat.f638e;
        if (i3 != 0) {
            aVar.F(i3, 4);
        }
        int i4 = iconCompat.f639f;
        if (i4 != 0) {
            aVar.F(i4, 5);
        }
        ColorStateList colorStateList = iconCompat.f640g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f642i;
        if (str != null) {
            aVar.J(str, 7);
        }
    }
}
