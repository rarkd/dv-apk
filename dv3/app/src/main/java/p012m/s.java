package p012m;

import p010k.b;
import p010k.c;
import p010k.e;
import p010k.f;
import p010k.h;

/* JADX INFO: loaded from: classes.dex */
final class s implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f3183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f3184e;

    s(p pVar, String str, b bVar, e eVar, t tVar) {
        this.f3180a = pVar;
        this.f3181b = str;
        this.f3182c = bVar;
        this.f3183d = eVar;
        this.f3184e = tVar;
    }

    @Override // p010k.f
    public void a(c cVar) {
        d(cVar, new h() { // from class: m.r
            @Override // p010k.h
            public final void a(Exception exc) {
                s.c(exc);
            }
        });
    }

    public void d(c cVar, h hVar) {
        this.f3184e.a(o.a().e(this.f3180a).c(cVar).f(this.f3181b).d(this.f3183d).b(this.f3182c).a(), hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Exception exc) {
    }
}
