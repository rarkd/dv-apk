package com.google.firebase.messaging;

/* JADX INFO: renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0417a implements g0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0.a f2726a = new C0417a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0010a implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0010a f2727a = new C0010a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f2728b = f0.c.a("projectNumber").b(i0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f0.c f2729c = f0.c.a("messageId").b(i0.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final f0.c f2730d = f0.c.a("instanceId").b(i0.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final f0.c f2731e = f0.c.a("messageType").b(i0.a.b().c(4).a()).a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final f0.c f2732f = f0.c.a("sdkPlatform").b(i0.a.b().c(5).a()).a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final f0.c f2733g = f0.c.a("packageName").b(i0.a.b().c(6).a()).a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final f0.c f2734h = f0.c.a("collapseKey").b(i0.a.b().c(7).a()).a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final f0.c f2735i = f0.c.a("priority").b(i0.a.b().c(8).a()).a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final f0.c f2736j = f0.c.a("ttl").b(i0.a.b().c(9).a()).a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final f0.c f2737k = f0.c.a("topic").b(i0.a.b().c(10).a()).a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final f0.c f2738l = f0.c.a("bulkId").b(i0.a.b().c(11).a()).a();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final f0.c f2739m = f0.c.a("event").b(i0.a.b().c(12).a()).a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final f0.c f2740n = f0.c.a("analyticsLabel").b(i0.a.b().c(13).a()).a();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final f0.c f2741o = f0.c.a("campaignId").b(i0.a.b().c(14).a()).a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final f0.c f2742p = f0.c.a("composerLabel").b(i0.a.b().c(15).a()).a();

        private C0010a() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(s0.a aVar, f0.e eVar) {
            eVar.e(f2728b, aVar.l());
            eVar.d(f2729c, aVar.h());
            eVar.d(f2730d, aVar.g());
            eVar.d(f2731e, aVar.i());
            eVar.d(f2732f, aVar.m());
            eVar.d(f2733g, aVar.j());
            eVar.d(f2734h, aVar.d());
            eVar.a(f2735i, aVar.k());
            eVar.a(f2736j, aVar.o());
            eVar.d(f2737k, aVar.n());
            eVar.e(f2738l, aVar.b());
            eVar.d(f2739m, aVar.f());
            eVar.d(f2740n, aVar.a());
            eVar.e(f2741o, aVar.c());
            eVar.d(f2742p, aVar.e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$b */
    private static final class b implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f2743a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f2744b = f0.c.a("messagingClientEvent").b(i0.a.b().c(1).a()).a();

        private b() {
        }

        @Override // f0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(s0.b bVar, f0.e eVar) {
            eVar.d(f2744b, bVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$c */
    private static final class c implements f0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f2745a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0.c f2746b = f0.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // f0.d
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            p012m.b.a(obj);
            b(null, (f0.e) obj2);
        }

        public void b(K k2, f0.e eVar) {
            throw null;
        }
    }

    private C0417a() {
    }

    @Override // g0.a
    public void a(g0.b bVar) {
        bVar.a(K.class, c.f2745a);
        bVar.a(s0.b.class, b.f2743a);
        bVar.a(s0.a.class, C0010a.f2727a);
    }
}
