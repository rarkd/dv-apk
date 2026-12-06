package org.cocos2dx.javascript;

import android.util.Log;
import org.cocos2dx.lib.Cocos2dxActivity;
import org.cocos2dx.lib.Cocos2dxJavascriptJavaBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JsTool {
    public static AppActivity context = (AppActivity) Cocos2dxActivity.getContext();
    public static final String fName = "trigerCallback";
    public static final String objPath = "cc.vv.PlatformApiMgr";

    class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f3263i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3264j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ JSONObject f3265k;

        a(String str, String str2, JSONObject jSONObject) {
            this.f3263i = str;
            this.f3264j = str2;
            this.f3265k = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d("RummySlots", this.f3263i + "   " + this.f3264j + "   " + this.f3265k.toString());
            Cocos2dxJavascriptJavaBridge.evalString(this.f3264j + "." + this.f3263i + "(" + this.f3265k.toString() + ")");
        }
    }

    public static void callJsFunc(String str, String str2, JSONObject jSONObject) {
        context.runOnGLThread(new a(str, str2, jSONObject));
    }

    public static void sendToPlatformApiCbFunc(String str, JSONObject jSONObject) {
        try {
            jSONObject.put("cbName", str);
            callJsFunc(fName, objPath, jSONObject);
        } catch (JSONException unused) {
        }
    }
}
