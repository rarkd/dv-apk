package u0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f4091b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f4092a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar = f4091b;
        if (dVar == null) {
            synchronized (d.class) {
                try {
                    dVar = f4091b;
                    if (dVar == null) {
                        dVar = new d();
                        f4091b = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dVar;
    }

    Set b() {
        Set setUnmodifiableSet;
        synchronized (this.f4092a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f4092a);
        }
        return setUnmodifiableSet;
    }
}
