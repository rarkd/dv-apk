package p019t;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p010k.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p022w.a f3944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f3945b = new HashMap();

        public a a(d dVar, b bVar) {
            this.f3945b.put(dVar, bVar);
            return this;
        }

        public f b() {
            if (this.f3944a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f3945b.keySet().size() < d.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f3945b;
            this.f3945b = new HashMap();
            return f.d(this.f3944a, map);
        }

        public a c(p022w.a aVar) {
            this.f3944a = aVar;
            return this;
        }
    }

    public static abstract class b {

        public static abstract class a {
            public abstract b a();

            public abstract a b(long j2);

            public abstract a c(Set set);

            public abstract a d(long j2);
        }

        public static a a() {
            return new t.c.b().c(Collections.emptySet());
        }

        abstract long b();

        abstract Set c();

        abstract long d();
    }

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i2, long j2) {
        int i3 = i2 - 1;
        return (long) (Math.pow(3.0d, i3) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * ((long) i3))));
    }

    public static a b() {
        return new a();
    }

    static f d(p022w.a aVar, Map map) {
        return new p019t.b(aVar, map);
    }

    public static f f(p022w.a aVar) {
        return b().a(d.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(d.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(d.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static Set i(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    private void j(JobInfo.Builder builder, Set set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, d dVar, long j2, int i2) {
        builder.setMinimumLatency(g(dVar, j2, i2));
        j(builder, ((b) h().get(dVar)).c());
        return builder;
    }

    abstract p022w.a e();

    public long g(d dVar, long j2, int i2) {
        long jA = j2 - e().a();
        b bVar = (b) h().get(dVar);
        return Math.min(Math.max(a(i2, bVar.b()), jA), bVar.d());
    }

    abstract Map h();
}
