package com.google.android.gms.common.api.internal;

import C.C0038b;
import F.AbstractC0055c;
import F.C0057e;
import F.C0064l;
import F.C0067o;
import F.C0068p;
import Z.AbstractC0091i;
import Z.InterfaceC0086d;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
final class q implements InterfaceC0086d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E.b f933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f935e;

    q(b bVar, int i2, E.b bVar2, long j2, long j3, String str, String str2) {
        this.f931a = bVar;
        this.f932b = i2;
        this.f933c = bVar2;
        this.f934d = j2;
        this.f935e = j3;
    }

    static q b(b bVar, int i2, E.b bVar2) {
        boolean zJ;
        if (!bVar.f()) {
            return null;
        }
        C0068p c0068pA = C0067o.b().a();
        if (c0068pA == null) {
            zJ = true;
        } else {
            if (!c0068pA.h()) {
                return null;
            }
            zJ = c0068pA.j();
            l lVarW = bVar.w(bVar2);
            if (lVarW != null) {
                if (!(lVarW.u() instanceof AbstractC0055c)) {
                    return null;
                }
                AbstractC0055c abstractC0055c = (AbstractC0055c) lVarW.u();
                if (abstractC0055c.J() && !abstractC0055c.a()) {
                    C0057e c0057eC = c(lVarW, abstractC0055c, i2);
                    if (c0057eC == null) {
                        return null;
                    }
                    lVarW.F();
                    zJ = c0057eC.k();
                }
            }
        }
        return new q(bVar, i2, bVar2, zJ ? System.currentTimeMillis() : 0L, zJ ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static C0057e c(l lVar, AbstractC0055c abstractC0055c, int i2) {
        int[] iArrG;
        int[] iArrH;
        C0057e c0057eH = abstractC0055c.H();
        if (c0057eH == null || !c0057eH.j() || ((iArrG = c0057eH.g()) != null ? !J.b.b(iArrG, i2) : !((iArrH = c0057eH.h()) == null || !J.b.b(iArrH, i2))) || lVar.s() >= c0057eH.d()) {
            return null;
        }
        return c0057eH;
    }

    @Override // Z.InterfaceC0086d
    public final void a(AbstractC0091i abstractC0091i) {
        l lVarW;
        int iK;
        int i2;
        int i3;
        int i4;
        int iD;
        long j2;
        long jCurrentTimeMillis;
        int iElapsedRealtime;
        if (this.f931a.f()) {
            C0068p c0068pA = C0067o.b().a();
            if ((c0068pA == null || c0068pA.h()) && (lVarW = this.f931a.w(this.f933c)) != null && (lVarW.u() instanceof AbstractC0055c)) {
                AbstractC0055c abstractC0055c = (AbstractC0055c) lVarW.u();
                boolean zJ = this.f934d > 0;
                int iZ = abstractC0055c.z();
                if (c0068pA != null) {
                    zJ &= c0068pA.j();
                    int iD2 = c0068pA.d();
                    int iG = c0068pA.g();
                    iK = c0068pA.k();
                    if (abstractC0055c.J() && !abstractC0055c.a()) {
                        C0057e c0057eC = c(lVarW, abstractC0055c, this.f932b);
                        if (c0057eC == null) {
                            return;
                        }
                        boolean z2 = c0057eC.k() && this.f934d > 0;
                        iG = c0057eC.d();
                        zJ = z2;
                    }
                    i2 = iD2;
                    i3 = iG;
                } else {
                    iK = 0;
                    i2 = 5000;
                    i3 = 100;
                }
                b bVar = this.f931a;
                if (abstractC0091i.m()) {
                    i4 = 0;
                    iD = 0;
                } else {
                    if (abstractC0091i.k()) {
                        i4 = 100;
                    } else {
                        Exception excH = abstractC0091i.h();
                        if (excH instanceof D.b) {
                            Status statusA = ((D.b) excH).a();
                            int iG2 = statusA.g();
                            C0038b c0038bD = statusA.d();
                            iD = c0038bD == null ? -1 : c0038bD.d();
                            i4 = iG2;
                        } else {
                            i4 = 101;
                        }
                    }
                    iD = -1;
                }
                if (zJ) {
                    long j3 = this.f934d;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j2 = j3;
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f935e);
                } else {
                    j2 = 0;
                    jCurrentTimeMillis = 0;
                    iElapsedRealtime = -1;
                }
                bVar.E(new C0064l(this.f932b, i4, iD, j2, jCurrentTimeMillis, null, null, iZ, iElapsedRealtime), iK, i2, i3);
            }
        }
    }
}
