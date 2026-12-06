package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0118c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0110b f1378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0110b f1379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f1380c;

    public C0118c() {
        this.f1378a = new C0110b("", 0L, null);
        this.f1379b = new C0110b("", 0L, null);
        this.f1380c = new ArrayList();
    }

    public final C0110b a() {
        return this.f1378a;
    }

    public final C0110b b() {
        return this.f1379b;
    }

    public final List c() {
        return this.f1380c;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C0118c c0118c = new C0118c(this.f1378a.clone());
        Iterator it = this.f1380c.iterator();
        while (it.hasNext()) {
            c0118c.f1380c.add(((C0110b) it.next()).clone());
        }
        return c0118c;
    }

    public final void d(C0110b c0110b) {
        this.f1378a = c0110b;
        this.f1379b = c0110b.clone();
        this.f1380c.clear();
    }

    public final void e(String str, long j2, Map map) {
        this.f1380c.add(new C0110b(str, j2, map));
    }

    public final void f(C0110b c0110b) {
        this.f1379b = c0110b;
    }

    public C0118c(C0110b c0110b) {
        this.f1378a = c0110b;
        this.f1379b = c0110b.clone();
        this.f1380c = new ArrayList();
    }
}
