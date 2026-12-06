package c0;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class y implements m0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set f803b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set f802a = Collections.newSetFromMap(new ConcurrentHashMap());

    y(Collection collection) {
        this.f802a.addAll(collection);
    }

    static y b(Collection collection) {
        return new y((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator it = this.f802a.iterator();
            while (it.hasNext()) {
                this.f803b.add(((m0.b) it.next()).get());
            }
            this.f802a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void a(m0.b bVar) {
        try {
            if (this.f803b == null) {
                this.f802a.add(bVar);
            } else {
                this.f803b.add(bVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // m0.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f803b == null) {
            synchronized (this) {
                try {
                    if (this.f803b == null) {
                        this.f803b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f803b);
    }
}
