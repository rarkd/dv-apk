package com.google.android.gms.auth.api.signin;

import F.AbstractC0066n;
import G.c;
import J.d;
import J.g;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInAccount extends G.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static d f826v = g.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Uri f832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f833o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f834p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f835q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    List f836r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f837s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Set f839u = new HashSet();

    GoogleSignInAccount(int i2, String str, String str2, String str3, String str4, Uri uri, String str5, long j2, String str6, List list, String str7, String str8) {
        this.f827i = i2;
        this.f828j = str;
        this.f829k = str2;
        this.f830l = str3;
        this.f831m = str4;
        this.f832n = uri;
        this.f833o = str5;
        this.f834p = j2;
        this.f835q = str6;
        this.f836r = list;
        this.f837s = str7;
        this.f838t = str8;
    }

    public static GoogleSignInAccount t(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l2, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l2.longValue(), AbstractC0066n.e(str7), new ArrayList((Collection) AbstractC0066n.i(set)), str5, str6);
    }

    public static GoogleSignInAccount u(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j2 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            hashSet.add(new Scope(jSONArray.getString(i2)));
        }
        GoogleSignInAccount googleSignInAccountT = t(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j2), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountT.f833o = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountT;
    }

    public String d() {
        return this.f831m;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f835q.equals(this.f835q) && googleSignInAccount.r().equals(r());
    }

    public String g() {
        return this.f830l;
    }

    public String h() {
        return this.f838t;
    }

    public int hashCode() {
        return ((this.f835q.hashCode() + 527) * 31) + r().hashCode();
    }

    public String j() {
        return this.f837s;
    }

    public String k() {
        return this.f828j;
    }

    public String l() {
        return this.f829k;
    }

    public Uri p() {
        return this.f832n;
    }

    public Set r() {
        HashSet hashSet = new HashSet(this.f836r);
        hashSet.addAll(this.f839u);
        return hashSet;
    }

    public String s() {
        return this.f833o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = c.a(parcel);
        c.i(parcel, 1, this.f827i);
        c.n(parcel, 2, k(), false);
        c.n(parcel, 3, l(), false);
        c.n(parcel, 4, g(), false);
        c.n(parcel, 5, d(), false);
        c.m(parcel, 6, p(), i2, false);
        c.n(parcel, 7, s(), false);
        c.k(parcel, 8, this.f834p);
        c.n(parcel, 9, this.f835q, false);
        c.q(parcel, 10, this.f836r, false);
        c.n(parcel, 11, j(), false);
        c.n(parcel, 12, h(), false);
        c.b(parcel, iA);
    }
}
