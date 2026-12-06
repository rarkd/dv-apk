package p025z;

import F.AbstractC0066n;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lock f4124c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f4125d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f4126a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f4127b;

    a(Context context) {
        this.f4127b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static a a(Context context) {
        AbstractC0066n.i(context);
        f4124c.lock();
        try {
            if (f4125d == null) {
                f4125d = new a(context.getApplicationContext());
            }
            return f4125d;
        } finally {
            f4124c.unlock();
        }
    }

    private static final String d(String str, String str2) {
        return str + ":" + str2;
    }

    public GoogleSignInAccount b() {
        String strC;
        String strC2 = c("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strC2) || (strC = c(d("googleSignInAccount", strC2))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.u(strC);
        } catch (JSONException unused) {
            return null;
        }
    }

    protected final String c(String str) {
        this.f4126a.lock();
        try {
            return this.f4127b.getString(str, null);
        } finally {
            this.f4126a.unlock();
        }
    }
}
