package p012m;

import p014o.b;
import p018s.e;
import p019t.r;
import p019t.v;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3194e;

    public w(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.f3190a = aVar;
        this.f3191b = aVar2;
        this.f3192c = aVar3;
        this.f3193d = aVar4;
        this.f3194e = aVar5;
    }

    public static w a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new w(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static u c(p022w.a aVar, p022w.a aVar2, e eVar, r rVar, v vVar) {
        return new u(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((p022w.a) this.f3190a.get(), (p022w.a) this.f3191b.get(), (e) this.f3192c.get(), (r) this.f3193d.get(), (v) this.f3194e.get());
    }
}
