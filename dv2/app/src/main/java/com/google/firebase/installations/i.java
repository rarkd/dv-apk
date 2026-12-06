package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2626b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f2627c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static i f2628d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0.a f2629a;

    private i(q0.a aVar) {
        this.f2629a = aVar;
    }

    public static i c() {
        return d(q0.b.b());
    }

    public static i d(q0.a aVar) {
        if (f2628d == null) {
            f2628d = new i(aVar);
        }
        return f2628d;
    }

    static boolean g(String str) {
        return f2627c.matcher(str).matches();
    }

    static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.f2629a.a();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(o0.d dVar) {
        return TextUtils.isEmpty(dVar.b()) || dVar.h() + dVar.c() < b() + f2626b;
    }
}
