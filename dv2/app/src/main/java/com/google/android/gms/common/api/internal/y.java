package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: loaded from: classes.dex */
final class y extends E.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z f949b;

    y(z zVar, Dialog dialog) {
        this.f949b = zVar;
        this.f948a = dialog;
    }

    @Override // E.o
    public final void a() {
        this.f949b.f951j.o();
        if (this.f948a.isShowing()) {
            this.f948a.dismiss();
        }
    }
}
