package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0170j implements r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Double f1444i;

    public C0170j(Double d2) {
        if (d2 == null) {
            this.f1444i = Double.valueOf(Double.NaN);
        } else {
            this.f1444i = d2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        return new C0170j(this.f1444i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0170j) {
            return this.f1444i.equals(((C0170j) obj).f1444i);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        return this.f1444i;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        if (Double.isNaN(this.f1444i.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(this.f1444i.doubleValue())) {
            return this.f1444i.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalA = AbstractC0163i.a(BigDecimal.valueOf(this.f1444i.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalA.scale() > 0 ? bigDecimalA.precision() : bigDecimalA.scale()) - 1);
        String str = decimalFormat.format(bigDecimalA);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i2 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i2 >= 0 || i2 <= -7) && (i2 < 0 || i2 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalA.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return this.f1444i.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        boolean z2 = false;
        if (!Double.isNaN(this.f1444i.doubleValue()) && this.f1444i.doubleValue() != 0.0d) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        if ("toString".equals(str)) {
            return new C0253v(g());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", g(), str));
    }

    public final String toString() {
        return g();
    }
}
