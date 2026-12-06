package p019t;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p012m.p;
import p020u.InterfaceC0445d;
import p021v.b;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f3995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0445d f3996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f3997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f3998d;

    v(Executor executor, InterfaceC0445d interfaceC0445d, x xVar, b bVar) {
        this.f3995a = executor;
        this.f3996b = interfaceC0445d;
        this.f3997c = xVar;
        this.f3998d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d() {
        Iterator it = this.f3996b.m().iterator();
        while (it.hasNext()) {
            this.f3997c.a((p) it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f3998d.a(new b.a() { // from class: t.u
            @Override // v.b.a
            public final Object execute() {
                return this.f3994a.d();
            }
        });
    }

    public void c() {
        this.f3995a.execute(new Runnable() { // from class: t.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f3993i.e();
            }
        });
    }
}
