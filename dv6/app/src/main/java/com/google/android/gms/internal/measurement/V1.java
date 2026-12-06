package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class V1 extends V3 implements A4 {
    public static final /* synthetic */ int zza = 0;
    private static final V1 zzd;
    private long zzB;
    private int zzC;
    private boolean zzF;
    private int zzI;
    private int zzJ;
    private int zzK;
    private long zzM;
    private long zzN;
    private int zzQ;
    private Y1 zzS;
    private long zzU;
    private long zzV;
    private int zzY;
    private boolean zzZ;
    private boolean zzab;
    private Q1 zzac;
    private int zze;
    private int zzf;
    private int zzg;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzs;
    private long zzw;
    private long zzx;
    private boolean zzz;
    private InterfaceC0115b4 zzh = V3.p();
    private InterfaceC0115b4 zzi = V3.p();
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzt = "";
    private String zzu = "";
    private String zzv = "";
    private String zzy = "";
    private String zzA = "";
    private String zzD = "";
    private String zzE = "";
    private InterfaceC0115b4 zzG = V3.p();
    private String zzH = "";
    private String zzL = "";
    private String zzO = "";
    private String zzP = "";
    private String zzR = "";
    private Z3 zzT = V3.m();
    private String zzW = "";
    private String zzX = "";
    private String zzaa = "";
    private String zzad = "";
    private InterfaceC0115b4 zzae = V3.p();
    private String zzaf = "";

    static {
        V1 v1 = new V1();
        zzd = v1;
        V3.v(V1.class, v1);
    }

    private V1() {
    }

    static /* synthetic */ void E0(V1 v1, String str) {
        str.getClass();
        v1.zzf |= 8192;
        v1.zzad = str;
    }

    static /* synthetic */ void F0(V1 v1) {
        v1.zzf &= -8193;
        v1.zzad = zzd.zzad;
    }

    static /* synthetic */ void G0(V1 v1, Iterable iterable) {
        InterfaceC0115b4 interfaceC0115b4 = v1.zzae;
        if (!interfaceC0115b4.c()) {
            v1.zzae = V3.q(interfaceC0115b4);
        }
        AbstractC0167i3.i(iterable, v1.zzae);
    }

    static /* synthetic */ void I0(V1 v1, String str) {
        str.getClass();
        v1.zzf |= 16384;
        v1.zzaf = str;
    }

    static /* synthetic */ void J0(V1 v1, int i2) {
        v1.f1();
        v1.zzh.remove(i2);
    }

    static /* synthetic */ void K0(V1 v1, int i2, C0137e2 c0137e2) {
        c0137e2.getClass();
        v1.g1();
        v1.zzi.set(i2, c0137e2);
    }

    static /* synthetic */ void L0(V1 v1, C0137e2 c0137e2) {
        c0137e2.getClass();
        v1.g1();
        v1.zzi.add(c0137e2);
    }

    static /* synthetic */ void M0(V1 v1, Iterable iterable) {
        v1.g1();
        AbstractC0167i3.i(iterable, v1.zzi);
    }

    static /* synthetic */ void N0(V1 v1, int i2) {
        v1.g1();
        v1.zzi.remove(i2);
    }

    static /* synthetic */ void O0(V1 v1, long j2) {
        v1.zze |= 2;
        v1.zzj = j2;
    }

    public static U1 O1() {
        return (U1) zzd.z();
    }

    static /* synthetic */ void P0(V1 v1, long j2) {
        v1.zze |= 4;
        v1.zzk = j2;
    }

    static /* synthetic */ void Q0(V1 v1, long j2) {
        v1.zze |= 8;
        v1.zzl = j2;
    }

    static /* synthetic */ void R0(V1 v1, long j2) {
        v1.zze |= 16;
        v1.zzm = j2;
    }

    static /* synthetic */ void S(V1 v1) {
        v1.zze &= Integer.MAX_VALUE;
        v1.zzO = zzd.zzO;
    }

    static /* synthetic */ void S0(V1 v1) {
        v1.zze &= -17;
        v1.zzm = 0L;
    }

    static /* synthetic */ void T(V1 v1, int i2) {
        v1.zzf |= 2;
        v1.zzQ = i2;
    }

    static /* synthetic */ void T0(V1 v1, long j2) {
        v1.zze |= 32;
        v1.zzn = j2;
    }

    static /* synthetic */ void U(V1 v1, int i2, K1 k1) {
        k1.getClass();
        v1.f1();
        v1.zzh.set(i2, k1);
    }

    static /* synthetic */ void U0(V1 v1) {
        v1.zze &= -33;
        v1.zzn = 0L;
    }

    static /* synthetic */ void V(V1 v1, String str) {
        str.getClass();
        v1.zzf |= 4;
        v1.zzR = str;
    }

    static /* synthetic */ void V0(V1 v1, String str) {
        v1.zze |= 64;
        v1.zzo = "android";
    }

    static /* synthetic */ void W(V1 v1, Y1 y1) {
        y1.getClass();
        v1.zzS = y1;
        v1.zzf |= 8;
    }

    static /* synthetic */ void W0(V1 v1, String str) {
        str.getClass();
        v1.zze |= 128;
        v1.zzp = str;
    }

    static /* synthetic */ void X(V1 v1, Iterable iterable) {
        Z3 z3 = v1.zzT;
        if (!z3.c()) {
            int size = z3.size();
            v1.zzT = z3.i(size == 0 ? 10 : size + size);
        }
        AbstractC0167i3.i(iterable, v1.zzT);
    }

    static /* synthetic */ void X0(V1 v1) {
        v1.zze &= -129;
        v1.zzp = zzd.zzp;
    }

    static /* synthetic */ void Y(V1 v1, K1 k1) {
        k1.getClass();
        v1.f1();
        v1.zzh.add(k1);
    }

    static /* synthetic */ void Y0(V1 v1, String str) {
        str.getClass();
        v1.zze |= 256;
        v1.zzq = str;
    }

    static /* synthetic */ void Z(V1 v1, long j2) {
        v1.zzf |= 16;
        v1.zzU = j2;
    }

    static /* synthetic */ void Z0(V1 v1) {
        v1.zze &= -257;
        v1.zzq = zzd.zzq;
    }

    static /* synthetic */ void a0(V1 v1, long j2) {
        v1.zzf |= 32;
        v1.zzV = j2;
    }

    static /* synthetic */ void a1(V1 v1, String str) {
        str.getClass();
        v1.zze |= 512;
        v1.zzr = str;
    }

    static /* synthetic */ void b0(V1 v1, String str) {
        v1.zzf |= 128;
        v1.zzX = str;
    }

    static /* synthetic */ void b1(V1 v1, int i2) {
        v1.zze |= 1024;
        v1.zzs = i2;
    }

    static /* synthetic */ void c0(V1 v1, Iterable iterable) {
        v1.f1();
        AbstractC0167i3.i(iterable, v1.zzh);
    }

    static /* synthetic */ void c1(V1 v1, String str) {
        str.getClass();
        v1.zze |= 2048;
        v1.zzt = str;
    }

    static /* synthetic */ void d1(V1 v1, String str) {
        str.getClass();
        v1.zze |= 4096;
        v1.zzu = str;
    }

    static /* synthetic */ void e0(V1 v1, String str) {
        str.getClass();
        v1.zze |= 8192;
        v1.zzv = str;
    }

    static /* synthetic */ void f0(V1 v1, long j2) {
        v1.zze |= 16384;
        v1.zzw = j2;
    }

    private final void f1() {
        InterfaceC0115b4 interfaceC0115b4 = this.zzh;
        if (interfaceC0115b4.c()) {
            return;
        }
        this.zzh = V3.q(interfaceC0115b4);
    }

    static /* synthetic */ void g0(V1 v1, long j2) {
        v1.zze |= 32768;
        v1.zzx = 74029L;
    }

    private final void g1() {
        InterfaceC0115b4 interfaceC0115b4 = this.zzi;
        if (interfaceC0115b4.c()) {
            return;
        }
        this.zzi = V3.q(interfaceC0115b4);
    }

    static /* synthetic */ void h0(V1 v1, String str) {
        str.getClass();
        v1.zze |= 65536;
        v1.zzy = str;
    }

    static /* synthetic */ void i0(V1 v1) {
        v1.zze &= -65537;
        v1.zzy = zzd.zzy;
    }

    static /* synthetic */ void j0(V1 v1, boolean z2) {
        v1.zze |= 131072;
        v1.zzz = z2;
    }

    static /* synthetic */ void k0(V1 v1) {
        v1.zze &= -131073;
        v1.zzz = false;
    }

    static /* synthetic */ void l0(V1 v1, String str) {
        str.getClass();
        v1.zze |= 262144;
        v1.zzA = str;
    }

    static /* synthetic */ void m0(V1 v1) {
        v1.zze &= -262145;
        v1.zzA = zzd.zzA;
    }

    static /* synthetic */ void n0(V1 v1, long j2) {
        v1.zze |= 524288;
        v1.zzB = j2;
    }

    static /* synthetic */ void o0(V1 v1, int i2) {
        v1.zze |= 1048576;
        v1.zzC = i2;
    }

    static /* synthetic */ void p0(V1 v1, String str) {
        v1.zze |= 2097152;
        v1.zzD = str;
    }

    static /* synthetic */ void q0(V1 v1) {
        v1.zze &= -2097153;
        v1.zzD = zzd.zzD;
    }

    static /* synthetic */ void r0(V1 v1, String str) {
        str.getClass();
        v1.zze |= 4194304;
        v1.zzE = str;
    }

    static /* synthetic */ void s0(V1 v1, boolean z2) {
        v1.zze |= 8388608;
        v1.zzF = z2;
    }

    static /* synthetic */ void t0(V1 v1, Iterable iterable) {
        InterfaceC0115b4 interfaceC0115b4 = v1.zzG;
        if (!interfaceC0115b4.c()) {
            v1.zzG = V3.q(interfaceC0115b4);
        }
        AbstractC0167i3.i(iterable, v1.zzG);
    }

    static /* synthetic */ void v0(V1 v1, String str) {
        str.getClass();
        v1.zze |= 16777216;
        v1.zzH = str;
    }

    static /* synthetic */ void w0(V1 v1, int i2) {
        v1.zze |= 33554432;
        v1.zzI = i2;
    }

    static /* synthetic */ void x0(V1 v1, int i2) {
        v1.zze |= 1;
        v1.zzg = 1;
    }

    static /* synthetic */ void y0(V1 v1) {
        v1.zze &= -268435457;
        v1.zzL = zzd.zzL;
    }

    static /* synthetic */ void z0(V1 v1, long j2) {
        v1.zze |= 536870912;
        v1.zzM = j2;
    }

    public final boolean A0() {
        return this.zzz;
    }

    public final int A1() {
        return this.zzQ;
    }

    public final boolean B0() {
        return this.zzF;
    }

    public final int B1() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zzd, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zze", "zzf", "zzg", "zzh", K1.class, "zzi", C0137e2.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzm", "zzF", "zzG", G1.class, "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", C1.f992a, "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf"});
        }
        if (i3 == 3) {
            return new V1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new U1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zzd;
    }

    public final boolean C0() {
        return (this.zze & 33554432) != 0;
    }

    public final int C1() {
        return this.zzi.size();
    }

    public final String D() {
        return this.zzv;
    }

    public final boolean D0() {
        return (this.zze & 1048576) != 0;
    }

    public final long D1() {
        return this.zzM;
    }

    public final String E() {
        return this.zzX;
    }

    public final long E1() {
        return this.zzB;
    }

    public final String F() {
        return this.zzq;
    }

    public final long F1() {
        return this.zzU;
    }

    public final String G() {
        return this.zzO;
    }

    public final long G1() {
        return this.zzl;
    }

    public final String H() {
        return this.zzH;
    }

    public final long H1() {
        return this.zzw;
    }

    public final String I() {
        return this.zzE;
    }

    public final long I1() {
        return this.zzn;
    }

    public final String J() {
        return this.zzD;
    }

    public final long J1() {
        return this.zzm;
    }

    public final String K() {
        return this.zzp;
    }

    public final long K1() {
        return this.zzk;
    }

    public final String L() {
        return this.zzo;
    }

    public final long L1() {
        return this.zzj;
    }

    public final String M() {
        return this.zzy;
    }

    public final long M1() {
        return this.zzx;
    }

    public final String N() {
        return this.zzad;
    }

    public final K1 N1(int i2) {
        return (K1) this.zzh.get(i2);
    }

    public final String O() {
        return this.zzr;
    }

    public final List P() {
        return this.zzG;
    }

    public final List Q() {
        return this.zzh;
    }

    public final C0137e2 Q1(int i2) {
        return (C0137e2) this.zzi.get(i2);
    }

    public final List R() {
        return this.zzi;
    }

    public final String R1() {
        return this.zzR;
    }

    public final String S1() {
        return this.zzu;
    }

    public final String T1() {
        return this.zzA;
    }

    public final String U1() {
        return this.zzt;
    }

    public final int d0() {
        return this.zzI;
    }

    public final int e1() {
        return this.zzC;
    }

    public final boolean h1() {
        return (this.zze & 536870912) != 0;
    }

    public final boolean i1() {
        return (this.zzf & 128) != 0;
    }

    public final boolean j1() {
        return (this.zze & 524288) != 0;
    }

    public final boolean k1() {
        return (this.zzf & 16) != 0;
    }

    public final boolean l1() {
        return (this.zze & 8) != 0;
    }

    public final boolean m1() {
        return (this.zze & 16384) != 0;
    }

    public final boolean n1() {
        return (this.zze & 131072) != 0;
    }

    public final boolean o1() {
        return (this.zze & 32) != 0;
    }

    public final boolean p1() {
        return (this.zze & 16) != 0;
    }

    public final boolean q1() {
        return (this.zze & 1) != 0;
    }

    public final boolean r1() {
        return (this.zzf & 2) != 0;
    }

    public final boolean s1() {
        return (this.zze & 8388608) != 0;
    }

    public final boolean t1() {
        return (this.zzf & 8192) != 0;
    }

    public final boolean u1() {
        return (this.zze & 4) != 0;
    }

    public final boolean v1() {
        return (this.zze & 1024) != 0;
    }

    public final boolean w1() {
        return (this.zze & 2) != 0;
    }

    public final boolean x1() {
        return (this.zze & 32768) != 0;
    }

    public final int y1() {
        return this.zzh.size();
    }

    public final int z1() {
        return this.zzg;
    }
}
