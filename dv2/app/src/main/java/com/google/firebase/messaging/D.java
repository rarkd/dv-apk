package com.google.firebase.messaging;

import B.C0035c;
import Z.AbstractC0091i;
import Z.InterfaceC0083a;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.d f2632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f2633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0035c f2634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m0.b f2635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m0.b f2636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n0.e f2637f;

    D(a0.d dVar, I i2, m0.b bVar, m0.b bVar2, n0.e eVar) {
        this(dVar, i2, new C0035c(dVar.j()), bVar, bVar2, eVar);
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC0091i c(AbstractC0091i abstractC0091i) {
        return abstractC0091i.f(new ExecutorC0423g(), new InterfaceC0083a() { // from class: com.google.firebase.messaging.C
            @Override // Z.InterfaceC0083a
            public final Object a(AbstractC0091i abstractC0091i2) {
                return this.f2631a.h(abstractC0091i2);
            }
        });
    }

    private String d() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.f2632a.l().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String f(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean g(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String h(AbstractC0091i abstractC0091i) {
        return f((Bundle) abstractC0091i.j(IOException.class));
    }

    private void i(String str, String str2, Bundle bundle) {
        k0.k.a aVarB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f2632a.m().c());
        bundle.putString("gmsv", Integer.toString(this.f2633b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f2633b.a());
        bundle.putString("app_ver_name", this.f2633b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.g) Z.l.a(this.f2637f.b(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException e2) {
            e = e2;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e3) {
            e = e3;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Z.l.a(this.f2637f.a()));
        bundle.putString("cliv", "fcm-23.1.1");
        k0.k kVar = (k0.k) this.f2636e.get();
        u0.i iVar = (u0.i) this.f2635d.get();
        if (kVar == null || iVar == null || (aVarB = kVar.b("fire-iid")) == k0.k.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.a()));
        bundle.putString("Firebase-Client", iVar.a());
    }

    private AbstractC0091i j(String str, String str2, Bundle bundle) {
        try {
            i(str, str2, bundle);
            return this.f2634c.a(bundle);
        } catch (InterruptedException | ExecutionException e2) {
            return Z.l.d(e2);
        }
    }

    AbstractC0091i e() {
        return c(j(I.c(this.f2632a), "*", new Bundle()));
    }

    AbstractC0091i k(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return c(j(str, "/topics/" + str2, bundle));
    }

    AbstractC0091i l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return c(j(str, "/topics/" + str2, bundle));
    }

    D(a0.d dVar, I i2, C0035c c0035c, m0.b bVar, m0.b bVar2, n0.e eVar) {
        this.f2632a = dVar;
        this.f2633b = i2;
        this.f2634c = c0035c;
        this.f2635d = bVar;
        this.f2636e = bVar2;
        this.f2637f = eVar;
    }
}
