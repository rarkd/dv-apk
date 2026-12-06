package D;

import E.C0052a;
import E.j;
import E.n;
import E.v;
import F.AbstractC0055c;
import F.AbstractC0066n;
import F.C0056d;
import J.k;
import Z.AbstractC0091i;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.l;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D.a f145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D.a.d f146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E.b f147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Looper f148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.b f152j;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f153c = new C0001a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f155b;

        /* JADX INFO: renamed from: D.d$a$a, reason: collision with other inner class name */
        public static class C0001a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private j f156a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f157b;

            public a a() {
                if (this.f156a == null) {
                    this.f156a = new C0052a();
                }
                if (this.f157b == null) {
                    this.f157b = Looper.getMainLooper();
                }
                return new a(this.f156a, this.f157b);
            }
        }

        private a(j jVar, Account account, Looper looper) {
            this.f154a = jVar;
            this.f155b = looper;
        }
    }

    private d(Context context, Activity activity, D.a aVar, D.a.d dVar, a aVar2) {
        AbstractC0066n.j(context, "Null context is not permitted.");
        AbstractC0066n.j(aVar, "Api must not be null.");
        AbstractC0066n.j(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f143a = context.getApplicationContext();
        String str = null;
        if (k.k()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", null).invoke(context, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f144b = str;
        this.f145c = aVar;
        this.f146d = dVar;
        this.f148f = aVar2.f155b;
        E.b bVarA = E.b.a(aVar, dVar, str);
        this.f147e = bVarA;
        this.f150h = new n(this);
        com.google.android.gms.common.api.internal.b bVarX = com.google.android.gms.common.api.internal.b.x(this.f143a);
        this.f152j = bVarX;
        this.f149g = bVarX.m();
        this.f151i = aVar2.f154a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            com.google.android.gms.common.api.internal.f.u(activity, bVarX, bVarA);
        }
        bVarX.b(this);
    }

    private final AbstractC0091i i(int i2, com.google.android.gms.common.api.internal.c cVar) {
        Z.j jVar = new Z.j();
        this.f152j.D(this, i2, cVar, jVar, this.f151i);
        return jVar.a();
    }

    protected C0056d.a b() {
        C0056d.a aVar = new C0056d.a();
        aVar.d(null);
        aVar.c(Collections.emptySet());
        aVar.e(this.f143a.getClass().getName());
        aVar.b(this.f143a.getPackageName());
        return aVar;
    }

    public AbstractC0091i c(com.google.android.gms.common.api.internal.c cVar) {
        return i(2, cVar);
    }

    public final E.b d() {
        return this.f147e;
    }

    protected String e() {
        return this.f144b;
    }

    public final int f() {
        return this.f149g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final D.a.f g(Looper looper, l lVar) {
        D.a.f fVarA = ((D.a.AbstractC0000a) AbstractC0066n.i(this.f145c.a())).a(this.f143a, looper, b().a(), this.f146d, lVar, lVar);
        String strE = e();
        if (strE != null && (fVarA instanceof AbstractC0055c)) {
            ((AbstractC0055c) fVarA).P(strE);
        }
        if (strE == null || !(fVarA instanceof E.g)) {
            return fVarA;
        }
        p012m.b.a(fVarA);
        throw null;
    }

    public final v h(Context context, Handler handler) {
        return new v(context, handler, b().a());
    }

    public d(Context context, D.a aVar, D.a.d dVar, a aVar2) {
        this(context, null, aVar, dVar, aVar2);
    }
}
