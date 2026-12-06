package p018s;

import android.content.Context;
import p014o.b;
import p014o.d;
import p019t.f;
import p019t.x;
import p020u.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3879d;

    public i(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f3876a = aVar;
        this.f3877b = aVar2;
        this.f3878c = aVar3;
        this.f3879d = aVar4;
    }

    public static i a(a aVar, a aVar2, a aVar3, a aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static x c(Context context, InterfaceC0445d interfaceC0445d, f fVar, p022w.a aVar) {
        return (x) d.c(h.a(context, interfaceC0445d, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.f3876a.get(), (InterfaceC0445d) this.f3877b.get(), (f) this.f3878c.get(), (p022w.a) this.f3879d.get());
    }
}
