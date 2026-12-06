package p018s;

import java.util.concurrent.Executor;
import p013n.e;
import p014o.b;
import p019t.x;
import p020u.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3874e;

    public d(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.f3870a = aVar;
        this.f3871b = aVar2;
        this.f3872c = aVar3;
        this.f3873d = aVar4;
        this.f3874e = aVar5;
    }

    public static d a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, e eVar, x xVar, InterfaceC0445d interfaceC0445d, p021v.b bVar) {
        return new c(executor, eVar, xVar, interfaceC0445d, bVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.f3870a.get(), (e) this.f3871b.get(), (x) this.f3872c.get(), (InterfaceC0445d) this.f3873d.get(), (p021v.b) this.f3874e.get());
    }
}
