package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0104a1;
import com.google.android.gms.internal.measurement.C0105a2;
import com.google.android.gms.internal.measurement.C0110b;
import com.google.android.gms.internal.measurement.C0120c1;
import com.google.android.gms.internal.measurement.C0121c2;
import com.google.android.gms.internal.measurement.C0129d2;
import com.google.android.gms.internal.measurement.C0137e2;
import com.google.android.gms.internal.measurement.C0158h1;
import com.google.android.gms.internal.measurement.C0172j1;
import com.google.android.gms.internal.measurement.C0207o1;
import com.google.android.gms.internal.measurement.InterfaceC0279y4;
import com.google.android.gms.internal.measurement.g6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class d4 extends R3 {
    d4(b4 b4Var) {
        super(b4Var);
    }

    static InterfaceC0279y4 C(InterfaceC0279y4 interfaceC0279y4, byte[] bArr) {
        com.google.android.gms.internal.measurement.K3 k3A = com.google.android.gms.internal.measurement.K3.a();
        return k3A != null ? interfaceC0279y4.h(bArr, k3A) : interfaceC0279y4.e(bArr);
    }

    static List H(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i2 = 0; i2 < length; i2++) {
            long j2 = 0;
            for (int i3 = 0; i3 < 64; i3++) {
                int i4 = (i2 * 64) + i3;
                if (i4 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i4)) {
                    j2 |= 1 << i3;
                }
            }
            arrayList.add(Long.valueOf(j2));
        }
        return arrayList;
    }

    static boolean L(List list, int i2) {
        if (i2 < list.size() * 64) {
            return ((1 << (i2 % 64)) & ((Long) list.get(i2 / 64)).longValue()) != 0;
        }
        return false;
    }

    static boolean N(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static final void P(com.google.android.gms.internal.measurement.J1 j1, String str, Object obj) {
        List listG = j1.G();
        int i2 = 0;
        while (true) {
            if (i2 >= listG.size()) {
                i2 = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.O1) listG.get(i2)).J())) {
                break;
            } else {
                i2++;
            }
        }
        com.google.android.gms.internal.measurement.N1 n1H = com.google.android.gms.internal.measurement.O1.H();
        n1H.A(str);
        if (obj instanceof Long) {
            n1H.z(((Long) obj).longValue());
        }
        if (i2 >= 0) {
            j1.A(i2, n1H);
        } else {
            j1.v(n1H);
        }
    }

    static final boolean m(C0392v c0392v, o4 o4Var) {
        AbstractC0066n.i(c0392v);
        AbstractC0066n.i(o4Var);
        return (TextUtils.isEmpty(o4Var.f2374j) && TextUtils.isEmpty(o4Var.f2389y)) ? false : true;
    }

    static final com.google.android.gms.internal.measurement.O1 n(com.google.android.gms.internal.measurement.K1 k1, String str) {
        for (com.google.android.gms.internal.measurement.O1 o1 : k1.L()) {
            if (o1.J().equals(str)) {
                return o1;
            }
        }
        return null;
    }

    static final Object o(com.google.android.gms.internal.measurement.K1 k1, String str) {
        com.google.android.gms.internal.measurement.O1 o1N = n(k1, str);
        if (o1N == null) {
            return null;
        }
        if (o1N.a0()) {
            return o1N.K();
        }
        if (o1N.Y()) {
            return Long.valueOf(o1N.G());
        }
        if (o1N.W()) {
            return Double.valueOf(o1N.D());
        }
        if (o1N.F() <= 0) {
            return null;
        }
        List<com.google.android.gms.internal.measurement.O1> listL = o1N.L();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.internal.measurement.O1 o1 : listL) {
            if (o1 != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.O1 o2 : o1.L()) {
                    if (o2.a0()) {
                        bundle.putString(o2.J(), o2.K());
                    } else if (o2.Y()) {
                        bundle.putLong(o2.J(), o2.G());
                    } else if (o2.W()) {
                        bundle.putDouble(o2.J(), o2.D());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final void p(StringBuilder sb, int i2, List list) {
        if (list == null) {
            return;
        }
        int i3 = i2 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.O1 o1 = (com.google.android.gms.internal.measurement.O1) it.next();
            if (o1 != null) {
                r(sb, i3);
                sb.append("param {\n");
                u(sb, i3, "name", o1.Z() ? this.f2160a.D().e(o1.J()) : null);
                u(sb, i3, "string_value", o1.a0() ? o1.K() : null);
                u(sb, i3, "int_value", o1.Y() ? Long.valueOf(o1.G()) : null);
                u(sb, i3, "double_value", o1.W() ? Double.valueOf(o1.D()) : null);
                if (o1.F() > 0) {
                    p(sb, i3, o1.L());
                }
                r(sb, i3);
                sb.append("}\n");
            }
        }
    }

    private final void q(StringBuilder sb, int i2, C0120c1 c0120c1) {
        String str;
        if (c0120c1 == null) {
            return;
        }
        r(sb, i2);
        sb.append("filter {\n");
        if (c0120c1.K()) {
            u(sb, i2, "complement", Boolean.valueOf(c0120c1.J()));
        }
        if (c0120c1.M()) {
            u(sb, i2, "param_name", this.f2160a.D().e(c0120c1.H()));
        }
        if (c0120c1.N()) {
            int i3 = i2 + 1;
            C0207o1 c0207o1G = c0120c1.G();
            if (c0207o1G != null) {
                r(sb, i3);
                sb.append("string_filter {\n");
                if (c0207o1G.L()) {
                    switch (c0207o1G.M()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case Platform.INFO /* 4 */:
                            str = "ENDS_WITH";
                            break;
                        case Platform.WARN /* 5 */:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    u(sb, i3, "match_type", str);
                }
                if (c0207o1G.K()) {
                    u(sb, i3, "expression", c0207o1G.G());
                }
                if (c0207o1G.J()) {
                    u(sb, i3, "case_sensitive", Boolean.valueOf(c0207o1G.I()));
                }
                if (c0207o1G.D() > 0) {
                    r(sb, i2 + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : c0207o1G.H()) {
                        r(sb, i2 + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                r(sb, i3);
                sb.append("}\n");
            }
        }
        if (c0120c1.L()) {
            v(sb, i2 + 1, "number_filter", c0120c1.F());
        }
        r(sb, i2);
        sb.append("}\n");
    }

    private static final void r(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
    }

    private static final String s(boolean z2, boolean z3, boolean z4) {
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append("Dynamic ");
        }
        if (z3) {
            sb.append("Sequence ");
        }
        if (z4) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static final void t(StringBuilder sb, int i2, String str, C0105a2 c0105a2) {
        if (c0105a2 == null) {
            return;
        }
        r(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (c0105a2.E() != 0) {
            r(sb, 4);
            sb.append("results: ");
            int i3 = 0;
            for (Long l2 : c0105a2.N()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (c0105a2.G() != 0) {
            r(sb, 4);
            sb.append("status: ");
            int i5 = 0;
            for (Long l3 : c0105a2.P()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(l3);
                i5 = i6;
            }
            sb.append('\n');
        }
        if (c0105a2.D() != 0) {
            r(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i7 = 0;
            for (com.google.android.gms.internal.measurement.I1 i1 : c0105a2.M()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(i1.K() ? Integer.valueOf(i1.D()) : null);
                sb.append(":");
                sb.append(i1.J() ? Long.valueOf(i1.E()) : null);
                i7 = i8;
            }
            sb.append("}\n");
        }
        if (c0105a2.F() != 0) {
            r(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i9 = 0;
            for (C0121c2 c0121c2 : c0105a2.O()) {
                int i10 = i9 + 1;
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(c0121c2.L() ? Integer.valueOf(c0121c2.E()) : null);
                sb.append(": [");
                Iterator it = c0121c2.I().iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i12 = i11 + 1;
                    if (i11 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i11 = i12;
                }
                sb.append("]");
                i9 = i10;
            }
            sb.append("}\n");
        }
        r(sb, 3);
        sb.append("}\n");
    }

    private static final void u(StringBuilder sb, int i2, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r(sb, i2 + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void v(StringBuilder sb, int i2, String str, C0158h1 c0158h1) {
        String str2;
        if (c0158h1 == null) {
            return;
        }
        r(sb, i2);
        sb.append(str);
        sb.append(" {\n");
        if (c0158h1.J()) {
            int iO = c0158h1.O();
            if (iO == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iO == 2) {
                str2 = "LESS_THAN";
            } else if (iO != 3) {
                str2 = iO != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            u(sb, i2, "comparison_type", str2);
        }
        if (c0158h1.L()) {
            u(sb, i2, "match_as_float", Boolean.valueOf(c0158h1.I()));
        }
        if (c0158h1.K()) {
            u(sb, i2, "comparison_value", c0158h1.F());
        }
        if (c0158h1.N()) {
            u(sb, i2, "min_comparison_value", c0158h1.H());
        }
        if (c0158h1.M()) {
            u(sb, i2, "max_comparison_value", c0158h1.G());
        }
        r(sb, i2);
        sb.append("}\n");
    }

    static int w(com.google.android.gms.internal.measurement.U1 u1, String str) {
        for (int i2 = 0; i2 < u1.m0(); i2++) {
            if (str.equals(u1.g0(i2).I())) {
                return i2;
            }
        }
        return -1;
    }

    final C0392v A(C0110b c0110b) {
        Object obj;
        Bundle bundleY = y(c0110b.e(), true);
        String string = (!bundleY.containsKey("_o") || (obj = bundleY.get("_o")) == null) ? "app" : obj.toString();
        String strB = V.q.b(c0110b.d());
        if (strB == null) {
            strB = c0110b.d();
        }
        return new C0392v(strB, new C0382t(bundleY), string, c0110b.a());
    }

    final com.google.android.gms.internal.measurement.K1 B(C0368q c0368q) {
        com.google.android.gms.internal.measurement.J1 j1H = com.google.android.gms.internal.measurement.K1.H();
        j1H.C(c0368q.f2420e);
        C0377s c0377s = new C0377s(c0368q.f2421f);
        while (c0377s.hasNext()) {
            String next = c0377s.next();
            com.google.android.gms.internal.measurement.N1 n1H = com.google.android.gms.internal.measurement.O1.H();
            n1H.A(next);
            Object objL = c0368q.f2421f.l(next);
            AbstractC0066n.i(objL);
            J(n1H, objL);
            j1H.v(n1H);
        }
        return (com.google.android.gms.internal.measurement.K1) j1H.m();
    }

    final String D(com.google.android.gms.internal.measurement.T1 t1) {
        if (t1 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (com.google.android.gms.internal.measurement.V1 v1 : t1.G()) {
            if (v1 != null) {
                r(sb, 1);
                sb.append("bundle {\n");
                if (v1.q1()) {
                    u(sb, 1, "protocol_version", Integer.valueOf(v1.z1()));
                }
                g6.c();
                if (this.f2160a.z().B(null, V0.f1979n0) && this.f2160a.z().B(v1.S1(), V0.f1983p0) && v1.t1()) {
                    u(sb, 1, "session_stitching_token", v1.N());
                }
                u(sb, 1, "platform", v1.L());
                if (v1.m1()) {
                    u(sb, 1, "gmp_version", Long.valueOf(v1.H1()));
                }
                if (v1.x1()) {
                    u(sb, 1, "uploading_gmp_version", Long.valueOf(v1.M1()));
                }
                if (v1.k1()) {
                    u(sb, 1, "dynamite_version", Long.valueOf(v1.F1()));
                }
                if (v1.h1()) {
                    u(sb, 1, "config_version", Long.valueOf(v1.D1()));
                }
                u(sb, 1, "gmp_app_id", v1.I());
                u(sb, 1, "admob_app_id", v1.R1());
                u(sb, 1, "app_id", v1.S1());
                u(sb, 1, "app_version", v1.D());
                if (v1.C0()) {
                    u(sb, 1, "app_version_major", Integer.valueOf(v1.d0()));
                }
                u(sb, 1, "firebase_instance_id", v1.H());
                if (v1.j1()) {
                    u(sb, 1, "dev_cert_hash", Long.valueOf(v1.E1()));
                }
                u(sb, 1, "app_store", v1.U1());
                if (v1.w1()) {
                    u(sb, 1, "upload_timestamp_millis", Long.valueOf(v1.L1()));
                }
                if (v1.u1()) {
                    u(sb, 1, "start_timestamp_millis", Long.valueOf(v1.K1()));
                }
                if (v1.l1()) {
                    u(sb, 1, "end_timestamp_millis", Long.valueOf(v1.G1()));
                }
                if (v1.p1()) {
                    u(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(v1.J1()));
                }
                if (v1.o1()) {
                    u(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(v1.I1()));
                }
                u(sb, 1, "app_instance_id", v1.T1());
                u(sb, 1, "resettable_device_id", v1.M());
                u(sb, 1, "ds_id", v1.G());
                if (v1.n1()) {
                    u(sb, 1, "limited_ad_tracking", Boolean.valueOf(v1.A0()));
                }
                u(sb, 1, "os_version", v1.K());
                u(sb, 1, "device_model", v1.F());
                u(sb, 1, "user_default_language", v1.O());
                if (v1.v1()) {
                    u(sb, 1, "time_zone_offset_minutes", Integer.valueOf(v1.B1()));
                }
                if (v1.D0()) {
                    u(sb, 1, "bundle_sequential_index", Integer.valueOf(v1.e1()));
                }
                if (v1.s1()) {
                    u(sb, 1, "service_upload", Boolean.valueOf(v1.B0()));
                }
                u(sb, 1, "health_monitor", v1.J());
                if (v1.r1()) {
                    u(sb, 1, "retry_counter", Integer.valueOf(v1.A1()));
                }
                if (v1.i1()) {
                    u(sb, 1, "consent_signals", v1.E());
                }
                List<C0137e2> listR = v1.R();
                if (listR != null) {
                    for (C0137e2 c0137e2 : listR) {
                        if (c0137e2 != null) {
                            r(sb, 2);
                            sb.append("user_property {\n");
                            u(sb, 2, "set_timestamp_millis", c0137e2.U() ? Long.valueOf(c0137e2.F()) : null);
                            u(sb, 2, "name", this.f2160a.D().f(c0137e2.I()));
                            u(sb, 2, "string_value", c0137e2.J());
                            u(sb, 2, "int_value", c0137e2.T() ? Long.valueOf(c0137e2.E()) : null);
                            u(sb, 2, "double_value", c0137e2.S() ? Double.valueOf(c0137e2.D()) : null);
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.G1> listP = v1.P();
                if (listP != null) {
                    for (com.google.android.gms.internal.measurement.G1 g1 : listP) {
                        if (g1 != null) {
                            r(sb, 2);
                            sb.append("audience_membership {\n");
                            if (g1.N()) {
                                u(sb, 2, "audience_id", Integer.valueOf(g1.D()));
                            }
                            if (g1.O()) {
                                u(sb, 2, "new_audience", Boolean.valueOf(g1.M()));
                            }
                            t(sb, 2, "current_data", g1.G());
                            if (g1.P()) {
                                t(sb, 2, "previous_data", g1.H());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.K1> listQ = v1.Q();
                if (listQ != null) {
                    for (com.google.android.gms.internal.measurement.K1 k1 : listQ) {
                        if (k1 != null) {
                            r(sb, 2);
                            sb.append("event {\n");
                            u(sb, 2, "name", this.f2160a.D().d(k1.K()));
                            if (k1.W()) {
                                u(sb, 2, "timestamp_millis", Long.valueOf(k1.G()));
                            }
                            if (k1.V()) {
                                u(sb, 2, "previous_timestamp_millis", Long.valueOf(k1.F()));
                            }
                            if (k1.U()) {
                                u(sb, 2, "count", Integer.valueOf(k1.D()));
                            }
                            if (k1.E() != 0) {
                                p(sb, 2, k1.L());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                r(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    final String E(C0104a1 c0104a1) {
        if (c0104a1 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (c0104a1.R()) {
            u(sb, 0, "filter_id", Integer.valueOf(c0104a1.E()));
        }
        u(sb, 0, "event_name", this.f2160a.D().d(c0104a1.J()));
        String strS = s(c0104a1.N(), c0104a1.O(), c0104a1.P());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        if (c0104a1.Q()) {
            v(sb, 1, "event_count_filter", c0104a1.I());
        }
        if (c0104a1.D() > 0) {
            sb.append("  filters {\n");
            Iterator it = c0104a1.K().iterator();
            while (it.hasNext()) {
                q(sb, 2, (C0120c1) it.next());
            }
        }
        r(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String F(C0172j1 c0172j1) {
        if (c0172j1 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (c0172j1.M()) {
            u(sb, 0, "filter_id", Integer.valueOf(c0172j1.D()));
        }
        u(sb, 0, "property_name", this.f2160a.D().f(c0172j1.H()));
        String strS = s(c0172j1.J(), c0172j1.K(), c0172j1.L());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        q(sb, 1, c0172j1.E());
        sb.append("}\n");
        return sb.toString();
    }

    final List G(List list, List list2) {
        int i2;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f2160a.f().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f2160a.f().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i3 = size2;
            i2 = size;
            size = i3;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i2);
    }

    final Map I(Bundle bundle, boolean z2) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z3 = obj instanceof Parcelable[];
            if (z3 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z2) {
                    ArrayList arrayList = new ArrayList();
                    if (z3) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(I((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            Object obj2 = arrayList2.get(i2);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(I((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(I((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    final void J(com.google.android.gms.internal.measurement.N1 n1, Object obj) {
        AbstractC0066n.i(obj);
        n1.x();
        n1.v();
        n1.u();
        n1.w();
        if (obj instanceof String) {
            n1.B((String) obj);
            return;
        }
        if (obj instanceof Long) {
            n1.z(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            n1.y(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f2160a.f().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.N1 n1H = com.google.android.gms.internal.measurement.O1.H();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.N1 n1H2 = com.google.android.gms.internal.measurement.O1.H();
                    n1H2.A(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        n1H2.z(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        n1H2.B((String) obj2);
                    } else if (obj2 instanceof Double) {
                        n1H2.y(((Double) obj2).doubleValue());
                    }
                    n1H.t(n1H2);
                }
                if (n1H.r() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.O1) n1H.m());
                }
            }
        }
        n1.s(arrayList);
    }

    final void K(C0129d2 c0129d2, Object obj) {
        AbstractC0066n.i(obj);
        c0129d2.t();
        c0129d2.s();
        c0129d2.r();
        if (obj instanceof String) {
            c0129d2.y((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c0129d2.v(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            c0129d2.u(((Double) obj).doubleValue());
        } else {
            this.f2160a.f().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final boolean M(long j2, long j3) {
        return j2 == 0 || j3 <= 0 || Math.abs(this.f2160a.a().a() - j2) > j3;
    }

    final byte[] O(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            this.f2160a.f().r().b("Failed to gzip content", e2);
            throw e2;
        }
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        return false;
    }

    final long x(byte[] bArr) {
        AbstractC0066n.i(bArr);
        this.f2160a.N().h();
        MessageDigest messageDigestT = j4.t();
        if (messageDigestT != null) {
            return j4.q0(messageDigestT.digest(bArr));
        }
        this.f2160a.f().r().a("Failed to get MD5");
        return 0L;
    }

    final Bundle y(Map map, boolean z2) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z2) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList2.add(y((Map) arrayList.get(i2), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    final Parcelable z(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (G.b.a unused) {
            this.f2160a.f().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }
}
