package org.cocos2dx.lib;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class Cocos2dxWebViewHelper {
    private static final String TAG = "Cocos2dxWebViewHelper";
    private static Cocos2dxActivity sCocos2dxActivity;
    private static Handler sHandler;
    private static FrameLayout sLayout;
    private static int viewTag;
    private static SparseArray<Cocos2dxWebView> webViews;

    class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3440i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3441j;

        a(int i2, String str) {
            this.f3440i = i2;
            this.f3441j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3440i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadUrl(this.f3441j);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3442i;

        b(int i2) {
            this.f3442i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3442i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.stopLoading();
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3443i;

        c(int i2) {
            this.f3443i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3443i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.reload();
            }
        }
    }

    class d implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3444a;

        d(int i2) {
            this.f3444a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3444a);
            return Boolean.valueOf(cocos2dxWebView != null && cocos2dxWebView.canGoBack());
        }
    }

    class e implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3445a;

        e(int i2) {
            this.f3445a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3445a);
            return Boolean.valueOf(cocos2dxWebView != null && cocos2dxWebView.canGoForward());
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3446i;

        f(int i2) {
            this.f3446i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3446i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.goBack();
            }
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3447i;

        g(int i2) {
            this.f3447i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3447i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.goForward();
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3448i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3449j;

        h(int i2, String str) {
            this.f3448i = i2;
            this.f3449j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3448i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadUrl("javascript:" + this.f3449j);
            }
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3450i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f3451j;

        i(int i2, boolean z2) {
            this.f3450i = i2;
            this.f3451j = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3450i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setScalesPageToFit(this.f3451j);
            }
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3452i;

        j(int i2) {
            this.f3452i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = new Cocos2dxWebView(Cocos2dxWebViewHelper.sCocos2dxActivity, this.f3452i);
            Cocos2dxWebViewHelper.sLayout.addView(cocos2dxWebView, new FrameLayout.LayoutParams(-2, -2));
            Cocos2dxWebViewHelper.webViews.put(this.f3452i, cocos2dxWebView);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3453i;

        k(int i2) {
            this.f3453i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3453i);
            if (cocos2dxWebView != null) {
                Cocos2dxWebViewHelper.webViews.remove(this.f3453i);
                Cocos2dxWebViewHelper.sLayout.removeView(cocos2dxWebView);
                cocos2dxWebView.destroy();
            }
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3454i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f3455j;

        l(int i2, boolean z2) {
            this.f3454i = i2;
            this.f3455j = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3454i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setVisibility(this.f3455j ? 0 : 8);
            }
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3456i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f3457j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f3458k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f3459l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f3460m;

        m(int i2, int i3, int i4, int i5, int i6) {
            this.f3456i = i2;
            this.f3457j = i3;
            this.f3458k = i4;
            this.f3459l = i5;
            this.f3460m = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3456i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setWebViewRect(this.f3457j, this.f3458k, this.f3459l, this.f3460m);
            }
        }
    }

    class n implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3461i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f3462j;

        n(int i2, boolean z2) {
            this.f3461i = i2;
            this.f3462j = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3461i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setBackgroundColor(this.f3462j ? 0 : -1);
                cocos2dxWebView.setLayerType(1, null);
            }
        }
    }

    class o implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3463i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3464j;

        o(int i2, String str) {
            this.f3463i = i2;
            this.f3464j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3463i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setJavascriptInterfaceScheme(this.f3464j);
            }
        }
    }

    class p implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3465i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3466j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f3467k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f3468l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f3469m;

        p(int i2, String str, String str2, String str3, String str4) {
            this.f3465i = i2;
            this.f3466j = str;
            this.f3467k = str2;
            this.f3468l = str3;
            this.f3469m = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3465i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadDataWithBaseURL(this.f3466j, this.f3467k, this.f3468l, this.f3469m, null);
            }
        }
    }

    class q implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3470i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3471j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f3472k;

        q(int i2, String str, String str2) {
            this.f3470i = i2;
            this.f3471j = str;
            this.f3472k = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3470i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadDataWithBaseURL(this.f3471j, this.f3472k, null, null, null);
            }
        }
    }

    class r implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3473i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3474j;

        r(int i2, String str) {
            this.f3473i = i2;
            this.f3474j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3473i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadUrl(this.f3474j);
            }
        }
    }

    public Cocos2dxWebViewHelper(FrameLayout frameLayout) {
        sLayout = frameLayout;
        sHandler = new Handler(Looper.myLooper());
        sCocos2dxActivity = (Cocos2dxActivity) Cocos2dxActivity.getContext();
        webViews = new SparseArray<>();
    }

    public static void _didFailLoading(int i2, String str) {
        didFailLoading(i2, str);
    }

    public static void _didFinishLoading(int i2, String str) {
        didFinishLoading(i2, str);
    }

    public static void _onJsCallback(int i2, String str) {
        onJsCallback(i2, str);
    }

    public static boolean _shouldStartLoading(int i2, String str) {
        return !shouldStartLoading(i2, str);
    }

    public static <T> T callInMainThread(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        sHandler.post(futureTask);
        return (T) futureTask.get();
    }

    public static boolean canGoBack(int i2) {
        try {
            return ((Boolean) callInMainThread(new d(i2))).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public static boolean canGoForward(int i2) {
        try {
            return ((Boolean) callInMainThread(new e(i2))).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public static int createWebView() {
        sCocos2dxActivity.runOnUiThread(new j(viewTag));
        int i2 = viewTag;
        viewTag = i2 + 1;
        return i2;
    }

    private static native void didFailLoading(int i2, String str);

    private static native void didFinishLoading(int i2, String str);

    public static void evaluateJS(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new h(i2, str));
    }

    public static void goBack(int i2) {
        sCocos2dxActivity.runOnUiThread(new f(i2));
    }

    public static void goForward(int i2) {
        sCocos2dxActivity.runOnUiThread(new g(i2));
    }

    public static void loadData(int i2, String str, String str2, String str3, String str4) {
        sCocos2dxActivity.runOnUiThread(new p(i2, str4, str, str2, str3));
    }

    public static void loadFile(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new a(i2, str));
    }

    public static void loadHTMLString(int i2, String str, String str2) {
        sCocos2dxActivity.runOnUiThread(new q(i2, str2, str));
    }

    public static void loadUrl(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new r(i2, str));
    }

    private static native void onJsCallback(int i2, String str);

    public static void reload(int i2) {
        sCocos2dxActivity.runOnUiThread(new c(i2));
    }

    public static void removeWebView(int i2) {
        sCocos2dxActivity.runOnUiThread(new k(i2));
    }

    public static void setBackgroundTransparent(int i2, boolean z2) {
        sCocos2dxActivity.runOnUiThread(new n(i2, z2));
    }

    public static void setJavascriptInterfaceScheme(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new o(i2, str));
    }

    public static void setScalesPageToFit(int i2, boolean z2) {
        sCocos2dxActivity.runOnUiThread(new i(i2, z2));
    }

    public static void setVisible(int i2, boolean z2) {
        sCocos2dxActivity.runOnUiThread(new l(i2, z2));
    }

    public static void setWebViewRect(int i2, int i3, int i4, int i5, int i6) {
        sCocos2dxActivity.runOnUiThread(new m(i2, i3, i4, i5, i6));
    }

    private static native boolean shouldStartLoading(int i2, String str);

    public static void stopLoading(int i2) {
        sCocos2dxActivity.runOnUiThread(new b(i2));
    }
}
