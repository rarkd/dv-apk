package E;

import F.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f165a;

    public d(Activity activity) {
        AbstractC0066n.j(activity, "Activity must not be null");
        this.f165a = activity;
    }

    public final Activity a() {
        return (Activity) this.f165a;
    }

    public final p006g.b b() {
        p012m.b.a(this.f165a);
        return null;
    }

    public final boolean c() {
        return this.f165a instanceof Activity;
    }

    public final boolean d() {
        return false;
    }
}
