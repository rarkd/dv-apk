package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class D implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC0177k f1011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ R1 f1012b;

    D(AbstractC0177k abstractC0177k, R1 r1) {
        this.f1011a = abstractC0177k;
        this.f1012b = r1;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        r rVar = (r) obj;
        r rVar2 = (r) obj2;
        AbstractC0177k abstractC0177k = this.f1011a;
        R1 r1 = this.f1012b;
        if (rVar instanceof C0260w) {
            return !(rVar2 instanceof C0260w) ? 1 : 0;
        }
        if (rVar2 instanceof C0260w) {
            return -1;
        }
        return abstractC0177k == null ? rVar.g().compareTo(rVar2.g()) : (int) AbstractC0235s2.a(abstractC0177k.a(r1, Arrays.asList(rVar, rVar2)).f().doubleValue());
    }
}
