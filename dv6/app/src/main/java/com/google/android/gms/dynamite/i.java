package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class i implements DynamiteModule.b {
    i() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c A[DONT_INVERT, PHI: r4
  0x001c: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0008b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0008b c0008b = new DynamiteModule.b.C0008b();
        c0008b.f970a = aVar.a(context, str);
        int iB = aVar.b(context, str, true);
        c0008b.f971b = iB;
        int i2 = c0008b.f970a;
        if (i2 == 0) {
            i2 = 0;
            if (iB == 0) {
                c0008b.f972c = 0;
            } else if (iB >= i2) {
                c0008b.f972c = 1;
            } else {
                c0008b.f972c = -1;
            }
        } else if (iB >= i2) {
            c0008b.f972c = 1;
        } else {
            c0008b.f972c = -1;
        }
        return c0008b;
    }
}
