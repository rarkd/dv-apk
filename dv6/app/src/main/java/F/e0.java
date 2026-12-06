package F;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f283f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f288e;

    public e0(String str, String str2, int i2, boolean z2) {
        AbstractC0066n.e(str);
        this.f284a = str;
        AbstractC0066n.e(str2);
        this.f285b = str2;
        this.f286c = null;
        this.f287d = i2;
        this.f288e = z2;
    }

    public final int a() {
        return this.f287d;
    }

    public final ComponentName b() {
        return this.f286c;
    }

    public final Intent c(Context context) {
        Bundle bundleCall;
        if (this.f284a == null) {
            return new Intent().setComponent(this.f286c);
        }
        Intent intent = null;
        if (this.f288e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f284a);
            try {
                bundleCall = context.getContentResolver().call(f283f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e2) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e2.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f284a)));
            }
        }
        return intent != null ? intent : new Intent(this.f284a).setPackage(this.f285b);
    }

    public final String d() {
        return this.f285b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return AbstractC0065m.a(this.f284a, e0Var.f284a) && AbstractC0065m.a(this.f285b, e0Var.f285b) && AbstractC0065m.a(this.f286c, e0Var.f286c) && this.f287d == e0Var.f287d && this.f288e == e0Var.f288e;
    }

    public final int hashCode() {
        return AbstractC0065m.b(this.f284a, this.f285b, this.f286c, Integer.valueOf(this.f287d), Boolean.valueOf(this.f288e));
    }

    public final String toString() {
        String str = this.f284a;
        if (str != null) {
            return str;
        }
        AbstractC0066n.i(this.f286c);
        return this.f286c.flattenToString();
    }
}
