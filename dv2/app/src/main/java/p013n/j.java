package p013n;

import android.content.Context;
import p014o.b;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3215c;

    public j(a aVar, a aVar2, a aVar3) {
        this.f3213a = aVar;
        this.f3214b = aVar2;
        this.f3215c = aVar3;
    }

    public static j a(a aVar, a aVar2, a aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static i c(Context context, p022w.a aVar, p022w.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f3213a.get(), (p022w.a) this.f3214b.get(), (p022w.a) this.f3215c.get());
    }
}
