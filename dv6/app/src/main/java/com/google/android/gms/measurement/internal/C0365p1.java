package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0365p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f2398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f2399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0384t1 f2400d;

    public C0365p1(C0384t1 c0384t1, String str, Bundle bundle) {
        this.f2400d = c0384t1;
        AbstractC0066n.e("default_event_parameters");
        this.f2397a = "default_event_parameters";
        this.f2398b = new Bundle();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    public final Bundle a() {
        byte b2;
        if (this.f2399c == null) {
            String string = this.f2400d.o().getString(this.f2397a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode == 115 && string3.equals("s")) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                } else if (string3.equals("l")) {
                                    b2 = 2;
                                } else {
                                    b2 = -1;
                                }
                            } else if (string3.equals("d")) {
                                b2 = 1;
                            } else {
                                b2 = -1;
                            }
                            if (b2 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b2 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b2 != 2) {
                                this.f2400d.f2160a.f().r().b("Unrecognized persisted bundle type. Type", string3);
                            } else {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            this.f2400d.f2160a.f().r().a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f2399c = bundle;
                } catch (JSONException unused2) {
                    this.f2400d.f2160a.f().r().a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f2399c == null) {
                this.f2399c = this.f2398b;
            }
        }
        return this.f2399c;
    }

    public final void b(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor editorEdit = this.f2400d.o().edit();
        if (bundle.size() == 0) {
            editorEdit.remove(this.f2397a);
        } else {
            String str = this.f2397a;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            this.f2400d.f2160a.f().r().b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e2) {
                        this.f2400d.f2160a.f().r().b("Cannot serialize bundle value to SharedPreferences", e2);
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f2399c = bundle;
    }
}
