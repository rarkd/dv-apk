package p020u;

import p014o.b;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class N implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f4033e;

    public N(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.f4029a = aVar;
        this.f4030b = aVar2;
        this.f4031c = aVar3;
        this.f4032d = aVar4;
        this.f4033e = aVar5;
    }

    public static N a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new N(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static M c(p022w.a aVar, p022w.a aVar2, Object obj, Object obj2, a aVar3) {
        return new M(aVar, aVar2, (AbstractC0446e) obj, (U) obj2, aVar3);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c((p022w.a) this.f4029a.get(), (p022w.a) this.f4030b.get(), this.f4031c.get(), this.f4032d.get(), this.f4033e);
    }
}
