package F;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: renamed from: F.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0069q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f354b;

    public C0069q(Context context) {
        AbstractC0066n.i(context);
        Resources resources = context.getResources();
        this.f353a = resources;
        this.f354b = resources.getResourcePackageName(C.p.f132a);
    }

    public String a(String str) {
        int identifier = this.f353a.getIdentifier(str, "string", this.f354b);
        if (identifier == 0) {
            return null;
        }
        return this.f353a.getString(identifier);
    }
}
