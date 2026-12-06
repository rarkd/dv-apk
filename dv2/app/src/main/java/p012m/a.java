package p012m;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0.a f3107a = new a();

    /* JADX INFO: renamed from: m.a$a, reason: collision with other inner class name */
    private static final class C0015a implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0015a f3108a = new C0015a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f3109b = f0.c.a("window").b(i0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f0.c f3110c = f0.c.a("logSourceMetrics").b(i0.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final f0.c f3111d = f0.c.a("globalMetrics").b(i0.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final f0.c f3112e = f0.c.a("appNamespace").b(i0.a.b().c(4).a()).a();

        private C0015a() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p015p.a aVar, f0.e eVar) {
            eVar.d(f3109b, aVar.d());
            eVar.d(f3110c, aVar.c());
            eVar.d(f3111d, aVar.b());
            eVar.d(f3112e, aVar.a());
        }
    }

    private static final class b implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f3113a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f3114b = f0.c.a("storageMetrics").b(i0.a.b().c(1).a()).a();

        private b() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p015p.b bVar, f0.e eVar) {
            eVar.d(f3114b, bVar.a());
        }
    }

    private static final class c implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f3115a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f3116b = f0.c.a("eventsDroppedCount").b(i0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f0.c f3117c = f0.c.a("reason").b(i0.a.b().c(3).a()).a();

        private c() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p015p.c cVar, f0.e eVar) {
            eVar.e(f3116b, cVar.a());
            eVar.d(f3117c, cVar.b());
        }
    }

    private static final class d implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f3118a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f3119b = f0.c.a("logSource").b(i0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f0.c f3120c = f0.c.a("logEventDropped").b(i0.a.b().c(2).a()).a();

        private d() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p015p.d dVar, f0.e eVar) {
            eVar.d(f3119b, dVar.b());
            eVar.d(f3120c, dVar.a());
        }
    }

    private static final class e implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f3121a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f3122b = f0.c.d("clientMetrics");

        private e() {
        }

        @Override // f0.d
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            p012m.b.a(obj);
            b(null, (f0.e) obj2);
        }

        public void b(m mVar, f0.e eVar) {
            throw null;
        }
    }

    private static final class f implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f3123a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f3124b = f0.c.a("currentCacheSizeBytes").b(i0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f0.c f3125c = f0.c.a("maxCacheSizeBytes").b(i0.a.b().c(2).a()).a();

        private f() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p015p.e eVar, f0.e eVar2) {
            eVar2.e(f3124b, eVar.a());
            eVar2.e(f3125c, eVar.b());
        }
    }

    private static final class g implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f3126a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f3127b = f0.c.a("startMs").b(i0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f0.c f3128c = f0.c.a("endMs").b(i0.a.b().c(2).a()).a();

        private g() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p015p.f fVar, f0.e eVar) {
            eVar.e(f3127b, fVar.b());
            eVar.e(f3128c, fVar.a());
        }
    }

    private a() {
    }

    @Override // g0.a
    public void a(g0.b bVar) {
        bVar.a(m.class, e.f3121a);
        bVar.a(p015p.a.class, C0015a.f3108a);
        bVar.a(p015p.f.class, g.f3126a);
        bVar.a(p015p.d.class, d.f3118a);
        bVar.a(p015p.c.class, c.f3115a);
        bVar.a(p015p.b.class, b.f3113a);
        bVar.a(p015p.e.class, f.f3123a);
    }
}
