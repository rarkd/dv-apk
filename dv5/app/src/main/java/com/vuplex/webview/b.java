package com.vuplex.webview;

import android.net.LocalSocket;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static KeyCharacterMap h = KeyCharacterMap.load(3);
    private static HashSet<String> i = new HashSet<>();
    private String a;
    private c b;
    private int c = 0;
    private LocalSocket d;
    private com.vuplex.android_websockets.c e;
    private String f;
    private String g;

    /* JADX INFO: renamed from: com.vuplex.webview.b$b, reason: collision with other inner class name */
    public interface InterfaceC0039b {
        void a();
    }

    public interface c {
        void a(int i);
    }

    public b(JSONObject jSONObject, LocalSocket localSocket) {
        this.a = jSONObject.getString("id");
        this.f = jSONObject.getString(ImagesContract.URL);
        if (jSONObject.has("webSocketDebuggerUrl")) {
            this.g = jSONObject.getString("webSocketDebuggerUrl");
        }
        this.d = localSocket;
    }

    public void a(InterfaceC0039b interfaceC0039b) {
        com.vuplex.android_websockets.c cVar = new com.vuplex.android_websockets.c(new com.vuplex.android_websockets.b(this.d), this.g.substring(5), new a(interfaceC0039b));
        this.e = cVar;
        cVar.a();
    }

    class a implements com.vuplex.android_websockets.c.d {
        final /* synthetic */ InterfaceC0039b a;

        @Override // com.vuplex.android_websockets.c.d
        public void a(Exception exc) {
        }

        @Override // com.vuplex.android_websockets.c.d
        public void a(byte[] bArr) {
        }

        a(InterfaceC0039b interfaceC0039b) {
            this.a = interfaceC0039b;
        }

        @Override // com.vuplex.android_websockets.c.d
        public void a() {
            b.i.add(b.this.a);
            this.a.a();
        }

        @Override // com.vuplex.android_websockets.c.d
        public void a(String str) {
            try {
                if (b.this.b == null || !str.contains("Runtime.executionContextCreated")) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getString(FirebaseAnalytics.Param.METHOD).equals("Runtime.executionContextCreated")) {
                    b.this.b.a(jSONObject.getJSONObject("params").getJSONObject("context").getInt("id"));
                }
            } catch (JSONException e) {
                Log.e("DevToolsPage", "An exception occurred while handling the message", e);
            }
        }

        @Override // com.vuplex.android_websockets.c.d
        public void a(int i, String str) {
            if (b.i.contains(b.this.a)) {
                b.i.remove(b.this.a);
            }
        }
    }

    public void c() {
        this.e.c();
    }

    public void a(String str) {
        KeyEvent[] events = h.getEvents(str.toCharArray());
        int keyCode = 0;
        if (events != null && events.length != 0) {
            keyCode = events[0].getKeyCode();
        }
        int i2 = keyCode;
        a(i2, 0, str, 0, str, "keyDown");
        a(i2, 0, str, 0, str, "keyUp");
    }

    public void a(int i2, int i3, String str, int i4, String str2) {
        a(i2, i3, str, i4, str2, "keyDown");
        a(i2, i3, str, i4, str2, "keyUp");
    }

    public void a(int i2, int i3, String str, int i4, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str3);
            if (i2 != 0) {
                jSONObject.put("nativeVirtualKeyCode", i2);
            }
            if (i3 != 0) {
                jSONObject.put("windowsVirtualKeyCode", i3);
            }
            jSONObject.put("key", str);
            jSONObject.put("modifiers", i4);
            if (str2 != null) {
                jSONObject.put("text", str2);
            }
            b("Input.dispatchKeyEvent", jSONObject);
        } catch (JSONException e) {
            Log.e("DevToolsPage", "An exception was thrown while dispatching a key event", e);
        }
    }

    public void a(int i2, int i3, String str, String str2, int i4) {
        int i5;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            jSONObject.put("x", i2);
            jSONObject.put("y", i3);
            jSONObject.put("button", str2);
            if (str2.equals("left")) {
                i5 = 1;
            } else if (str2.equals("right")) {
                i5 = 2;
            } else {
                i5 = str2.equals("middle") ? 4 : 0;
            }
            jSONObject.put("buttons", i5);
            jSONObject.put("clickCount", i4);
            b("Input.dispatchMouseEvent", jSONObject);
        } catch (JSONException e) {
            Log.e("DevToolsPage", "An exception was thrown while dispatching a mouse event", e);
        }
    }

    public void d() {
        try {
            b("Runtime.enable", null);
        } catch (Exception e) {
            Log.e("DevToolsPage", "An exception was thrown while enabling runtime events", e);
        }
    }

    public void a(int i2, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expression", str);
            jSONObject.put("contextId", i2);
            b("Runtime.evaluate", jSONObject);
        } catch (JSONException e) {
            Log.e("DevToolsPage", "An exception was thrown while evaluating the script", e);
        }
    }

    public String e() {
        return this.f;
    }

    public static ArrayList<b> a(String str, LocalSocket localSocket) {
        JSONArray jSONArray = new JSONArray(str);
        ArrayList<b> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(new b(jSONArray.getJSONObject(i2), localSocket));
        }
        return arrayList;
    }

    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", str);
            b("Input.insertText", jSONObject);
        } catch (JSONException e) {
            Log.e("DevToolsPage", "An exception was thrown while inserting text", e);
        }
    }

    public boolean f() {
        return i.contains(this.a);
    }

    public void a(c cVar) {
        this.b = cVar;
    }

    private JSONObject a(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", a());
        jSONObject2.put(FirebaseAnalytics.Param.METHOD, str);
        if (jSONObject != null) {
            jSONObject2.put("params", jSONObject);
        }
        return jSONObject2;
    }

    private int a() {
        int i2 = this.c + 1;
        this.c = i2;
        return i2;
    }

    private void b(String str, JSONObject jSONObject) {
        a(a(str, jSONObject));
    }

    private void a(JSONObject jSONObject) {
        if (this.e != null) {
            this.e.d(jSONObject.toString());
        }
    }
}
