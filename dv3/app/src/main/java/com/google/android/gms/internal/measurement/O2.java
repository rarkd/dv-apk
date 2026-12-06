package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class O2 extends V2 {
    O2(R2 r2, String str, Boolean bool, boolean z2) {
        super(r2, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.V2
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (AbstractC0242t2.f1566c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (AbstractC0242t2.f1567d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.c() + ": " + ((String) obj));
        return null;
    }
}
