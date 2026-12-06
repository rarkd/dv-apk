package a0;

import F.AbstractC0065m;
import F.AbstractC0066n;
import F.C0069q;
import J.m;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f626g;

    private k(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        AbstractC0066n.m(!m.a(str), "ApplicationId must be set.");
        this.f621b = str;
        this.f620a = str2;
        this.f622c = str3;
        this.f623d = str4;
        this.f624e = str5;
        this.f625f = str6;
        this.f626g = str7;
    }

    public static k a(Context context) {
        C0069q c0069q = new C0069q(context);
        String strA = c0069q.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new k(strA, c0069q.a("google_api_key"), c0069q.a("firebase_database_url"), c0069q.a("ga_trackingId"), c0069q.a("gcm_defaultSenderId"), c0069q.a("google_storage_bucket"), c0069q.a("project_id"));
    }

    public String b() {
        return this.f620a;
    }

    public String c() {
        return this.f621b;
    }

    public String d() {
        return this.f624e;
    }

    public String e() {
        return this.f626g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return AbstractC0065m.a(this.f621b, kVar.f621b) && AbstractC0065m.a(this.f620a, kVar.f620a) && AbstractC0065m.a(this.f622c, kVar.f622c) && AbstractC0065m.a(this.f623d, kVar.f623d) && AbstractC0065m.a(this.f624e, kVar.f624e) && AbstractC0065m.a(this.f625f, kVar.f625f) && AbstractC0065m.a(this.f626g, kVar.f626g);
    }

    public int hashCode() {
        return AbstractC0065m.b(this.f621b, this.f620a, this.f622c, this.f623d, this.f624e, this.f625f, this.f626g);
    }

    public String toString() {
        return AbstractC0065m.c(this).a("applicationId", this.f621b).a("apiKey", this.f620a).a("databaseUrl", this.f622c).a("gcmSenderId", this.f624e).a("storageBucket", this.f625f).a("projectId", this.f626g).toString();
    }
}
