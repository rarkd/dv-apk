package com.google.android.datatransport.cct;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p012m.h;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f809h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f811b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f804c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f805d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f806e = strA3;
        f807f = Collections.unmodifiableSet(new HashSet(Arrays.asList(p010k.b.b("proto"), p010k.b.b("json"))));
        f808g = new a(strA, null);
        f809h = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f810a = str;
        this.f811b = str2;
    }

    public static a e(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // p012m.g
    public byte[] a() {
        return d();
    }

    @Override // p012m.h
    public Set b() {
        return f807f;
    }

    @Override // p012m.g
    public String c() {
        return "cct";
    }

    public byte[] d() {
        String str = this.f811b;
        if (str == null && this.f810a == null) {
            return null;
        }
        String str2 = this.f810a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String f() {
        return this.f811b;
    }

    public String g() {
        return this.f810a;
    }
}
