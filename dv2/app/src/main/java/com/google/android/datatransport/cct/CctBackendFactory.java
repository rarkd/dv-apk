package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p013n.h;
import p013n.m;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements p013n.d {
    @Override // p013n.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
