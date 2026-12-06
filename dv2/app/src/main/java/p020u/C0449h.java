package p020u;

import android.content.Context;
import p014o.b;
import p014o.d;
import y0.a;

/* JADX INFO: renamed from: u.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0449h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4062a;

    public C0449h(a aVar) {
        this.f4062a = aVar;
    }

    public static C0449h a(a aVar) {
        return new C0449h(aVar);
    }

    public static String c(Context context) {
        return (String) d.c(AbstractC0447f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f4062a.get());
    }
}
