package c0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class q {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0099d f786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f787b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f788c = new HashSet();

        b(C0099d c0099d) {
            this.f786a = c0099d;
        }

        void a(b bVar) {
            this.f787b.add(bVar);
        }

        void b(b bVar) {
            this.f788c.add(bVar);
        }

        C0099d c() {
            return this.f786a;
        }

        Set d() {
            return this.f787b;
        }

        boolean e() {
            return this.f787b.isEmpty();
        }

        boolean f() {
            return this.f788c.isEmpty();
        }

        void g(b bVar) {
            this.f788c.remove(bVar);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f790b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f789a.equals(this.f789a) && cVar.f790b == this.f790b;
        }

        public int hashCode() {
            return ((this.f789a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f790b).hashCode();
        }

        private c(Class cls, boolean z2) {
            this.f789a = cls;
            this.f790b = z2;
        }
    }

    static void a(List list) {
        Set<b> setC = c(list);
        Set setB = b(setC);
        int i2 = 0;
        while (!setB.isEmpty()) {
            b bVar = (b) setB.iterator().next();
            setB.remove(bVar);
            i2++;
            for (b bVar2 : bVar.d()) {
                bVar2.g(bVar);
                if (bVar2.f()) {
                    setB.add(bVar2);
                }
            }
        }
        if (i2 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : setC) {
            if (!bVar3.f() && !bVar3.e()) {
                arrayList.add(bVar3.c());
            }
        }
        throw new s(arrayList);
    }

    private static Set b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set c(List list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (r rVar : bVar.c().e()) {
                            if (rVar.d() && (set = (Set) map.get(new c(rVar.b(), rVar.f()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C0099d c0099d = (C0099d) it.next();
            b bVar3 = new b(c0099d);
            for (Class cls : c0099d.h()) {
                c cVar = new c(cls, !c0099d.n());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f790b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
                set2.add(bVar3);
            }
        }
    }
}
