package W;

import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D.a.g f458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D.a.g f459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D.a.AbstractC0000a f460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final D.a.AbstractC0000a f461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Scope f462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Scope f463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final D.a f464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final D.a f465h;

    static {
        D.a.g gVar = new D.a.g();
        f458a = gVar;
        D.a.g gVar2 = new D.a.g();
        f459b = gVar2;
        b bVar = new b();
        f460c = bVar;
        c cVar = new c();
        f461d = cVar;
        f462e = new Scope("profile");
        f463f = new Scope("email");
        f464g = new D.a("SignIn.API", bVar, gVar);
        f465h = new D.a("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
