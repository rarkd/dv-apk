package E;

import C.C0038b;
import F.AbstractC0066n;
import F.C0056d;
import F.I;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v extends X.d implements D.e.a, D.e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final D.a.AbstractC0000a f177h = W.d.f460c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D.a.AbstractC0000a f180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0056d f182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private W.e f183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u f184g;

    public v(Context context, Handler handler, C0056d c0056d) {
        D.a.AbstractC0000a abstractC0000a = f177h;
        this.f178a = context;
        this.f179b = handler;
        this.f182e = (C0056d) AbstractC0066n.j(c0056d, "ClientSettings must not be null");
        this.f181d = c0056d.e();
        this.f180c = abstractC0000a;
    }

    static /* bridge */ /* synthetic */ void N(v vVar, X.l lVar) {
        C0038b c0038bD = lVar.d();
        if (c0038bD.k()) {
            I i2 = (I) AbstractC0066n.i(lVar.g());
            C0038b c0038bD2 = i2.d();
            if (!c0038bD2.k()) {
                String strValueOf = String.valueOf(c0038bD2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                vVar.f184g.c(c0038bD2);
                vVar.f183f.j();
                return;
            }
            vVar.f184g.a(i2.g(), vVar.f181d);
        } else {
            vVar.f184g.c(c0038bD);
        }
        vVar.f183f.j();
    }

    @Override // X.f
    public final void D(X.l lVar) {
        this.f179b.post(new t(this, lVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [D.a$f, W.e] */
    public final void O(u uVar) {
        W.e eVar = this.f183f;
        if (eVar != null) {
            eVar.j();
        }
        this.f182e.i(Integer.valueOf(System.identityHashCode(this)));
        D.a.AbstractC0000a abstractC0000a = this.f180c;
        Context context = this.f178a;
        Looper looper = this.f179b.getLooper();
        C0056d c0056d = this.f182e;
        this.f183f = abstractC0000a.a(context, looper, c0056d, c0056d.f(), this, this);
        this.f184g = uVar;
        Set set = this.f181d;
        if (set == null || set.isEmpty()) {
            this.f179b.post(new s(this));
        } else {
            this.f183f.n();
        }
    }

    public final void P() {
        W.e eVar = this.f183f;
        if (eVar != null) {
            eVar.j();
        }
    }

    @Override // E.c
    public final void a(int i2) {
        this.f183f.j();
    }

    @Override // E.h
    public final void e(C0038b c0038b) {
        this.f184g.c(c0038b);
    }

    @Override // E.c
    public final void f(Bundle bundle) {
        this.f183f.e(this);
    }
}
