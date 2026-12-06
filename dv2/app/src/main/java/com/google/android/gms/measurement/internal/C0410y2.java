package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0410y2 implements i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ J2 f2567a;

    C0410y2(J2 j2) {
        this.f2567a = j2;
    }

    @Override // com.google.android.gms.measurement.internal.i4
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f2567a.r("auto", "_err", bundle);
        } else {
            this.f2567a.t("auto", "_err", bundle, str);
        }
    }
}
