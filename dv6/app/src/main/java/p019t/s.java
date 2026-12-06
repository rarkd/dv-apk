package p019t;

import android.content.Context;
import java.util.concurrent.Executor;
import p013n.e;
import p014o.b;
import p020u.InterfaceC0444c;
import p020u.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class s implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f3989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f3990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f3991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f3992i;

    public s(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, a aVar9) {
        this.f3984a = aVar;
        this.f3985b = aVar2;
        this.f3986c = aVar3;
        this.f3987d = aVar4;
        this.f3988e = aVar5;
        this.f3989f = aVar6;
        this.f3990g = aVar7;
        this.f3991h = aVar8;
        this.f3992i = aVar9;
    }

    public static s a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, a aVar9) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static r c(Context context, e eVar, InterfaceC0445d interfaceC0445d, x xVar, Executor executor, p021v.b bVar, p022w.a aVar, p022w.a aVar2, InterfaceC0444c interfaceC0444c) {
        return new r(context, eVar, interfaceC0445d, xVar, executor, bVar, aVar, aVar2, interfaceC0444c);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.f3984a.get(), (e) this.f3985b.get(), (InterfaceC0445d) this.f3986c.get(), (x) this.f3987d.get(), (Executor) this.f3988e.get(), (p021v.b) this.f3989f.get(), (p022w.a) this.f3990g.get(), (p022w.a) this.f3991h.get(), (InterfaceC0444c) this.f3992i.get());
    }
}
