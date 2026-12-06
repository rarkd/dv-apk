package H;

import E.i;
import F.C0072u;
import F.InterfaceC0071t;
import F.r;
import Z.AbstractC0091i;
import Z.j;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class d extends D.d implements InterfaceC0071t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final D.a.g f366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final D.a.AbstractC0000a f367l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final D.a f368m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f369n = 0;

    static {
        D.a.g gVar = new D.a.g();
        f366k = gVar;
        c cVar = new c();
        f367l = cVar;
        f368m = new D.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, C0072u c0072u) {
        super(context, f368m, c0072u, D.d.a.f153c);
    }

    @Override // F.InterfaceC0071t
    public final AbstractC0091i a(final r rVar) {
        com.google.android.gms.common.api.internal.c.a aVarA = com.google.android.gms.common.api.internal.c.a();
        aVarA.d(P.d.f412a);
        aVarA.c(false);
        aVarA.b(new i() { // from class: H.b
            @Override // E.i
            public final void a(Object obj, Object obj2) {
                r rVar2 = rVar;
                int i2 = d.f369n;
                ((a) ((e) obj).D()).L(rVar2);
                ((j) obj2).c(null);
            }
        });
        return c(aVarA.a());
    }
}
