package p019t;

import java.util.concurrent.Executor;
import p014o.b;
import p020u.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4002d;

    public w(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f3999a = aVar;
        this.f4000b = aVar2;
        this.f4001c = aVar3;
        this.f4002d = aVar4;
    }

    public static w a(a aVar, a aVar2, a aVar3, a aVar4) {
        return new w(aVar, aVar2, aVar3, aVar4);
    }

    public static v c(Executor executor, InterfaceC0445d interfaceC0445d, x xVar, p021v.b bVar) {
        return new v(executor, interfaceC0445d, xVar, bVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.f3999a.get(), (InterfaceC0445d) this.f4000b.get(), (x) this.f4001c.get(), (p021v.b) this.f4002d.get());
    }
}
