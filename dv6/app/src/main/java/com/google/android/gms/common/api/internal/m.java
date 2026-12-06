package com.google.android.gms.common.api.internal;

import C.C0040d;
import F.AbstractC0065m;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E.b f920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0040d f921b;

    /* synthetic */ m(E.b bVar, C0040d c0040d, E.m mVar) {
        this.f920a = bVar;
        this.f921b = c0040d;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof m)) {
            m mVar = (m) obj;
            if (AbstractC0065m.a(this.f920a, mVar.f920a) && AbstractC0065m.a(this.f921b, mVar.f921b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0065m.b(this.f920a, this.f921b);
    }

    public final String toString() {
        return AbstractC0065m.c(this).a("key", this.f920a).a("feature", this.f921b).toString();
    }
}
