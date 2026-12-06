package org.cocos2dx.lib;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.Iterator;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public abstract class Cocos2dxActivity extends Activity implements Cocos2dxHelper.Cocos2dxHelperListener {
    private static final String TAG = "Cocos2dxActivity";
    private static Cocos2dxActivity sContext;
    private TextView mFPSTextView;
    private TextView mGLOptModeTextView;
    private TextView mGameInfoTextView_0;
    private TextView mGameInfoTextView_1;
    private TextView mGameInfoTextView_2;
    private TextView mJSBInvocationTextView;
    private LinearLayout mLinearLayoutForDebugView;
    protected FrameLayout mFrameLayout = null;
    private Cocos2dxGLSurfaceView mGLSurfaceView = null;
    private int[] mGLContextAttrs = null;
    private Cocos2dxHandler mHandler = null;
    private Cocos2dxVideoHelper mVideoHelper = null;
    private Cocos2dxWebViewHelper mWebViewHelper = null;
    private boolean hasFocus = false;
    private Cocos2dxEditBox mEditBox = null;
    private boolean gainAudioFocus = false;
    private boolean paused = true;

    class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f3297i;

        a(boolean z2) {
            this.f3297i = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxActivity.this.mGLSurfaceView.setKeepScreenOn(this.f3297i);
        }
    }

    class b implements Cocos2dxHelper.OnGameInfoUpdatedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LinearLayout.LayoutParams f3299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Cocos2dxRenderer f3300b;

        class a implements Runnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ float f3302i;

            a(float f2) {
                this.f3302i = f2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Cocos2dxActivity.this.mFPSTextView != null) {
                    Cocos2dxActivity.this.mFPSTextView.setText("FPS: " + ((int) Math.ceil(this.f3302i)));
                }
            }
        }

        /* JADX INFO: renamed from: org.cocos2dx.lib.Cocos2dxActivity$b$b, reason: collision with other inner class name */
        class RunnableC0018b implements Runnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f3304i;

            RunnableC0018b(int i2) {
                this.f3304i = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Cocos2dxActivity.this.mJSBInvocationTextView != null) {
                    Cocos2dxActivity.this.mJSBInvocationTextView.setText("JSB: " + this.f3304i);
                }
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Cocos2dxActivity.this.mLinearLayoutForDebugView == null) {
                    Cocos2dxActivity cocos2dxActivity = Cocos2dxActivity.this;
                    if (cocos2dxActivity.mFrameLayout != null) {
                        cocos2dxActivity.mLinearLayoutForDebugView = new LinearLayout(Cocos2dxActivity.this);
                        Cocos2dxActivity.this.mLinearLayoutForDebugView.setOrientation(1);
                        Cocos2dxActivity cocos2dxActivity2 = Cocos2dxActivity.this;
                        cocos2dxActivity2.mFrameLayout.addView(cocos2dxActivity2.mLinearLayoutForDebugView);
                        Cocos2dxActivity.this.mFPSTextView = new TextView(Cocos2dxActivity.this);
                        Cocos2dxActivity.this.mFPSTextView.setBackgroundColor(-65536);
                        Cocos2dxActivity.this.mFPSTextView.setTextColor(-1);
                        Cocos2dxActivity.this.mLinearLayoutForDebugView.addView(Cocos2dxActivity.this.mFPSTextView, b.this.f3299a);
                        Cocos2dxActivity.this.mJSBInvocationTextView = new TextView(Cocos2dxActivity.this);
                        Cocos2dxActivity.this.mJSBInvocationTextView.setBackgroundColor(-16711936);
                        Cocos2dxActivity.this.mJSBInvocationTextView.setTextColor(-1);
                        Cocos2dxActivity.this.mLinearLayoutForDebugView.addView(Cocos2dxActivity.this.mJSBInvocationTextView, b.this.f3299a);
                        Cocos2dxActivity.this.mGLOptModeTextView = new TextView(Cocos2dxActivity.this);
                        Cocos2dxActivity.this.mGLOptModeTextView.setBackgroundColor(-16776961);
                        Cocos2dxActivity.this.mGLOptModeTextView.setTextColor(-1);
                        Cocos2dxActivity.this.mGLOptModeTextView.setText("GL Opt: Enabled");
                        Cocos2dxActivity.this.mLinearLayoutForDebugView.addView(Cocos2dxActivity.this.mGLOptModeTextView, b.this.f3299a);
                        Cocos2dxActivity.this.mGameInfoTextView_0 = new TextView(Cocos2dxActivity.this);
                        Cocos2dxActivity.this.mGameInfoTextView_0.setBackgroundColor(-65536);
                        Cocos2dxActivity.this.mGameInfoTextView_0.setTextColor(-1);
                        Cocos2dxActivity.this.mLinearLayoutForDebugView.addView(Cocos2dxActivity.this.mGameInfoTextView_0, b.this.f3299a);
                        Cocos2dxActivity.this.mGameInfoTextView_1 = new TextView(Cocos2dxActivity.this);
                        Cocos2dxActivity.this.mGameInfoTextView_1.setBackgroundColor(-16711936);
                        Cocos2dxActivity.this.mGameInfoTextView_1.setTextColor(-1);
                        Cocos2dxActivity.this.mLinearLayoutForDebugView.addView(Cocos2dxActivity.this.mGameInfoTextView_1, b.this.f3299a);
                        Cocos2dxActivity.this.mGameInfoTextView_2 = new TextView(Cocos2dxActivity.this);
                        Cocos2dxActivity.this.mGameInfoTextView_2.setBackgroundColor(-16776961);
                        Cocos2dxActivity.this.mGameInfoTextView_2.setTextColor(-1);
                        Cocos2dxActivity.this.mLinearLayoutForDebugView.addView(Cocos2dxActivity.this.mGameInfoTextView_2, b.this.f3299a);
                        return;
                    }
                }
                Log.e(Cocos2dxActivity.TAG, "onOpenDebugView: failed!");
            }
        }

        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Cocos2dxActivity.this.mGLOptModeTextView != null) {
                    Cocos2dxActivity.this.mGLOptModeTextView.setText("GL Opt: Disabled");
                }
            }
        }

        class e implements Runnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ String f3308i;

            e(String str) {
                this.f3308i = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Cocos2dxActivity.this.mGameInfoTextView_0 != null) {
                    Cocos2dxActivity.this.mGameInfoTextView_0.setText(this.f3308i);
                }
            }
        }

        class f implements Runnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ String f3310i;

            f(String str) {
                this.f3310i = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Cocos2dxActivity.this.mGameInfoTextView_1 != null) {
                    Cocos2dxActivity.this.mGameInfoTextView_1.setText(this.f3310i);
                }
            }
        }

        class g implements Runnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ String f3312i;

            g(String str) {
                this.f3312i = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Cocos2dxActivity.this.mGameInfoTextView_2 != null) {
                    Cocos2dxActivity.this.mGameInfoTextView_2.setText(this.f3312i);
                }
            }
        }

        b(LinearLayout.LayoutParams layoutParams, Cocos2dxRenderer cocos2dxRenderer) {
            this.f3299a = layoutParams;
            this.f3300b = cocos2dxRenderer;
        }

        @Override // org.cocos2dx.lib.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onDisableBatchGLCommandsToNative() {
            Cocos2dxActivity.this.runOnUiThread(new d());
        }

        @Override // org.cocos2dx.lib.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onFPSUpdated(float f2) {
            Cocos2dxActivity.this.runOnUiThread(new a(f2));
        }

        @Override // org.cocos2dx.lib.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onGameInfoUpdated_0(String str) {
            Cocos2dxActivity.this.runOnUiThread(new e(str));
        }

        @Override // org.cocos2dx.lib.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onGameInfoUpdated_1(String str) {
            Cocos2dxActivity.this.runOnUiThread(new f(str));
        }

        @Override // org.cocos2dx.lib.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onGameInfoUpdated_2(String str) {
            Cocos2dxActivity.this.runOnUiThread(new g(str));
        }

        @Override // org.cocos2dx.lib.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onJSBInvocationCountUpdated(int i2) {
            Cocos2dxActivity.this.runOnUiThread(new RunnableC0018b(i2));
        }

        @Override // org.cocos2dx.lib.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onOpenDebugView() {
            Cocos2dxActivity.this.runOnUiThread(new c());
            this.f3300b.showFPS();
        }
    }

    private void addDebugInfo(Cocos2dxRenderer cocos2dxRenderer) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(30, 0, 0, 0);
        Cocos2dxHelper.setOnGameInfoUpdatedListener(new b(layoutParams, cocos2dxRenderer));
    }

    private Cocos2dxRenderer addSurfaceView() {
        Cocos2dxGLSurfaceView cocos2dxGLSurfaceViewOnCreateView = onCreateView();
        this.mGLSurfaceView = cocos2dxGLSurfaceViewOnCreateView;
        cocos2dxGLSurfaceViewOnCreateView.setPreserveEGLContextOnPause(true);
        this.mGLSurfaceView.setBackgroundColor(0);
        if (isAndroidEmulator()) {
            this.mGLSurfaceView.setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        }
        Cocos2dxRenderer cocos2dxRenderer = new Cocos2dxRenderer();
        this.mGLSurfaceView.setCocos2dxRenderer(cocos2dxRenderer);
        this.mFrameLayout.addView(this.mGLSurfaceView);
        return cocos2dxRenderer;
    }

    public static Context getContext() {
        return sContext;
    }

    private static native int[] getGLContextAttrs();

    private static final boolean isAndroidEmulator() {
        String str = Build.MODEL;
        String str2 = TAG;
        Log.d(str2, "model=" + str);
        String str3 = Build.PRODUCT;
        Log.d(str2, "product=" + str3);
        boolean z2 = false;
        if (str3 != null && (str3.equals("sdk") || str3.contains("_sdk") || str3.contains("sdk_"))) {
            z2 = true;
        }
        Log.d(str2, "isEmulator=" + z2);
        return z2;
    }

    private void resumeIfHasFocus() {
        if (!this.hasFocus || this.paused) {
            return;
        }
        Utils.hideVirtualButton();
        Cocos2dxHelper.onResume();
        this.mGLSurfaceView.onResume();
    }

    public Cocos2dxGLSurfaceView getGLSurfaceView() {
        return this.mGLSurfaceView;
    }

    public void init() {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this);
        this.mFrameLayout = frameLayout;
        frameLayout.setLayoutParams(layoutParams);
        addDebugInfo(addSurfaceView());
        this.mEditBox = new Cocos2dxEditBox(this, this.mFrameLayout);
        setContentView(this.mFrameLayout);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        try {
            Field field = attributes.getClass().getField("layoutInDisplayCutoutMode");
            if (field != null) {
                field.setInt(attributes, attributes.getClass().getDeclaredField("LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES").getInt(null));
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        Iterator<PreferenceManager.OnActivityResultListener> it = Cocos2dxHelper.getOnActivityResultListeners().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i2, i3, intent);
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str = TAG;
        Log.d(str, "Cocos2dxActivity onCreate: " + this + ", savedInstanceState: " + bundle);
        super.onCreate(bundle);
        if (!isTaskRoot()) {
            finish();
            Log.w(str, "[Workaround] Ignore the activity started from icon!");
            return;
        }
        Utils.setActivity(this);
        Utils.hideVirtualButton();
        Cocos2dxHelper.registerBatteryLevelReceiver(this);
        onLoadNativeLibraries();
        sContext = this;
        this.mHandler = new Cocos2dxHandler(this);
        Cocos2dxHelper.init(this);
        CanvasRenderingContext2DImpl.init(this);
        this.mGLContextAttrs = getGLContextAttrs();
        init();
        if (this.mVideoHelper == null) {
            this.mVideoHelper = new Cocos2dxVideoHelper(this, this.mFrameLayout);
        }
        if (this.mWebViewHelper == null) {
            this.mWebViewHelper = new Cocos2dxWebViewHelper(this.mFrameLayout);
        }
        getWindow().setSoftInputMode(16);
        setVolumeControlStream(3);
    }

    public Cocos2dxGLSurfaceView onCreateView() {
        Cocos2dxGLSurfaceView cocos2dxGLSurfaceView = new Cocos2dxGLSurfaceView(this);
        if (this.mGLContextAttrs[3] > 0) {
            cocos2dxGLSurfaceView.getHolder().setFormat(-3);
        }
        cocos2dxGLSurfaceView.setEGLConfigChooser(new Cocos2dxEGLConfigChooser(this.mGLContextAttrs));
        return cocos2dxGLSurfaceView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isTaskRoot()) {
            if (this.gainAudioFocus) {
                Cocos2dxAudioFocusManager.c(this);
            }
            Cocos2dxHelper.unregisterBatteryLevelReceiver(this);
            CanvasRenderingContext2DImpl.destroy();
            Log.d(TAG, "Cocos2dxActivity onDestroy: " + this + ", mGLSurfaceView" + this.mGLSurfaceView);
            if (this.mGLSurfaceView != null) {
                Cocos2dxHelper.terminateProcess();
            }
        }
    }

    protected void onLoadNativeLibraries() {
        try {
            System.loadLibrary(getPackageManager().getApplicationInfo(getPackageName(), 128).metaData.getString("android.app.lib_name"));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        Log.d(TAG, "onPause()");
        this.paused = true;
        super.onPause();
        if (this.gainAudioFocus) {
            Cocos2dxAudioFocusManager.c(this);
        }
        Cocos2dxHelper.onPause();
        this.mGLSurfaceView.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        Log.d(TAG, "onResume()");
        this.paused = false;
        super.onResume();
        if (this.gainAudioFocus) {
            Cocos2dxAudioFocusManager.b(this);
        }
        Utils.hideVirtualButton();
        resumeIfHasFocus();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        Log.d(TAG, "onWindowFocusChanged() hasFocus=" + z2);
        super.onWindowFocusChanged(z2);
        this.hasFocus = z2;
        resumeIfHasFocus();
    }

    @Override // org.cocos2dx.lib.Cocos2dxHelper.Cocos2dxHelperListener
    public void runOnGLThread(Runnable runnable) {
        this.mGLSurfaceView.queueEvent(runnable);
    }

    public void setEnableAudioFocusGain(boolean z2) {
        if (this.gainAudioFocus != z2) {
            if (!this.paused) {
                if (z2) {
                    Cocos2dxAudioFocusManager.b(this);
                } else {
                    Cocos2dxAudioFocusManager.c(this);
                }
            }
            this.gainAudioFocus = z2;
        }
    }

    public void setKeepScreenOn(boolean z2) {
        runOnUiThread(new a(z2));
    }

    @Override // org.cocos2dx.lib.Cocos2dxHelper.Cocos2dxHelperListener
    public void showDialog(String str, String str2) {
        Message message = new Message();
        message.what = 1;
        message.obj = new Cocos2dxHandler.DialogMessage(str, str2);
        this.mHandler.sendMessage(message);
    }

    public class Cocos2dxEGLConfigChooser implements GLSurfaceView.EGLConfigChooser {
        protected int[] configAttribs;

        public Cocos2dxEGLConfigChooser(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.configAttribs = new int[]{i2, i3, i4, i5, i6, i7};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int findConfigAttrib(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i2, int i3) {
            int[] iArr = new int[1];
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i2, iArr) ? iArr[0] : i3;
        }

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int i2;
            int[] iArr = this.configAttribs;
            int i3 = 0;
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            if (egl10.eglChooseConfig(eGLDisplay, new int[]{12324, iArr[0], 12323, iArr[1], 12322, iArr[2], 12321, iArr[3], 12325, iArr[4], 12326, iArr[5], 12352, 4, 12344}, eGLConfigArr, 1, iArr2) && iArr2[0] > 0) {
                return eGLConfigArr[0];
            }
            int[] iArr3 = {12352, 4, 12344};
            if (!egl10.eglChooseConfig(eGLDisplay, iArr3, null, 0, iArr2) || (i2 = iArr2[0]) <= 0) {
                Log.e("device_policy", "Can not select an EGLConfig for rendering.");
                return null;
            }
            a[] aVarArr = new a[i2];
            EGLConfig[] eGLConfigArr2 = new EGLConfig[i2];
            egl10.eglChooseConfig(eGLDisplay, iArr3, eGLConfigArr2, i2, iArr2);
            for (int i4 = 0; i4 < i2; i4++) {
                aVarArr[i4] = new a(egl10, eGLDisplay, eGLConfigArr2[i4]);
            }
            a aVar = new a(this.configAttribs);
            int i5 = i2;
            while (i3 < i5 - 1) {
                int i6 = (i3 + i5) / 2;
                if (aVar.compareTo(aVarArr[i6]) < 0) {
                    i5 = i6;
                } else {
                    i3 = i6;
                }
            }
            if (i3 != i2 - 1) {
                i3++;
            }
            Log.w("cocos2d", "Can't find EGLConfig match: " + aVar + ", instead of closest one:" + aVarArr[i3]);
            return aVarArr[i3].f3293i;
        }

        public Cocos2dxEGLConfigChooser(int[] iArr) {
            this.configAttribs = iArr;
        }

        class a implements Comparable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public EGLConfig f3293i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int[] f3294j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public int f3295k;

            public a(int[] iArr) {
                this.f3293i = null;
                this.f3295k = 0;
                this.f3294j = iArr;
                a();
            }

            private void a() {
                int[] iArr = this.f3294j;
                int i2 = iArr[4];
                if (i2 > 0) {
                    this.f3295k = this.f3295k + 536870912 + ((i2 % 64) << 6);
                }
                int i3 = iArr[5];
                if (i3 > 0) {
                    this.f3295k = this.f3295k + 268435456 + (i3 % 64);
                }
                int i4 = iArr[3];
                if (i4 > 0) {
                    this.f3295k = this.f3295k + 1073741824 + ((i4 % 16) << 24);
                }
                int i5 = iArr[1];
                if (i5 > 0) {
                    this.f3295k += (i5 % 16) << 20;
                }
                int i6 = iArr[2];
                if (i6 > 0) {
                    this.f3295k += (i6 % 16) << 16;
                }
                int i7 = iArr[0];
                if (i7 > 0) {
                    this.f3295k += (i7 % 16) << 12;
                }
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public int compareTo(a aVar) {
                int i2 = this.f3295k;
                int i3 = aVar.f3295k;
                if (i2 < i3) {
                    return -1;
                }
                return i2 > i3 ? 1 : 0;
            }

            public String toString() {
                return "{ color: " + this.f3294j[3] + this.f3294j[2] + this.f3294j[1] + this.f3294j[0] + "; depth: " + this.f3294j[4] + "; stencil: " + this.f3294j[5] + ";}";
            }

            public a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
                this.f3295k = 0;
                this.f3293i = eGLConfig;
                int[] iArr = new int[6];
                this.f3294j = iArr;
                iArr[0] = Cocos2dxEGLConfigChooser.this.findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12324, 0);
                this.f3294j[1] = Cocos2dxEGLConfigChooser.this.findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12323, 0);
                this.f3294j[2] = Cocos2dxEGLConfigChooser.this.findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12322, 0);
                this.f3294j[3] = Cocos2dxEGLConfigChooser.this.findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12321, 0);
                this.f3294j[4] = Cocos2dxEGLConfigChooser.this.findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12325, 0);
                this.f3294j[5] = Cocos2dxEGLConfigChooser.this.findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12326, 0);
                a();
            }
        }
    }
}
