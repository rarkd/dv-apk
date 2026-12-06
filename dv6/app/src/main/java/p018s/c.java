package p018s;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p010k.h;
import p012m.j;
import p012m.p;
import p012m.u;
import p013n.e;
import p013n.m;
import p019t.x;
import p020u.InterfaceC0445d;
import p021v.b;

/* JADX INFO: loaded from: classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f3864f = Logger.getLogger(u.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f3865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f3866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0445d f3868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f3869e;

    public c(Executor executor, e eVar, x xVar, InterfaceC0445d interfaceC0445d, b bVar) {
        this.f3866b = executor;
        this.f3867c = eVar;
        this.f3865a = xVar;
        this.f3868d = interfaceC0445d;
        this.f3869e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(p pVar, j jVar) {
        this.f3868d.j(pVar, jVar);
        this.f3865a.a(pVar, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(final p pVar, h hVar, j jVar) {
        try {
            m mVarA = this.f3867c.a(pVar.b());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", pVar.b());
                f3864f.warning(str);
                hVar.a(new IllegalArgumentException(str));
            } else {
                final j jVarA = mVarA.a(jVar);
                this.f3869e.a(new b.a() { // from class: s.b
                    @Override // v.b.a
                    public final Object execute() {
                        return this.f3861a.d(pVar, jVarA);
                    }
                });
                hVar.a(null);
            }
        } catch (Exception e2) {
            f3864f.warning("Error scheduling event " + e2.getMessage());
            hVar.a(e2);
        }
    }

    @Override // p018s.e
    public void a(final p pVar, final j jVar, final h hVar) {
        this.f3866b.execute(new Runnable() { // from class: s.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f3857i.e(pVar, hVar, jVar);
            }
        });
    }
}
