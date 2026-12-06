package p020u;

import android.content.Context;
import p014o.b;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class V implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4046c;

    public V(a aVar, a aVar2, a aVar3) {
        this.f4044a = aVar;
        this.f4045b = aVar2;
        this.f4046c = aVar3;
    }

    public static V a(a aVar, a aVar2, a aVar3) {
        return new V(aVar, aVar2, aVar3);
    }

    public static U c(Context context, String str, int i2) {
        return new U(context, str, i2);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U get() {
        return c((Context) this.f4044a.get(), (String) this.f4045b.get(), ((Integer) this.f4046c.get()).intValue());
    }
}
