package org.cocos2dx.javascript;

import C.AbstractC0045i;
import C.C0046j;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.widget.ImageView;
import org.cocos2dx.lib.Cocos2dxActivity;
import org.cocos2dx.lib.Cocos2dxGLSurfaceView;
import org.json.JSONException;
import org.json.JSONObject;
import w0.g;

/* JADX INFO: loaded from: classes.dex */
public class AppActivity extends Cocos2dxActivity {
    private static final int REQUEST_NOTIFY_CODE = 1;
    private static Cocos2dxActivity sCocos2dxActivity;
    private static ImageView sSplashBgImageView;
    Handler handler = new Handler();
    Runnable runnable = new a();
    private Uri selectedUri;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.exit(0);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AppActivity.sSplashBgImageView != null) {
                AppActivity.sSplashBgImageView.setVisibility(8);
            }
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            String string = getString(x0.c.f4108b);
            String string2 = getString(x0.c.f4107a);
            c.a();
            NotificationChannel notificationChannelA = AbstractC0045i.a(getString(x0.c.f4109c), string, 3);
            notificationChannelA.setDescription(string2);
            ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannelA);
        }
    }

    public static void hideSplash() {
        sCocos2dxActivity.runOnUiThread(new b());
    }

    private boolean onCheckGooglePlayService() {
        int iG = C0046j.n().g(this);
        if (iG == 0) {
            return true;
        }
        C0046j.n().o(this);
        if (C0046j.n().j(iG)) {
            Dialog dialogK = C0046j.n().k(this, iG, 200);
            dialogK.setCancelable(false);
            dialogK.setCanceledOnTouchOutside(false);
            dialogK.show();
        }
        this.handler.postDelayed(this.runnable, 6000L);
        return false;
    }

    private void onOpenAppByUrl(Intent intent) {
        Uri data;
        String query;
        if (intent == null || (data = intent.getData()) == null || (query = data.getQuery()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : query.split("[&]")) {
                String[] strArrSplit = str.split("[=]");
                if (strArrSplit.length > 1) {
                    jSONObject.put(strArrSplit[0], strArrSplit[1]);
                } else {
                    String str2 = strArrSplit[0];
                    if (str2 != "") {
                        jSONObject.put(str2, "");
                    }
                }
            }
            PlatformAndroidApi.openAppUrlDataString = jSONObject.toString();
            JsTool.sendToPlatformApiCbFunc("OpenAppUrlLink", jSONObject);
        } catch (JSONException unused) {
        }
    }

    private void processImgURI(Uri uri) {
        String strUriToBase64 = ImageUtils.uriToBase64(this, uri);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", 1);
            if (!strUriToBase64.isEmpty()) {
                jSONObject.put("data", strUriToBase64);
            }
        } catch (JSONException unused) {
        }
        ProjUtil.callJS("TakePhotoCallback", jSONObject);
    }

    private void showActivity(String str) {
        startActivity(getPackageManager().getLaunchIntentForPackage(str));
    }

    private static void showSplash() {
        ImageView imageView = new ImageView(sCocos2dxActivity);
        sSplashBgImageView = imageView;
        imageView.setBackgroundColor(sCocos2dxActivity.getResources().getColor(x0.a.f4105a));
        sSplashBgImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        sCocos2dxActivity.addContentView(sSplashBgImageView, new WindowManager.LayoutParams(-1, -1));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // org.cocos2dx.lib.Cocos2dxActivity, android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        Bundle extras;
        int i4;
        int i5;
        int i6;
        super.onActivityResult(i2, i3, intent);
        SDKWrapper.getInstance().onActivityResult(i2, i3, intent);
        if (i2 != 100 || i3 != -1) {
            if (i2 == 101) {
                if (i3 != -1) {
                    processImgURI(this.selectedUri);
                    return;
                }
                if (intent == null || (extras = intent.getExtras()) == null) {
                    return;
                }
                String strBitmapToBase64 = ProjUtil.bitmapToBase64((Bitmap) extras.getParcelable("data"), Bitmap.CompressFormat.JPEG, 80);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("result", 1);
                    if (!strBitmapToBase64.isEmpty()) {
                        jSONObject.put("data", strBitmapToBase64);
                    }
                } catch (JSONException unused) {
                }
                ProjUtil.callJS("TakePhotoCallback", jSONObject);
                return;
            }
            return;
        }
        if (intent == null || intent.getData() == null) {
            return;
        }
        this.selectedUri = intent.getData();
        int i7 = 0;
        if (PlatformAndroidApi.takephotoparam.has("crop")) {
            try {
                i4 = Integer.parseInt(PlatformAndroidApi.takephotoparam.getString("crop"));
                try {
                    i5 = Integer.parseInt(PlatformAndroidApi.takephotoparam.getString("height"));
                    try {
                        i7 = i4;
                        i6 = Integer.parseInt(PlatformAndroidApi.takephotoparam.getString("width"));
                    } catch (JSONException e2) {
                        e = e2;
                        e.printStackTrace();
                        i7 = i4;
                        i6 = 0;
                    }
                } catch (JSONException e3) {
                    e = e3;
                    i5 = 0;
                    e.printStackTrace();
                    i7 = i4;
                    i6 = 0;
                    if (i7 == 1) {
                        processImgURI(this.selectedUri);
                        return;
                    }
                    try {
                        Intent intent2 = new Intent("com.android.camera.action.CROP");
                        intent2.setDataAndType(this.selectedUri, "image/*");
                        intent2.putExtra("crop", "true");
                        intent2.putExtra("aspectX", 1);
                        intent2.putExtra("aspectY", 1);
                        intent2.putExtra("outputX", i6);
                        intent2.putExtra("outputY", i5);
                        intent2.putExtra("return-data", true);
                        intent2.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
                        startActivityForResult(intent2, 101);
                    } catch (Exception unused2) {
                        processImgURI(this.selectedUri);
                        return;
                    }
                }
            } catch (JSONException e4) {
                e = e4;
                i4 = 0;
            }
        } else {
            i6 = 0;
            i5 = 0;
        }
        if (i7 == 1) {
            processImgURI(this.selectedUri);
            return;
        }
        Intent intent3 = new Intent("com.android.camera.action.CROP");
        intent3.setDataAndType(this.selectedUri, "image/*");
        intent3.putExtra("crop", "true");
        intent3.putExtra("aspectX", 1);
        intent3.putExtra("aspectY", 1);
        intent3.putExtra("outputX", i6);
        intent3.putExtra("outputY", i5);
        intent3.putExtra("return-data", true);
        intent3.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        startActivityForResult(intent3, 101);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        SDKWrapper.getInstance().onBackPressed();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", "Back");
            JsTool.sendToPlatformApiCbFunc("BackPressedCallback", jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SDKWrapper.getInstance().onConfigurationChanged(configuration);
        super.onConfigurationChanged(configuration);
    }

    @Override // org.cocos2dx.lib.Cocos2dxActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isTaskRoot()) {
            sCocos2dxActivity = this;
            getWindow().addFlags(128);
            showSplash();
            SDKWrapper.getInstance().init(this);
            w0.b bVarB = g.b(Cocos2dxActivity.getContext());
            if (bVarB != null) {
                PlatformAndroidApi.channelstr = bVarB.a();
                try {
                    PlatformAndroidApi.channelex = ProjUtil.map2json(bVarB.b()).toString();
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            onOpenAppByUrl(getIntent());
            PlatformAndroidApi.googleService = onCheckGooglePlayService();
            createNotificationChannel();
            PlatformAndroidApi.reGetFMCToken();
        }
    }

    @Override // org.cocos2dx.lib.Cocos2dxActivity
    public Cocos2dxGLSurfaceView onCreateView() {
        Cocos2dxGLSurfaceView cocos2dxGLSurfaceView = new Cocos2dxGLSurfaceView(this);
        cocos2dxGLSurfaceView.setEGLConfigChooser(5, 6, 5, 0, 16, 8);
        SDKWrapper.getInstance().setGLSurfaceView(cocos2dxGLSurfaceView, this);
        return cocos2dxGLSurfaceView;
    }

    @Override // org.cocos2dx.lib.Cocos2dxActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isTaskRoot()) {
            SDKWrapper.getInstance().onDestroy();
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        SDKWrapper.getInstance().onNewIntent(intent);
        onOpenAppByUrl(intent);
    }

    @Override // org.cocos2dx.lib.Cocos2dxActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        SDKWrapper.getInstance().onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        SDKWrapper.getInstance().onRestart();
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        SDKWrapper.getInstance().onRestoreInstanceState(bundle);
        super.onRestoreInstanceState(bundle);
    }

    @Override // org.cocos2dx.lib.Cocos2dxActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        SDKWrapper.getInstance().onResume();
        PlatformAndroidApi.googleService = onCheckGooglePlayService();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        SDKWrapper.getInstance().onSaveInstanceState(bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        SDKWrapper.getInstance().onStart();
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        SDKWrapper.getInstance().onStop();
    }

    private void showActivity(String str, String str2) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, str2));
        intent.addFlags(268435456);
        startActivity(intent);
    }
}
