package p012m;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p010k.b;
import p010k.g;
import p010k.h;
import p018s.e;
import p019t.r;
import p019t.v;
import p022w.a;

/* JADX INFO: loaded from: classes.dex */
public class u implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile v f3185e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f3189d;

    u(a aVar, a aVar2, e eVar, r rVar, v vVar) {
        this.f3186a = aVar;
        this.f3187b = aVar2;
        this.f3188c = eVar;
        this.f3189d = rVar;
        vVar.c();
    }

    private j b(o oVar) {
        return j.a().i(this.f3186a.a()).k(this.f3187b.a()).j(oVar.g()).h(new i(oVar.b(), oVar.d())).g(oVar.c().a()).d();
    }

    public static u c() {
        v vVar = f3185e;
        if (vVar != null) {
            return vVar.e();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(g gVar) {
        return gVar instanceof h ? Collections.unmodifiableSet(((h) gVar).b()) : Collections.singleton(b.b("proto"));
    }

    public static void f(Context context) {
        if (f3185e == null) {
            synchronized (u.class) {
                try {
                    if (f3185e == null) {
                        f3185e = f.f().b(context).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p012m.t
    public void a(o oVar, h hVar) {
        this.f3188c.a(oVar.f().f(oVar.c().c()), b(oVar), hVar);
    }

    public r e() {
        return this.f3189d;
    }

    public g g(g gVar) {
        return new q(d(gVar), p.a().b(gVar.c()).c(gVar.a()).a(), this);
    }
}
