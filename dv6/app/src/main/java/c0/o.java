package c0;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class o extends AbstractC0096a implements e0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final m0.b f773h = new m0.b() { // from class: c0.k
        @Override // m0.b
        public final Object get() {
            return Collections.emptySet();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f780g;

    public static b h(Executor executor) {
        return new b(executor);
    }

    private void i(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f777d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((m0.b) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f780g.a(componentRegistrar));
                        it.remove();
                    }
                } catch (w e2) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e2);
                }
            }
            if (this.f774a.isEmpty()) {
                q.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f774a.keySet());
                arrayList2.addAll(list);
                q.a(arrayList2);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                final C0099d c0099d = (C0099d) it2.next();
                this.f774a.put(c0099d, new x(new m0.b() { // from class: c0.l
                    @Override // m0.b
                    public final Object get() {
                        return this.f767a.m(c0099d);
                    }
                }));
            }
            arrayList.addAll(r(list));
            arrayList.addAll(s());
            q();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        p();
    }

    private void j(Map map, boolean z2) {
        for (Map.Entry entry : map.entrySet()) {
            C0099d c0099d = (C0099d) entry.getKey();
            m0.b bVar = (m0.b) entry.getValue();
            if (c0099d.l() || (c0099d.m() && z2)) {
                bVar.get();
            }
        }
        this.f778e.d();
    }

    private static List l(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object m(C0099d c0099d) {
        return c0099d.f().a(new E(c0099d, this));
    }

    private void p() {
        Boolean bool = (Boolean) this.f779f.get();
        if (bool != null) {
            j(this.f774a, bool.booleanValue());
        }
    }

    private void q() {
        for (C0099d c0099d : this.f774a.keySet()) {
            for (r rVar : c0099d.e()) {
                if (rVar.f() && !this.f776c.containsKey(rVar.b())) {
                    this.f776c.put(rVar.b(), y.b(Collections.emptySet()));
                } else if (this.f775b.containsKey(rVar.b())) {
                    continue;
                } else {
                    if (rVar.e()) {
                        throw new z(String.format("Unsatisfied dependency for component %s: %s", c0099d, rVar.b()));
                    }
                    if (!rVar.f()) {
                        this.f775b.put(rVar.b(), C.c());
                    }
                }
            }
        }
    }

    private List r(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0099d c0099d = (C0099d) it.next();
            if (c0099d.n()) {
                final m0.b bVar = (m0.b) this.f774a.get(c0099d);
                for (Class cls : c0099d.h()) {
                    if (this.f775b.containsKey(cls)) {
                        final C c2 = (C) ((m0.b) this.f775b.get(cls));
                        arrayList.add(new Runnable() { // from class: c0.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                c2.f(bVar);
                            }
                        });
                    } else {
                        this.f775b.put(cls, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List s() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f774a.entrySet()) {
            C0099d c0099d = (C0099d) entry.getKey();
            if (!c0099d.n()) {
                m0.b bVar = (m0.b) entry.getValue();
                for (Class cls : c0099d.h()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f776c.containsKey(entry2.getKey())) {
                final y yVar = (y) this.f776c.get(entry2.getKey());
                for (final m0.b bVar2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: c0.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            yVar.a(bVar2);
                        }
                    });
                }
            } else {
                this.f776c.put((Class) entry2.getKey(), y.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // c0.AbstractC0096a, c0.InterfaceC0100e
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // c0.InterfaceC0100e
    public synchronized m0.b b(Class cls) {
        D.c(cls, "Null interface requested.");
        return (m0.b) this.f775b.get(cls);
    }

    @Override // c0.AbstractC0096a, c0.InterfaceC0100e
    public /* bridge */ /* synthetic */ Set c(Class cls) {
        return super.c(cls);
    }

    @Override // c0.InterfaceC0100e
    public synchronized m0.b d(Class cls) {
        y yVar = (y) this.f776c.get(cls);
        if (yVar != null) {
            return yVar;
        }
        return f773h;
    }

    public void k(boolean z2) {
        HashMap map;
        if (E.x.a(this.f779f, null, Boolean.valueOf(z2))) {
            synchronized (this) {
                map = new HashMap(this.f774a);
            }
            j(map, z2);
        }
    }

    private o(Executor executor, Iterable iterable, Collection collection, j jVar) {
        this.f774a = new HashMap();
        this.f775b = new HashMap();
        this.f776c = new HashMap();
        this.f779f = new AtomicReference();
        v vVar = new v(executor);
        this.f778e = vVar;
        this.f780g = jVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0099d.q(vVar, v.class, j0.d.class, j0.c.class));
        arrayList.add(C0099d.q(this, e0.a.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C0099d c0099d = (C0099d) it.next();
            if (c0099d != null) {
                arrayList.add(c0099d);
            }
        }
        this.f777d = l(iterable);
        i(arrayList);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f782b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f783c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private j f784d = j.f766a;

        b(Executor executor) {
            this.f781a = executor;
        }

        public b b(C0099d c0099d) {
            this.f783c.add(c0099d);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f782b.add(new m0.b() { // from class: c0.p
                @Override // m0.b
                public final Object get() {
                    return o.b.f(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.f782b.addAll(collection);
            return this;
        }

        public o e() {
            return new o(this.f781a, this.f782b, this.f783c, this.f784d);
        }

        public b g(j jVar) {
            this.f784d = jVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ComponentRegistrar f(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
