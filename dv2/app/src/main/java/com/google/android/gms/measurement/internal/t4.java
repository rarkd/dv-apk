package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.C0104a1;
import com.google.android.gms.internal.measurement.C0120c1;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class t4 extends u4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0104a1 f2508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ C0293b f2509h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t4(C0293b c0293b, String str, int i2, C0104a1 c0104a1) {
        super(str, i2);
        this.f2509h = c0293b;
        this.f2508g = c0104a1;
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final int a() {
        return this.f2508g.E();
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final boolean b() {
        return this.f2508g.Q();
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:108:0x030d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0313  */
    /* JADX WARN: Code duplicated, block: B:112:0x031b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0327  */
    /* JADX WARN: Code duplicated, block: B:121:0x0388 A[EDGE_INSN: B:121:0x0388->B:124:0x03e0 BREAK  A[LOOP:0: B:40:0x0121->B:45:0x0156]] */
    /* JADX WARN: Code duplicated, block: B:122:0x03b4 A[EDGE_INSN: B:122:0x03b4->B:124:0x03e0 BREAK  A[LOOP:0: B:40:0x0121->B:45:0x0156]] */
    /* JADX WARN: Code duplicated, block: B:157:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x029f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x03e0 A[EDGE_INSN: B:175:0x03e0->B:124:0x03e0 BREAK  A[LOOP:0: B:40:0x0121->B:45:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x03e0 A[EDGE_INSN: B:177:0x03e0->B:124:0x03e0 BREAK  A[LOOP:0: B:40:0x0121->B:45:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x03e0 A[EDGE_INSN: B:186:0x03e0->B:124:0x03e0 BREAK  A[LOOP:0: B:40:0x0121->B:45:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x032d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0114  */
    /* JADX WARN: Code duplicated, block: B:42:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x0156 A[LOOP:0: B:40:0x0121->B:45:0x0156, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0171  */
    /* JADX WARN: Code duplicated, block: B:55:0x0191  */
    /* JADX WARN: Code duplicated, block: B:56:0x019a  */
    /* JADX WARN: Code duplicated, block: B:62:0x01af  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x020c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0220  */
    /* JADX WARN: Code duplicated, block: B:81:0x024a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0283  */
    /* JADX WARN: Code duplicated, block: B:89:0x0295  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d4  */
    final boolean k(Long l2, Long l3, com.google.android.gms.internal.measurement.K1 k1, long j2, r rVar, boolean z2) {
        HashSet hashSet;
        Iterator it;
        p000a.a aVar;
        Iterator it2;
        Iterator it3;
        C0120c1 c0120c1;
        boolean z3;
        String strH;
        Object obj;
        Boolean boolH;
        Boolean boolG;
        String str;
        Boolean boolI;
        com.google.android.gms.internal.measurement.O1 o1;
        Long lValueOf;
        Double dValueOf;
        C0120c1 c0120c2;
        A5.c();
        boolean zB = this.f2509h.f2160a.z().B(this.f2519a, V0.f1950Y);
        long j3 = this.f2508g.P() ? rVar.f2440e : j2;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (Log.isLoggable(this.f2509h.f2160a.f().C(), 2)) {
            this.f2509h.f2160a.f().v().d("Evaluating filter. audience, filter, event", Integer.valueOf(this.f2520b), this.f2508g.R() ? Integer.valueOf(this.f2508g.E()) : null, this.f2509h.f2160a.D().d(this.f2508g.J()));
            this.f2509h.f2160a.f().v().b("Filter definition", this.f2509h.f1885b.g0().E(this.f2508g));
        }
        if (!this.f2508g.R() || this.f2508g.E() > 256) {
            this.f2509h.f2160a.f().w().c("Invalid event filter ID. appId, id", C0320g1.z(this.f2519a), String.valueOf(this.f2508g.R() ? Integer.valueOf(this.f2508g.E()) : null));
            return false;
        }
        boolean z4 = this.f2508g.N() || this.f2508g.O() || this.f2508g.P();
        if (z2 && !z4) {
            this.f2509h.f2160a.f().v().c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f2520b), this.f2508g.R() ? Integer.valueOf(this.f2508g.E()) : null);
            return true;
        }
        C0104a1 c0104a1 = this.f2508g;
        String strK = k1.K();
        if (!c0104a1.Q()) {
            hashSet = new HashSet();
            it = c0104a1.K().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new p000a.a();
                    it2 = k1.L().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = c0104a1.K().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                c0120c1 = (C0120c1) it3.next();
                                if (c0120c1.K() || !c0120c1.J()) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                strH = c0120c1.H();
                                if (strH.isEmpty()) {
                                    obj = aVar.get(strH);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                if (obj == null) {
                                                    this.f2509h.f2160a.f().w().c("Unknown param type. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                    break;
                                                }
                                                this.f2509h.f2160a.f().v().c("Missing param for filter. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (c0120c1.N()) {
                                                if (c0120c1.L()) {
                                                    this.f2509h.f2160a.f().w().c("No filter for String param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (d4.N(str)) {
                                                    this.f2509h.f2160a.f().w().c("Invalid param value for number filter. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                    break;
                                                }
                                                boolI = u4.i(str, c0120c1.F());
                                            } else {
                                                boolI = u4.f((String) obj, c0120c1.G(), this.f2509h.f2160a.f());
                                            }
                                            if (boolI != null) {
                                                break;
                                            }
                                            if (boolI.booleanValue() == z3) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        } else {
                                            if (c0120c1.L()) {
                                                this.f2509h.f2160a.f().w().c("No number filter for double param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                break;
                                            }
                                            boolG = u4.g(((Double) obj).doubleValue(), c0120c1.F());
                                            if (boolG != null) {
                                                break;
                                            }
                                            if (boolG.booleanValue() == z3) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (c0120c1.L()) {
                                            this.f2509h.f2160a.f().w().c("No number filter for long param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                            break;
                                        }
                                        boolH = u4.h(((Long) obj).longValue(), c0120c1.F());
                                        if (boolH != null) {
                                            break;
                                        }
                                        if (boolH.booleanValue() == z3) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    }
                                } else {
                                    this.f2509h.f2160a.f().w().b("Event has empty param name. event", this.f2509h.f2160a.D().d(strK));
                                    break;
                                }
                            }
                        } else {
                            o1 = (com.google.android.gms.internal.measurement.O1) it2.next();
                            if (!hashSet.contains(o1.J())) {
                                if (o1.Y()) {
                                    if (o1.W()) {
                                        if (o1.a0()) {
                                            this.f2509h.f2160a.f().w().c("Unknown value for param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(o1.J()));
                                            break;
                                        }
                                        aVar.put(o1.J(), o1.K());
                                    } else {
                                        String strJ = o1.J();
                                        if (o1.W()) {
                                            dValueOf = Double.valueOf(o1.D());
                                        } else {
                                            dValueOf = null;
                                        }
                                        aVar.put(strJ, dValueOf);
                                    }
                                } else {
                                    String strJ2 = o1.J();
                                    if (o1.Y()) {
                                        lValueOf = Long.valueOf(o1.G());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strJ2, lValueOf);
                                }
                            }
                        }
                    }
                } else {
                    c0120c2 = (C0120c1) it.next();
                    if (c0120c2.H().isEmpty()) {
                        this.f2509h.f2160a.f().w().b("null or empty param name in filter. event", this.f2509h.f2160a.D().d(strK));
                        break;
                    }
                    hashSet.add(c0120c2.H());
                }
            }
        } else {
            Boolean boolH2 = u4.h(j3, c0104a1.I());
            if (boolH2 != null) {
                if (boolH2.booleanValue()) {
                    hashSet = new HashSet();
                    it = c0104a1.K().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            aVar = new p000a.a();
                            it2 = k1.L().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = c0104a1.K().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        c0120c1 = (C0120c1) it3.next();
                                        if (c0120c1.K()) {
                                            z3 = false;
                                        } else {
                                            z3 = false;
                                        }
                                        strH = c0120c1.H();
                                        if (strH.isEmpty()) {
                                            obj = aVar.get(strH);
                                            if (obj instanceof Long) {
                                                if (obj instanceof Double) {
                                                    if (obj instanceof String) {
                                                        if (obj == null) {
                                                            this.f2509h.f2160a.f().w().c("Unknown param type. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                            break;
                                                        }
                                                        this.f2509h.f2160a.f().v().c("Missing param for filter. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    if (c0120c1.N()) {
                                                        if (c0120c1.L()) {
                                                            this.f2509h.f2160a.f().w().c("No filter for String param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                            break;
                                                        }
                                                        str = (String) obj;
                                                        if (d4.N(str)) {
                                                            this.f2509h.f2160a.f().w().c("Invalid param value for number filter. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                            break;
                                                        }
                                                        boolI = u4.i(str, c0120c1.F());
                                                    } else {
                                                        boolI = u4.f((String) obj, c0120c1.G(), this.f2509h.f2160a.f());
                                                    }
                                                    if (boolI != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolI.booleanValue() == z3) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else if (c0120c1.L()) {
                                                    boolG = u4.g(((Double) obj).doubleValue(), c0120c1.F());
                                                    if (boolG != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolG.booleanValue() == z3) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else {
                                                    this.f2509h.f2160a.f().w().c("No number filter for double param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                    break;
                                                }
                                            } else if (c0120c1.L()) {
                                                boolH = u4.h(((Long) obj).longValue(), c0120c1.F());
                                                if (boolH != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolH.booleanValue() == z3) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else {
                                                this.f2509h.f2160a.f().w().c("No number filter for long param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(strH));
                                                break;
                                            }
                                        } else {
                                            this.f2509h.f2160a.f().w().b("Event has empty param name. event", this.f2509h.f2160a.D().d(strK));
                                            break;
                                        }
                                    }
                                } else {
                                    o1 = (com.google.android.gms.internal.measurement.O1) it2.next();
                                    if (!hashSet.contains(o1.J())) {
                                        if (o1.Y()) {
                                            if (o1.W()) {
                                                if (o1.a0()) {
                                                    this.f2509h.f2160a.f().w().c("Unknown value for param. event, param", this.f2509h.f2160a.D().d(strK), this.f2509h.f2160a.D().e(o1.J()));
                                                    break;
                                                }
                                                aVar.put(o1.J(), o1.K());
                                            } else {
                                                String strJ3 = o1.J();
                                                if (o1.W()) {
                                                    dValueOf = Double.valueOf(o1.D());
                                                } else {
                                                    dValueOf = null;
                                                }
                                                aVar.put(strJ3, dValueOf);
                                            }
                                        } else {
                                            String strJ4 = o1.J();
                                            if (o1.Y()) {
                                                lValueOf = Long.valueOf(o1.G());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(strJ4, lValueOf);
                                        }
                                    }
                                }
                            }
                        } else {
                            c0120c2 = (C0120c1) it.next();
                            if (c0120c2.H().isEmpty()) {
                                this.f2509h.f2160a.f().w().b("null or empty param name in filter. event", this.f2509h.f2160a.D().d(strK));
                                break;
                            }
                            hashSet.add(c0120c2.H());
                        }
                    }
                } else {
                    bool = Boolean.FALSE;
                }
            }
        }
        this.f2509h.f2160a.f().v().b("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f2521c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f2522d = bool2;
        if (z4 && k1.W()) {
            Long lValueOf2 = Long.valueOf(k1.G());
            if (this.f2508g.O()) {
                if (zB && this.f2508g.Q()) {
                    lValueOf2 = l2;
                }
                this.f2524f = lValueOf2;
            } else {
                if (zB && this.f2508g.Q()) {
                    lValueOf2 = l3;
                }
                this.f2523e = lValueOf2;
            }
        }
        return true;
    }
}
