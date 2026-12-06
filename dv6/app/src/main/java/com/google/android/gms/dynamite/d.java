package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class d implements DynamiteModule.b {
    d() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0008b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0008b c0008b = new DynamiteModule.b.C0008b();
        int iB = aVar.b(context, str, true);
        c0008b.f971b = iB;
        if (iB != 0) {
            c0008b.f972c = 1;
        } else {
            int iA = aVar.a(context, str);
            c0008b.f970a = iA;
            if (iA != 0) {
                c0008b.f972c = -1;
            }
        }
        return c0008b;
    }
}
