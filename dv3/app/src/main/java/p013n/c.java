package p013n;

import android.content.Context;
import p022w.a;

/* JADX INFO: loaded from: classes.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3204d;

    c(Context context, a aVar, a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f3201a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f3202b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f3203c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f3204d = str;
    }

    @Override // p013n.h
    public Context b() {
        return this.f3201a;
    }

    @Override // p013n.h
    public String c() {
        return this.f3204d;
    }

    @Override // p013n.h
    public a d() {
        return this.f3203c;
    }

    @Override // p013n.h
    public a e() {
        return this.f3202b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3201a.equals(hVar.b()) && this.f3202b.equals(hVar.e()) && this.f3203c.equals(hVar.d()) && this.f3204d.equals(hVar.c());
    }

    public int hashCode() {
        return ((((((this.f3201a.hashCode() ^ 1000003) * 1000003) ^ this.f3202b.hashCode()) * 1000003) ^ this.f3203c.hashCode()) * 1000003) ^ this.f3204d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f3201a + ", wallClock=" + this.f3202b + ", monotonicClock=" + this.f3203c + ", backendName=" + this.f3204d + "}";
    }
}
