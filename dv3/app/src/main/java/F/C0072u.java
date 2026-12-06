package F;

import android.os.Bundle;

/* JADX INFO: renamed from: F.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0072u implements D.a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0072u f357b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f358a;

    /* JADX INFO: renamed from: F.u$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f359a;

        /* synthetic */ a(AbstractC0074w abstractC0074w) {
        }

        public C0072u a() {
            return new C0072u(this.f359a, null);
        }
    }

    /* synthetic */ C0072u(String str, AbstractC0075x abstractC0075x) {
        this.f358a = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f358a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0072u) {
            return AbstractC0065m.a(this.f358a, ((C0072u) obj).f358a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0065m.b(this.f358a);
    }
}
