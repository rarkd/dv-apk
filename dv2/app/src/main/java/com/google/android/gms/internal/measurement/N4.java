package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class N4 extends AbstractC0177k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ B5 f1123k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N4(C0124c5 c0124c5, String str, B5 b5) {
        super("getValue");
        this.f1123k = b5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        AbstractC0235s2.h("getValue", 2, list);
        r rVarB = r1.b((r) list.get(0));
        r rVarB2 = r1.b((r) list.get(1));
        String strH = this.f1123k.h(rVarB.g());
        return strH != null ? new C0253v(strH) : rVarB2;
    }
}
