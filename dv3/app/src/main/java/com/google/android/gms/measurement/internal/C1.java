package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.w6;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class C1 implements w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ E1 f1674a;

    C1(E1 e1) {
        this.f1674a = e1;
    }

    @Override // com.google.android.gms.internal.measurement.w6
    public final void a(int i2, String str, List list, boolean z2, boolean z3) {
        C0310e1 c0310e1Q;
        int i3 = i2 - 1;
        if (i3 == 0) {
            c0310e1Q = this.f1674a.f2160a.f().q();
        } else if (i3 != 1) {
            if (i3 == 3) {
                c0310e1Q = this.f1674a.f2160a.f().v();
            } else if (i3 != 4) {
                c0310e1Q = this.f1674a.f2160a.f().u();
            } else if (z2) {
                c0310e1Q = this.f1674a.f2160a.f().y();
            } else {
                c0310e1Q = !z3 ? this.f1674a.f2160a.f().x() : this.f1674a.f2160a.f().w();
            }
        } else if (z2) {
            c0310e1Q = this.f1674a.f2160a.f().t();
        } else {
            c0310e1Q = !z3 ? this.f1674a.f2160a.f().s() : this.f1674a.f2160a.f().r();
        }
        int size = list.size();
        if (size == 1) {
            c0310e1Q.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c0310e1Q.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c0310e1Q.a(str);
        } else {
            c0310e1Q.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
