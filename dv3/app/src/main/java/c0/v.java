package c0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class v implements j0.d, j0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f796a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f797b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f798c;

    v(Executor executor) {
        this.f798c = executor;
    }

    private synchronized Set e(j0.a aVar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Map.Entry entry, j0.a aVar) {
        ((j0.b) entry.getKey()).a(aVar);
    }

    @Override // j0.d
    public void a(Class cls, j0.b bVar) {
        b(cls, this.f798c, bVar);
    }

    @Override // j0.d
    public synchronized void b(Class cls, Executor executor, j0.b bVar) {
        try {
            D.b(cls);
            D.b(bVar);
            D.b(executor);
            if (!this.f796a.containsKey(cls)) {
                this.f796a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f796a.get(cls)).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    void d() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f797b;
                if (queue != null) {
                    this.f797b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                p012m.b.a(it.next());
                g(null);
            }
        }
    }

    public void g(final j0.a aVar) {
        D.b(aVar);
        synchronized (this) {
            try {
                Queue queue = this.f797b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry entry : e(aVar)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, aVar) { // from class: c0.u

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ Map.Entry f795i;

                        @Override // java.lang.Runnable
                        public final void run() {
                            v.f(this.f795i, null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
