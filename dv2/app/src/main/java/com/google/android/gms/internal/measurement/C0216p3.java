package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0216p3 implements Comparator {
    C0216p3() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC0278y3 abstractC0278y3 = (AbstractC0278y3) obj;
        AbstractC0278y3 abstractC0278y4 = (AbstractC0278y3) obj2;
        C0209o3 c0209o3 = new C0209o3(abstractC0278y3);
        C0209o3 c0209o4 = new C0209o3(abstractC0278y4);
        while (c0209o3.hasNext() && c0209o4.hasNext()) {
            int iCompareTo = Integer.valueOf(c0209o3.a() & 255).compareTo(Integer.valueOf(c0209o4.a() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(abstractC0278y3.h()).compareTo(Integer.valueOf(abstractC0278y4.h()));
    }
}
