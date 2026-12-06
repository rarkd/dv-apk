package com.vuplex.webview;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebViewClient;
import android.webkit.WebViewDatabase;
import android.widget.FrameLayout;
import androidx.core.provider.FontsContractCompat;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.net.HttpHeaders;
import com.google.common.primitives.Ints;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.player.UnityPlayer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WebView implements DownloadListener, android.webkit.WebView.FindListener, com.vuplex.webview.g {
    private static boolean I = false;
    private static boolean J = false;
    private static boolean K = false;
    private static boolean L = false;
    private static boolean M = false;
    private static boolean N = false;
    private static String O = null;
    private static String P = null;
    private static boolean Q = false;
    private static boolean R = false;
    private static boolean S = false;
    private static ViewGroup T = null;
    public static final String TAG = "3D WebView";
    protected static j U;
    private static final HashMap<String, com.vuplex.webview.d> V;
    private static boolean W;
    private static ArrayList<WebView> X;
    private boolean A;
    private StringAndBooleanDelegateCallback B;
    private StringAndBooleanDelegateCallback C;
    private long D;
    private String E;
    protected android.webkit.WebView F;
    private com.vuplex.webview.f G;
    protected int H;
    private String a;
    private boolean d;
    protected boolean e;
    private com.vuplex.webview.b f;
    private BroadcastReceiver g;
    private FileSelectionCallback h;
    private String i;
    private boolean j;
    private String l;
    protected int m;
    private boolean n;
    private ValueCallback<Uri[]> o;
    private boolean s;
    private boolean t;
    private boolean u;
    private StringAndObjectCallback w;
    private Message y;
    private String b = "none";
    private int c = 1;
    private boolean k = true;
    private boolean p = true;
    private boolean q = true;
    private NumberFormat r = NumberFormat.getInstance(Locale.ROOT);
    private HashMap<String, JSONObject> v = new HashMap<>();
    private i x = i.LOAD_IN_ORIGINAL_WEBVIEW;
    private float z = 1.0f;

    private enum i {
        LOAD_IN_ORIGINAL_WEBVIEW,
        LOAD_IN_NEW_WEBVIEW,
        NOTIFY_WITHOUT_LOADING
    }

    protected enum j {
        UNSET,
        TRUE,
        FALSE
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i2) {
        switch (i2) {
            case -16:
                return "ERROR_UNSAFE_RESOURCE";
            case -15:
                return "ERROR_TOO_MANY_REQUESTS";
            case -14:
                return "ERROR_FILE_NOT_FOUND";
            case -13:
                return "ERROR_FILE";
            case -12:
                return "ERROR_BAD_URL";
            case -11:
                return "ERROR_FAILED_SSL_HANDSHAKE";
            case -10:
                return "ERROR_UNSUPPORTED_SCHEME";
            case -9:
                return "ERROR_REDIRECT_LOOP";
            case -8:
                return "ERROR_TIMEOUT";
            case -7:
                return "ERROR_IO";
            case -6:
                return "ERROR_CONNECT";
            case -5:
                return "ERROR_PROXY_AUTHENTICATION";
            case FontsContractCompat.FontRequestCallback.FAIL_REASON_SECURITY_VIOLATION /* -4 */:
                return "ERROR_AUTHENTICATION";
            case -3:
                return "ERROR_UNSUPPORTED_AUTH_SCHEME";
            case -2:
                return "ERROR_HOST_LOOKUP";
            case -1:
                return "ERROR_UNKNOWN";
            default:
                return "(unknown)";
        }
    }

    private static void r() {
    }

    protected boolean l() {
        return true;
    }

    protected boolean m() {
        return true;
    }

    protected boolean p() {
        return false;
    }

    public void setRenderingEnabled(boolean z) {
    }

    static {
        Log.i(TAG, String.format("Using Vuplex 3D WebView for Android %s", "v4.2"));
        System.loadLibrary("VuplexWebViewAndroid");
        j();
        U = j.UNSET;
        V = new c();
        W = true;
        X = new ArrayList<>();
    }

    public WebView(String str, int i2, int i3, int i4, int i5, StringAndObjectCallback stringAndObjectCallback, Message message) {
        r();
        this.l = str;
        this.H = i4;
        this.m = i5;
        this.w = stringAndObjectCallback;
        this.y = message;
        s();
        b(i2, i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        this.F.bringToFront();
    }

    public void bringToFront() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda45
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.z();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BooleanCallback booleanCallback) {
        booleanCallback.callback(this.F.canGoBack());
    }

    public void canGoBack(final BooleanCallback booleanCallback) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda50
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(booleanCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(BooleanCallback booleanCallback) {
        booleanCallback.callback(this.F.canGoForward());
    }

    public void canGoForward(final BooleanCallback booleanCallback) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(booleanCallback);
            }
        });
    }

    public void captureScreenshot(final ByteArrayCallback byteArrayCallback) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda42
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(byteArrayCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ByteArrayCallback byteArrayCallback) {
        Bitmap bitmapE = e();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapE.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byteArrayCallback.callback(new ByteArrayCallbackResult(byteArrayOutputStream.toByteArray()));
    }

    public static void clearAllData() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                WebView.A();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A() {
        Context contextF = f();
        WebViewDatabase.getInstance(contextF).clearFormData();
        WebStorage.getInstance().deleteAllData();
        if (Build.VERSION.SDK_INT >= 22) {
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().flush();
        } else {
            CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(contextF);
            cookieSyncManagerCreateInstance.startSync();
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.removeAllCookie();
            cookieManager.removeSessionCookie();
            cookieSyncManagerCreateInstance.stopSync();
            cookieSyncManagerCreateInstance.sync();
        }
        if (X.size() > 0) {
            X.get(0).getNativeWebView().clearCache(true);
        } else {
            M = true;
        }
    }

    public void clearFindMatches() {
        this.i = null;
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.B();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        this.F.clearMatches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        this.F.clearHistory();
    }

    public void clearHistory() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda41
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.C();
            }
        });
    }

    public void click(int i2, int i3, boolean z) {
        movePointer(i2, i3);
        pointerDown(i2, i3, 0, 1, z);
        pointerUp(i2, i3, 0, 1);
        movePointer(0, 0);
    }

    public static void deleteCookies(String str, String str2) {
        String str3;
        String[] strArrA = a(str, str2);
        Uri uri = Uri.parse(str);
        String[] strArrA2 = a(uri);
        HashMap map = new HashMap();
        for (String str4 : strArrA2) {
            map.put(str4, Arrays.asList(a(uri.getScheme() + "://" + str4, str2)));
        }
        for (String str5 : strArrA) {
            int length = strArrA2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    str3 = null;
                    break;
                }
                str3 = strArrA2[i2];
                if (((List) map.get(str3)).contains(str5)) {
                    break;
                } else {
                    i2++;
                }
            }
            String str6 = str5.split("=", 2)[0] + "=";
            if (str3 != null) {
                str6 = str6 + "; domain=" + str3;
            }
            CookieManager.getInstance().setCookie(str, str6);
        }
    }

    public void destroy() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda47
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.D();
            }
        });
        com.vuplex.webview.b bVar = this.f;
        if (bVar != null) {
            bVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        X.remove(this);
        i();
        this.F.destroy();
    }

    class a implements ValueCallback<String> {
        final /* synthetic */ StringCallback a;

        a(WebView webView, StringCallback stringCallback) {
            this.a = stringCallback;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            if (str.charAt(0) == '\"' && str.charAt(str.length() - 1) == '\"') {
                str = str.substring(1, str.length() - 1).replaceAll("\\\\\"", "\"");
            }
            this.a.callback(str);
        }
    }

    public void executeJavaScript(final String str, StringCallback stringCallback) {
        final a aVar = stringCallback == null ? null : new a(this, stringCallback);
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(str, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, ValueCallback valueCallback) {
        this.F.evaluateJavascript(str, valueCallback);
    }

    public void find(final String str, final boolean z) {
        String str2 = this.i;
        if (str2 != null && str2.equals(str)) {
            a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda19
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(z);
                }
            });
        } else {
            this.i = str;
            a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.g(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z) {
        this.F.findNext(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str) {
        this.F.findAllAsync(str);
    }

    public void flingScroll(final float f2, final float f3) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(f2, f3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f2, float f3) {
        this.F.flingScroll((int) (f2 * 30.0f), (int) (f3 * 30.0f));
    }

    public static String getCookies(String str, String str2) {
        JSONObject[] jSONObjectArr = (JSONObject[]) Arrays.stream(a(str, str2)).map(new Function() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda44
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return WebView.h((String) obj);
            }
        }).toArray(new IntFunction() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda48
            @Override // java.util.function.IntFunction
            public final Object apply(int i2) {
                return WebView.f(i2);
            }
        });
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Items", new JSONArray(jSONObjectArr));
        } catch (JSONException e2) {
            Log.e(TAG, "JSONException while creating the cookie response: " + e2);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject h(String str) {
        String[] strArrSplit = str.split("=", 2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Name", strArrSplit[0]);
            jSONObject.put("Value", strArrSplit[1]);
        } catch (JSONException e2) {
            Log.e(TAG, "JSONException while creating the cookie object: " + e2);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject[] f(int i2) {
        return new JSONObject[i2];
    }

    public android.webkit.WebView getNativeWebView() {
        return this.F;
    }

    public void getRawTextureData(final ByteArrayCallback byteArrayCallback) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda46
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(byteArrayCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ByteArrayCallback byteArrayCallback) {
        Bitmap bitmapE = e();
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f, -1.0f, bitmapE.getWidth() / 2, bitmapE.getHeight() / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapE, 0, 0, bitmapE.getWidth(), bitmapE.getHeight(), matrix, false);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCreateBitmap.getWidth() * bitmapCreateBitmap.getHeight() * 4);
        bitmapCreateBitmap.copyPixelsToBuffer(byteBufferAllocate);
        byteArrayCallback.callback(new ByteArrayCallbackResult(byteBufferAllocate.array()));
    }

    public static void globallySetUserAgent(boolean z) {
        final String str = z ? null : P;
        O = str;
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                WebView.i(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(String str) {
        Iterator<WebView> it = X.iterator();
        while (it.hasNext()) {
            it.next().F.getSettings().setUserAgentString(str);
        }
    }

    public static void globallySetUserAgent(final String str) {
        O = str;
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                WebView.j(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(String str) {
        Iterator<WebView> it = X.iterator();
        while (it.hasNext()) {
            it.next().F.getSettings().setUserAgentString(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        this.F.goBack();
    }

    public void goBack() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda40
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.E();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.F.goForward();
    }

    public void goForward() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.F();
            }
        });
    }

    @Override // com.vuplex.webview.g
    public void handleBridgeMessage(String str) {
        try {
            if (str.contains("vuplex.webview.pageTransparencyDetermined")) {
                b(new JSONObject(str).getBoolean("value"));
            } else {
                a(str);
            }
        } catch (Exception e2) {
            Log.e(TAG, "Exception occurred", e2);
        }
    }

    public static boolean isWebViewAvailable() {
        try {
            android.webkit.WebView.setWebContentsDebuggingEnabled(true);
            return true;
        } catch (Exception e2) {
            return !e2.getMessage().contains("MissingWebViewPackageException");
        }
    }

    public void loadHtml(String str) {
        loadHtml(str, null);
    }

    public void loadHtml(final String str, final String str2) {
        final String strReplace = str2 == null ? str.replace("#", "%23").replace("\n", "%0A") : str;
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(str2, strReplace, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, String str3) {
        if (str == null) {
            this.F.loadData(str2, "text/html; charset=utf-8", Constants.ENCODING);
        } else {
            this.F.loadDataWithBaseURL(str, str3, "text/html; charset=utf-8", Constants.ENCODING, str);
        }
    }

    public void loadUrl(String str) {
        loadUrl(str, null);
    }

    public void loadUrl(String str, final Map<String, String> map) {
        final String strF = f(str);
        if (strF.endsWith(".pdf")) {
            loadHtml(com.vuplex.webview.e.a(strF), strF);
        } else {
            a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda23
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(map, strF);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map, String str) {
        if (map == null) {
            this.F.loadUrl(str);
        } else {
            this.F.loadUrl(str, map);
        }
    }

    public void movePointer(int i2, int i3) {
        if (b() && !J) {
            this.f.a(d(i2), d(i3), "mouseMoved", this.b, 0);
            return;
        }
        a(7, i2, i3, this.c);
    }

    @Override // android.webkit.WebView.FindListener
    public void onFindResultReceived(int i2, int i3, boolean z) {
        if (z) {
            b("HandleFindResult", String.format("%d,%d", Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setMimeType(str4);
        request.addRequestHeader(HttpHeaders.COOKIE, CookieManager.getInstance().getCookie(str));
        request.addRequestHeader(HttpHeaders.USER_AGENT, str2);
        request.setDescription("Downloading file...");
        String strGuessFileName = URLUtil.guessFileName(str, str3, str4);
        request.setTitle(strGuessFileName);
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(0);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strGuessFileName);
        String strValueOf = String.valueOf(((DownloadManager) f().getSystemService("download")).enqueue(request));
        String str5 = f().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) + "/" + strGuessFileName;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ContentType", str4);
            jSONObject.put("FilePath", str5);
            jSONObject.put("Id", strValueOf);
            jSONObject.put("Progress", 0);
            jSONObject.put("Type", 0);
            jSONObject.put("Url", str);
            this.v.put(strValueOf, jSONObject);
            a(jSONObject);
        } catch (JSONException e2) {
            Log.e(TAG, "An unexpected exception occurred while forming a download message.", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.F.onPause();
    }

    public void pause() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.G();
            }
        });
    }

    public static void pauseAll() {
        Iterator<WebView> it = X.iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                WebView.H();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H() {
        if (X.size() > 0) {
            X.get(0).F.pauseTimers();
        }
    }

    public void pointerDown(int i2, int i3, int i4, int i5, boolean z) {
        if (!z) {
            this.F.requestFocus();
        }
        if (b() && !J) {
            int iD = d(i2);
            int iD2 = d(i3);
            String strB = b(i4);
            this.b = strB;
            this.f.a(iD, iD2, "mouseMoved", strB, 0);
            this.f.a(iD, iD2, "mousePressed", strB, i5);
            return;
        }
        int iC = c(i4);
        this.c = iC;
        a(0, i2, i3, iC);
    }

    public void pointerUp(int i2, int i3, int i4, int i5) {
        if (b() && !J) {
            this.f.a(d(i2), d(i3), "mouseReleased", b(i4), i5);
            this.b = "none";
            return;
        }
        a(1, i2, i3, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, byte[] bArr) {
        this.F.postUrl(str, bArr);
    }

    public void postUrl(final String str, final byte[] bArr) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda49
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(str, bArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        this.F.reload();
    }

    public void reload() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.I();
            }
        });
    }

    public void resize(final int i2, final int i3) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda38
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(i2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        this.F.onResume();
    }

    public void resume() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda43
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.J();
            }
        });
    }

    public static void resumeAll() {
        Iterator<WebView> it = X.iterator();
        while (it.hasNext()) {
            it.next().resume();
        }
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda51
            @Override // java.lang.Runnable
            public final void run() {
                WebView.K();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K() {
        if (X.size() > 0) {
            X.get(0).F.resumeTimers();
        }
    }

    public void scroll(int i2, int i3) {
        this.F.scrollBy(d(i2), d(i3));
    }

    public void scroll(int i2, int i3, int i4, int i5) {
        a(8, i4, i5, 0, i2, i3);
    }

    public void sendKey(String str) {
        boolean z = false;
        if (b() && !I) {
            HashMap<String, com.vuplex.webview.d> map = V;
            if (map.containsKey(str)) {
                com.vuplex.webview.d dVar = map.get(str);
                this.f.a(0, dVar.d(), dVar.a(), dVar.b(), dVar.c());
                return;
            }
            if (str.length() == 2 && Character.isSurrogatePair(str.charAt(0), str.charAt(1))) {
                z = true;
            }
            if (z) {
                this.f.b(str);
                return;
            } else {
                this.f.a(str);
                return;
            }
        }
        if (str.equals("Enter") || str.equals("\n")) {
            str = "\\n";
        } else if (str.equals("Backspace")) {
            str = "\b";
        } else if (str.equals("\\")) {
            str = "\\\\";
        } else if (str.equals("'")) {
            str = "\\'";
        }
        c(String.format("_vuplexInternal.keyboardInputManager.sendKey('%s');", str));
    }

    public static void setAlternativeKeyboardInputSystemEnabled(boolean z) {
        I = z;
    }

    public static void setAlternativePointerInputSystemEnabled(boolean z) {
        J = z;
    }

    public static void setAutoplayEnabled(final boolean z) {
        K = z;
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                WebView.d(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(boolean z) {
        Iterator<WebView> it = X.iterator();
        while (it.hasNext()) {
            it.next().F.getSettings().setMediaPlaybackRequiresUserGesture(z);
        }
    }

    public static void setCameraAndMicrophoneEnabled(boolean z) {
        L = z;
    }

    public void setConsoleMessageEventsEnabled(boolean z) {
        this.d = z;
    }

    public static void setCookie(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("Name");
            String string2 = jSONObject.getString("Value");
            String string3 = jSONObject.getString("Domain");
            String string4 = jSONObject.getString("Path");
            boolean z = jSONObject.getBoolean("Secure");
            boolean z2 = jSONObject.getBoolean("HttpOnly");
            long j2 = jSONObject.getLong("ExpirationDate");
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.format("%s=%s", string, string2));
            String str2 = String.format("%s://%s%s", z ? Constants.SCHEME : "http", string3, string4);
            if (z) {
                arrayList.add("Secure");
            }
            if (z2) {
                arrayList.add("HttpOnly");
            }
            if (j2 != 0) {
                arrayList.add("Expires=" + new Date(j2 * 1000).toGMTString());
            }
            CookieManager.getInstance().setCookie(str2, UByte$$ExternalSyntheticBackport0.m("; ", arrayList));
        } catch (JSONException e2) {
            Log.e(TAG, "A JSONException occurred while setting the cookie: " + e2);
        }
    }

    public static void setDeepLinksEnabled(boolean z) {
        N = z;
    }

    public void setDownloadsEnabled(final boolean z) {
        if (z == (this.g != null)) {
            return;
        }
        if (z) {
            this.g = new b();
            f().registerReceiver(this.g, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        } else {
            f().unregisterReceiver(this.g);
            this.g = null;
        }
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(z);
            }
        });
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String strValueOf = String.valueOf(intent.getLongExtra("extra_download_id", -1L));
            JSONObject jSONObject = (JSONObject) WebView.this.v.get(strValueOf);
            if (jSONObject == null) {
                return;
            }
            WebView.this.v.remove(strValueOf);
            try {
                jSONObject.put("Type", 1);
                jSONObject.put("Progress", 1);
                WebView.this.a(jSONObject);
            } catch (JSONException e) {
                Log.e(WebView.TAG, "An unexpected exception occurred while forming a download message.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(boolean z) {
        this.F.setDownloadListener(z ? this : null);
    }

    public static void setDrmEnabled(boolean z) {
        Q = z;
    }

    public void setFileSelectionHandler(FileSelectionCallback fileSelectionCallback) {
        this.h = fileSelectionCallback;
    }

    public void setFocused(boolean z) {
        if (z) {
            this.F.requestFocus();
            c("_vuplexInternal.focusManager.setFocused(true);");
        } else {
            a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda30
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.L();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        android.webkit.WebView webView = this.F;
        if (webView != null) {
            webView.clearFocus();
            this.F.evaluateJavascript("_vuplexInternal.focusManager.setFocused(false);", null);
        }
    }

    public void setFocusedInputFieldEventsEnabled(boolean z) {
        this.j = z;
        s();
    }

    public void setForceDark(final int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda33
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.g(i2);
                }
            });
        } else {
            Log.w(TAG, "AndroidWebView.SetForceDark() was called but will be ignored because that API is only available on Android API level >= 29.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i2) {
        this.F.getSettings().setForceDark(i2);
    }

    public void setFullscreenEnabled(boolean z) {
        if (this.k == z) {
            return;
        }
        this.k = z;
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.M();
            }
        });
    }

    public static void setGeolocationPermissionEnabled(boolean z) {
        R = z;
    }

    public static void setIgnoreCertificateErrors(boolean z) {
        S = z;
    }

    public void setInitialScale(float f2) {
        a(f2, false);
    }

    public void setMediaPlaybackRequiresUserGesture(final boolean z) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(boolean z) {
        this.F.getSettings().setMediaPlaybackRequiresUserGesture(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(int i2) {
        this.F.getSettings().setMixedContentMode(i2);
    }

    public void setMixedContentMode(final int i2) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h(i2);
            }
        });
    }

    public void setNativeFileSelectionEnabled(boolean z) {
        this.p = z;
    }

    public void setNativeOnScreenKeyboardEnabled(final boolean z) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(boolean z) {
        this.F.setFocusable(z);
        this.F.setFocusableInTouchMode(z);
    }

    public static void setNativeViewGroup(ViewGroup viewGroup) {
        T = viewGroup;
    }

    public void setNativeZoomEnabled(boolean z) {
        this.q = z;
        s();
        if (z) {
            return;
        }
        c("_vuplexInternal.viewportMetaTagManager.overrideViewportMetaTag()");
    }

    public void setPopupMode(int i2) {
        this.x = i.values()[i2];
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.N();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        i iVar = this.x;
        this.F.getSettings().setSupportMultipleWindows(iVar == i.LOAD_IN_NEW_WEBVIEW || iVar == i.NOTIFY_WITHOUT_LOADING);
    }

    public void setRect(final int i2, final int i3, final int i4, final int i5) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(i2, i3, i4, i5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(int i2, int i3, int i4, int i5) {
        this.F.setX(i2);
        this.F.setY(i3);
        b(i4, i5);
    }

    public static void setRemoteDebuggingEnabled(boolean z) {
        U = z ? j.TRUE : j.FALSE;
    }

    public void setScriptAlertHandler(StringAndBooleanDelegateCallback stringAndBooleanDelegateCallback) {
        this.B = stringAndBooleanDelegateCallback;
    }

    public void setScriptConfirmHandler(StringAndBooleanDelegateCallback stringAndBooleanDelegateCallback) {
        this.C = stringAndBooleanDelegateCallback;
    }

    public void setScrollbarsEnabled(boolean z) {
        this.F.setVerticalScrollBarEnabled(z);
        this.F.setHorizontalScrollBarEnabled(z);
    }

    public static void setStorageEnabled(boolean z) {
        W = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(int i2) {
        this.F.getSettings().setTextZoom(i2);
    }

    public void setTextZoom(final int i2) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i(i2);
            }
        });
    }

    public void setUserAgent(final boolean z) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda37
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(boolean z) {
        this.F.getSettings().setUserAgentString(z ? null : P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(String str) {
        this.F.getSettings().setUserAgentString(str);
    }

    public void setUserAgent(final String str) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.k(str);
            }
        });
    }

    public void setVisible(final boolean z) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(boolean z) {
        if (z) {
            this.F.bringToFront();
        } else {
            i();
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        this.F.stopLoading();
    }

    public void stopLoad() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda39
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.O();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f2) {
        this.F.zoomBy(f2);
    }

    public void zoomBy(final float f2) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(f2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        a(this.z + 0.1f, true);
    }

    public void zoomIn() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.P();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        a(Math.max(this.z - 0.1f, 0.1f), true);
    }

    public void zoomOut() {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.Q();
            }
        });
    }

    class c extends HashMap<String, com.vuplex.webview.d> {
        c() {
            put("Alt", new com.vuplex.webview.d("Alt", 18));
            put("Control", new com.vuplex.webview.d("Control", 17));
            put("CapsLock", new com.vuplex.webview.d("CapsLock", 20));
            put("Meta", new com.vuplex.webview.d("Meta", 91));
            put("NumLock", new com.vuplex.webview.d("NumLock", 144));
            put("ScrollLock", new com.vuplex.webview.d("ScrollLock", 145));
            put("Enter", new com.vuplex.webview.d("Enter", 13, "\r"));
            put("Tab", new com.vuplex.webview.d("Tab", 9));
            put("ArrowDown", new com.vuplex.webview.d("ArrowDown", 40));
            put("ArrowLeft", new com.vuplex.webview.d("ArrowLeft", 37));
            put("ArrowRight", new com.vuplex.webview.d("ArrowRight", 39));
            put("ArrowUp", new com.vuplex.webview.d("ArrowUp", 38));
            put("End", new com.vuplex.webview.d("End", 35));
            put("Home", new com.vuplex.webview.d("Home", 36));
            put("PageDown", new com.vuplex.webview.d("PageDown", 34));
            put("PageUp", new com.vuplex.webview.d("PageUp", 33));
            put("Backspace", new com.vuplex.webview.d("Backspace", 8));
            put("Clear", new com.vuplex.webview.d("Clear", 12));
            put("CrSel", new com.vuplex.webview.d("CrSel", 247));
            put("Delete", new com.vuplex.webview.d("Delete", 46));
            put("EraseEof", new com.vuplex.webview.d("EraseEof", 249));
            put("ExSel", new com.vuplex.webview.d("ExSel", 248));
            put("Insert", new com.vuplex.webview.d("Insert", 45));
            put(HttpHeaders.ACCEPT, new com.vuplex.webview.d(HttpHeaders.ACCEPT, 30));
            put("Attn", new com.vuplex.webview.d("Attn", 240));
            put("Attn", new com.vuplex.webview.d("Attn", 240));
            put("ContextMenu", new com.vuplex.webview.d("ContextMenu", 93));
            put("Escape", new com.vuplex.webview.d("Escape", 27));
            put("Execute", new com.vuplex.webview.d("Execute", 43));
            put("Finish", new com.vuplex.webview.d("Finish", 241));
            put("Help", new com.vuplex.webview.d("Help", 47));
            put("Pause", new com.vuplex.webview.d("Pause", 19));
            put("Play", new com.vuplex.webview.d("Play", 250));
            put("Select", new com.vuplex.webview.d("Select", 41));
            put("PrintScreen", new com.vuplex.webview.d("PrintScreen", 44));
            put("Standby", new com.vuplex.webview.d("Standby", 95));
            put("Alphanumeric", new com.vuplex.webview.d("Alphanumeric", 240));
            put("Convert", new com.vuplex.webview.d("Convert", 28));
            put("FinalMode", new com.vuplex.webview.d("FinalMode", 24));
            put("ModeChange", new com.vuplex.webview.d("ModeChange", 31));
            put("NonConvert", new com.vuplex.webview.d("NonConvert", 29));
            put("Process", new com.vuplex.webview.d("Process", 229));
            put("F1", new com.vuplex.webview.d("F1", 112));
            put("F2", new com.vuplex.webview.d("F2", 113));
            put("F3", new com.vuplex.webview.d("F3", 114));
            put("F4", new com.vuplex.webview.d("F4", 115));
            put("F5", new com.vuplex.webview.d("F5", 116));
            put("F6", new com.vuplex.webview.d("F6", 117));
            put("F7", new com.vuplex.webview.d("F7", 118));
            put("F8", new com.vuplex.webview.d("F8", 119));
            put("F9", new com.vuplex.webview.d("F9", 120));
            put("F10", new com.vuplex.webview.d("F10", 121));
            put("F11", new com.vuplex.webview.d("F11", 122));
            put("F12", new com.vuplex.webview.d("F12", 123));
            put("F13", new com.vuplex.webview.d("F13", 124));
            put("F14", new com.vuplex.webview.d("F14", 125));
            put("F15", new com.vuplex.webview.d("F15", 126));
            put("F16", new com.vuplex.webview.d("F16", WorkQueueKt.MASK));
            put("F17", new com.vuplex.webview.d("F17", 128));
            put("F18", new com.vuplex.webview.d("F18", 129));
            put("F19", new com.vuplex.webview.d("F19", 130));
            put("F20", new com.vuplex.webview.d("F20", 131));
            put("MediaPlayPause", new com.vuplex.webview.d("MediaPlayPause", 179));
            put("MediaStop", new com.vuplex.webview.d("MediaStop", 178));
            put("MediaTrackNext", new com.vuplex.webview.d("MediaTrackNext", 176));
            put("MediaTrackPrevious", new com.vuplex.webview.d("MediaTrackPrevious", 177));
            put("AudioVolumeDown", new com.vuplex.webview.d("AudioVolumeDown", 174));
            put("AudioVolumeMute", new com.vuplex.webview.d("AudioVolumeMute", 173));
            put("AudioVolumeUp", new com.vuplex.webview.d("AudioVolumeUp", 175));
            put("LaunchMail", new com.vuplex.webview.d("LaunchMail", 180));
            put("LaunchMediaPlayer", new com.vuplex.webview.d("LaunchMediaPlayer", 181));
            put("LaunchApplication1", new com.vuplex.webview.d("LaunchApplication1", 182));
            put("LaunchApplication2", new com.vuplex.webview.d("LaunchApplication2", 183));
            put("BrowserBack", new com.vuplex.webview.d("BrowserBack", 166));
            put("BrowserFavorites", new com.vuplex.webview.d("BrowserFavorites", 171));
            put("BrowserForward", new com.vuplex.webview.d("BrowserForward", 167));
            put("BrowserHome", new com.vuplex.webview.d("BrowserHome", 172));
            put("BrowserRefresh", new com.vuplex.webview.d("BrowserRefresh", 168));
            put("BrowserSearch", new com.vuplex.webview.d("BrowserSearch", 170));
            put("BrowserStop", new com.vuplex.webview.d("BrowserStop", 169));
            put("Decimal", new com.vuplex.webview.d("Decimal", 110));
            put("Multiply", new com.vuplex.webview.d("Multiply", 106));
            put("Add", new com.vuplex.webview.d("Add", ModuleDescriptor.MODULE_VERSION));
            put("Divide", new com.vuplex.webview.d("Divide", 111));
            put("Subtract", new com.vuplex.webview.d("Subtract", 109));
            put("Separator", new com.vuplex.webview.d("Separator", 108));
        }
    }

    private void a(boolean z) {
        if (this.F.getParent() != null) {
            return;
        }
        g().addView(this.F, 0);
        if (z) {
            this.F.bringToFront();
        }
    }

    private int c(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 4;
        }
        Log.w(TAG, "Unrecognized mouse button: " + i2);
        return 1;
    }

    private String b(int i2) {
        if (i2 == 0) {
            return "left";
        }
        if (i2 == 1) {
            return "right";
        }
        if (i2 == 2) {
            return "middle";
        }
        Log.w(TAG, "Unrecognized mouseButton enum value: " + i2);
        return "left";
    }

    protected android.webkit.WebView a() {
        g gVar = new g(this, f());
        gVar.getSettings().setBuiltInZoomControls(true);
        gVar.getSettings().setDisplayZoomControls(false);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        com.vuplex.webview.b bVar = this.f;
        return bVar != null && bVar.f();
    }

    private void a(int i2, int i3, int i4, int i5) {
        a(i2, i3, i4, i5, 0, 0);
    }

    private void a(final int i2, final int i3, final int i4, final int i5, final int i6, final int i7) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(i2, i3, i4, i6, i7, i5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i2 == 0) {
            this.D = SystemClock.uptimeMillis();
        }
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = 1776;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.x = d(i3);
        pointerCoords.y = d(i4);
        pointerCoords.pressure = 1.0f;
        pointerCoords.size = 1.0f;
        if (i2 == 8) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(f());
            viewConfiguration.getScaledVerticalScrollFactor();
            float scaledHorizontalScrollFactor = (-d(i5)) / viewConfiguration.getScaledHorizontalScrollFactor();
            float scaledVerticalScrollFactor = (-d(i6)) / viewConfiguration.getScaledVerticalScrollFactor();
            pointerCoords.setAxisValue(10, scaledHorizontalScrollFactor);
            pointerCoords.setAxisValue(9, scaledVerticalScrollFactor);
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(this.D, SystemClock.uptimeMillis(), i2, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, i7, 1.0f, 1.0f, 0, 0, 8194, 0);
        if (i2 == 7 || i2 == 8) {
            this.F.dispatchGenericMotionEvent(motionEventObtain);
        } else {
            this.F.dispatchTouchEvent(motionEventObtain);
        }
    }

    protected void a(Canvas canvas) {
        ((g) this.F).a(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        b("HandleDownloadProgressChanged", jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        e("HandleLoadFailed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        e("HandleLoadStarted");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        b("HandleMessageEmitted", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Type", "LOAD");
            jSONObject.put("Url", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("urlAction", jSONObject);
            jSONObject2.put("type", "vuplex.webview.urlChanged");
            a(jSONObject2.toString());
        } catch (JSONException e2) {
            Log.e(TAG, "An unexpected exception occurred while emitting the UrlChanged event: " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        executeJavaScript(str, null);
    }

    private Bitmap e() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.H, this.m, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-this.F.getScrollX(), -this.F.getScrollY());
        a(canvas);
        return bitmapCreateBitmap;
    }

    protected static Context f() {
        return UnityPlayer.currentActivity;
    }

    private static String[] a(String str, final String str2) {
        String cookie = CookieManager.getInstance().getCookie(str);
        if (cookie == null) {
            return new String[0];
        }
        String[] strArrSplit = cookie.split("; ");
        return str2 == null ? strArrSplit : (String[]) Arrays.stream(strArrSplit).filter(new Predicate() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda52
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return WebView.c(str2, (String) obj);
            }
        }).toArray(new IntFunction() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda2
            @Override // java.util.function.IntFunction
            public final Object apply(int i2) {
                return WebView.e(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(String str, String str2) {
        return str2.startsWith(str + "=");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String[] e(int i2) {
        return new String[i2];
    }

    private static String[] a(Uri uri) {
        String[] strArrSplit = uri.getHost().split("\\.");
        if (strArrSplit.length <= 2) {
            return new String[0];
        }
        if (strArrSplit[0].matches("\\d+")) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 1; i2 < strArrSplit.length - 1; i2++) {
            arrayList.add(0, UByte$$ExternalSyntheticBackport0.m(".", (String[]) Arrays.copyOfRange(strArrSplit, i2, strArrSplit.length)));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ViewGroup g() {
        ViewGroup viewGroup = T;
        return viewGroup != null ? viewGroup : (ViewGroup) UnityPlayer.currentActivity.getWindow().getDecorView().getRootView();
    }

    private int d(int i2) {
        return (int) (i2 / this.z);
    }

    void h() {
        String str = "about:blank#" + UUID.randomUUID().toString();
        this.F.loadUrl(str);
        new d(str).execute(new Void[0]);
    }

    class d extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            try {
                a(null, 100);
            } catch (Exception e) {
                Log.e(WebView.TAG, "An unexpected error occurred while connecting to a page", e);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0019 A[Catch: Exception -> 0x0037, TryCatch #0 {Exception -> 0x0037, blocks: (B:3:0x0002, B:4:0x000b, B:5:0x0013, B:7:0x0019, B:9:0x002b, B:11:0x0031), top: B:23:0x0002 }] */
        public void a(com.vuplex.webview.h hVar, int i) {
            if (hVar == null) {
                try {
                    com.vuplex.webview.h hVar2 = new com.vuplex.webview.h();
                    hVar2.b();
                    hVar = hVar2;
                    for (com.vuplex.webview.b bVar : hVar.c()) {
                        if (!this.a.equals(bVar.e()) && !bVar.f()) {
                            WebView.this.f = bVar;
                            break;
                        }
                    }
                } catch (Exception e) {
                    Log.e(WebView.TAG, "An exception occurred while polling for an unconnected page.", e);
                }
            } else {
                while (r0.hasNext()) {
                    if (!this.a.equals(bVar.e())) {
                    }
                }
            }
            if (WebView.this.f != null) {
                WebView.this.f.a(new a());
                WebView.this.f.a(new b());
                WebView.this.n = true;
                WebView.this.e("HandleInitFinished");
                if (WebView.this.E != null) {
                    String str = WebView.this.E;
                    WebView.this.E = null;
                    WebView.this.loadUrl(str);
                    return;
                }
                return;
            }
            b(hVar, i);
        }

        class a implements com.vuplex.webview.b.c {
            a() {
            }

            @Override // com.vuplex.webview.b.c
            public void a(int i) {
                WebView.this.f.a(i, WebView.this.a);
            }
        }

        class b implements com.vuplex.webview.b.InterfaceC0039b {
            b() {
            }

            @Override // com.vuplex.webview.b.InterfaceC0039b
            public void a() {
                WebView.this.f.d();
            }
        }

        private void b(com.vuplex.webview.h hVar, int i) {
            if (i <= 1) {
                Log.e(WebView.TAG, "Connecting to the page failed and no connection attempts are remaining.");
            } else {
                new Timer().schedule(new c(i, hVar), 100L);
            }
        }

        class c extends TimerTask {
            final /* synthetic */ int a;
            final /* synthetic */ com.vuplex.webview.h b;

            c(int i, com.vuplex.webview.h hVar) {
                this.a = i;
                this.b = hVar;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Log.d(WebView.TAG, String.format("Couldn't connect to the page. Trying again with %s attempts remaining", Integer.valueOf(this.a)));
                d.this.a(this.b, this.a - 1);
            }
        }
    }

    private void b(final int i2, final int i3, final int i4, final int i5) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(this, i2, i3, i4, i5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(WebView webView, int i2, int i3, int i4, int i5) {
        boolean zN = n();
        if (zN) {
            android.webkit.WebView.setWebContentsDebuggingEnabled(true);
        }
        this.F = a();
        X.add(webView);
        this.F.setX(i2);
        this.F.setY(i3);
        b(i4, i5);
        if (M) {
            this.F.clearCache(true);
            M = false;
        }
        b(true);
        this.F.setFindListener(webView);
        WebSettings settings = this.F.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUserAgentString(O);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setMixedContentMode(2);
        settings.setAllowFileAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(W);
        settings.setAppCacheEnabled(W);
        settings.setSavePassword(W);
        settings.setSaveFormData(W);
        if (!W) {
            settings.setCacheMode(2);
        }
        CookieManager.getInstance().setAcceptCookie(W);
        int i6 = Build.VERSION.SDK_INT;
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.F, W);
        if (L) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        } else {
            settings.setMediaPlaybackRequiresUserGesture(!K);
        }
        a aVar = null;
        this.F.setWebViewClient(i6 >= 26 ? new l(this, aVar) : new k(this, aVar));
        M();
        com.vuplex.webview.f fVar = new com.vuplex.webview.f(webView);
        this.G = fVar;
        this.F.addJavascriptInterface(fVar, "_vuplexBridge");
        a(l());
        boolean z = this.y != null;
        if (!zN) {
            e("HandleInitFinished");
        } else if (z) {
            this.e = true;
        } else {
            h();
        }
        if (z) {
            ((android.webkit.WebView.WebViewTransport) this.y.obj).setWebView(this.F);
            this.y.sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.F.copyBackForwardList();
        int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
        return currentIndex > 1 && webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl().split("#")[0].equals(str.split("#")[0]);
    }

    private void i() {
        ViewGroup viewGroup = (ViewGroup) this.F.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.F);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(int i2, int i3) {
        this.H = i2;
        this.m = i3;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
        layoutParams.setMargins(0, 0, 0, 0);
        this.F.setLayoutParams(layoutParams);
        this.F.measure(View.MeasureSpec.makeMeasureSpec(i2, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(i3, Ints.MAX_POWER_OF_TWO));
    }

    protected static void a(Runnable runnable) {
        UnityPlayer.currentActivity.runOnUiThread(runnable);
    }

    private static void j() {
        Matcher matcher = Pattern.compile("Chrome/([0-9.]*) ").matcher(WebSettings.getDefaultUserAgent(f()));
        String strGroup = matcher.find() ? matcher.group(1) : "90.0.0.0";
        Integer.parseInt(strGroup.split("\\.")[0]);
        P = String.format("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/%s Safari/537.36", strGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        b(str, "");
    }

    protected void b(String str, String str2) {
        UnityPlayer.UnitySendMessage(this.l, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(ConsoleMessage.MessageLevel messageLevel) {
        int i2 = e.a[messageLevel.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return "DEBUG";
        }
        if (i2 != 3) {
            return i2 != 4 ? "LOG" : "WARNING";
        }
        return "ERROR";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void M() {
        a aVar = null;
        this.F.setWebChromeClient(o() ? new h(this, aVar) : new f(this, aVar));
    }

    private void b(boolean z) {
        if (this.t != z) {
            this.t = z;
            this.F.setBackgroundColor(z ? 0 : -1);
        }
    }

    private void a(final float f2, final boolean z) {
        a(new Runnable() { // from class: com.vuplex.webview.WebView$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(f2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(float f2, boolean z) {
        this.z = f2;
        this.A = z;
        this.F.setInitialScale((int) (f2 * 100.0f));
    }

    protected boolean n() {
        return U == j.TRUE;
    }

    protected boolean o() {
        return this.k;
    }

    protected boolean q() {
        return !this.q;
    }

    private String f(String str) {
        if ((!str.startsWith("file:") && !str.startsWith("jar:")) || !str.contains("!/assets/")) {
            return str;
        }
        return "file:///android_asset/" + str.substring(str.indexOf("!/assets/") + 9);
    }

    private void s() {
        Object[] objArr = new Object[6];
        objArr[0] = "if(typeof Object.assign!=\"function\"){Object.defineProperty(Object,\"assign\",{value:function e(t){\"use strict\";if(t==null){throw new TypeError(\"Cannot convert undefined or null to object\")}var n=Object(t);for(var i=1;i<arguments.length;i++){var r=arguments[i];if(r!=null){for(var o in r){if(Object.prototype.hasOwnProperty.call(r,o)){n[o]=r[o]}}}}return n},writable:true,configurable:true})}var System;(function(e){var a={};var u={};function t(e,t,n){u[e]={deps:t,factory:n}}e.register=t;function n(e,t){a[e]=t}e.registerExternal=n;function c(e){if(e in a)return a[e];return i(e)}e.require=c;function l(e){var t=c(e);return Promise.resolve(t)}function i(e){if(!(e in u))throw new Error(\"Cannot resolve '\"+e+\"'\");var t=u[e];var n={};a[e]=n;function i(e,t){n[e]=t}var r=t.factory(i,{id:e,import:l});for(var o=0;o<t.deps.length;o++){var s=t.deps[o];r.setters[o](c(s))}r.execute();return n}})(System||(System={}));var __extends=this&&this.__extends||function(){var i=function(e,t){i=Object.setPrototypeOf||{__proto__:[]}instanceof Array&&function(e,t){e.__proto__=t}||function(e,t){for(var n in t)if(Object.prototype.hasOwnProperty.call(t,n))e[n]=t[n]};return i(e,t)};return function(e,t){if(typeof t!==\"function\"&&t!==null)throw new TypeError(\"Class extends value \"+String(t)+\" is not a constructor or null\");i(e,t);function n(){this.constructor=e}e.prototype=t===null?Object.create(t):(n.prototype=t.prototype,new n)}}();var __awaiter=this&&this.__awaiter||function(e,s,n,a){function u(t){return t instanceof n?t:new n(function(e){e(t)})}return new(n||(n=Promise))(function(t,n){function i(e){try{o(a.next(e))}catch(e){n(e)}}function r(e){try{o(a[\"throw\"](e))}catch(e){n(e)}}function o(e){e.done?t(e.value):u(e.value).then(i,r)}o((a=a.apply(e,s||[])).next())})};var __generator=this&&this.__generator||function(e,n){var i={label:0,sent:function(){if(s[0]&1)throw s[1];return s[1]},trys:[],ops:[]},r,o,s,t;return t={next:a(0),throw:a(1),return:a(2)},typeof Symbol===\"function\"&&(t[Symbol.iterator]=function(){return this}),t;function a(t){return function(e){return u([t,e])}}function u(t){if(r)throw new TypeError(\"Generator is already executing.\");while(i)try{if(r=1,o&&(s=t[0]&2?o[\"return\"]:t[0]?o[\"throw\"]||((s=o[\"return\"])&&s.call(o),0):o.next)&&!(s=s.call(o,t[1])).done)return s;if(o=0,s)t=[t[0]&2,s.value];switch(t[0]){case 0:case 1:s=t;break;case 4:i.label++;return{value:t[1],done:false};case 5:i.label++;o=t[1];t=[0];continue;case 7:t=i.ops.pop();i.trys.pop();continue;default:if(!(s=i.trys,s=s.length>0&&s[s.length-1])&&(t[0]===6||t[0]===2)){i=0;continue}if(t[0]===3&&(!s||t[1]>s[0]&&t[1]<s[3])){i.label=t[1];break}if(t[0]===6&&i.label<s[1]){i.label=s[1];s=t;break}if(s&&i.label<s[2]){i.label=s[2];i.ops.push(t);break}if(s[2])i.ops.pop();i.trys.pop();continue}t=n.call(e,i)}catch(e){t=[6,e];o=0}finally{r=s=0}if(t[0]&5)throw t[1];return{value:t[0]?t[1]:void 0,done:true}}};System.register(\"utils/EventEmitter\",[],function(e,t){\"use strict\";var n;var i=t&&t.id;return{setters:[],execute:function(){n=function(){function e(){this._listeners={}}e.prototype.addListener=function(e,t){if(!this._listeners[e]){this._listeners[e]=[]}if(this._listeners[e].indexOf(t)===-1){this._listeners[e].push(t)}};e.prototype.emit=function(t){var e=[];for(var n=1;n<arguments.length;n++){e[n-1]=arguments[n]}if(!this._listeners[t]){return}for(var i=0,r=this._listeners[t];i<r.length;i++){var o=r[i];try{o.apply(void 0,e)}catch(e){console.error(\"An error occurred while invoking the '\"+t+\"' event handler.\",e)}}};e.prototype.removeListener=function(e,t){if(!this._listeners[e]){return}var n=this._listeners[e].indexOf(t);if(n!==-1){this._listeners[e].splice(n,1)}};return e}();e(\"default\",n)}}});System.register(\"IBridge\",[],function(e,t){\"use strict\";var n=t&&t.id;return{setters:[],execute:function(){}}});System.register(\"BaseBridge\",[\"utils/EventEmitter\"],function(e,t){\"use strict\";var n,i;var r=t&&t.id;return{setters:[function(e){n=e}],execute:function(){i=function(){function e(){this._eventEmitter=new n.default;this._eventResponseResolveFunctions={}}e.prototype.addEventListener=function(e,t){this._eventEmitter.addListener(e,t)};e.prototype.removeEventListener=function(e,t){this._eventEmitter.removeListener(e,t)};e.prototype.postMessageWithResponse=function(n){var i=this;var r;do{r=Math.random().toString()}while(r in this._eventResponseResolveFunctions);return new window.Promise(function(e,t){i._eventResponseResolveFunctions[r]=e;n=Object.assign({responseId:r},n);setTimeout(t,1e3);i.postMessage(n)}).then(function(e){delete i._eventResponseResolveFunctions[r];return e}).catch(function(){delete i._eventResponseResolveFunctions[r];throw new Error(\"The native module didn't respond to the event in time.\")})};e.prototype._emit=function(e,t){this._eventEmitter.emit(e,t)};e.prototype._respondToEvent=function(e){var t=e.responseId,n=e.value;var i=this._eventResponseResolveFunctions[t];if(i){i(n)}};return e}();e(\"default\",i)}}});System.register(\"android/AndroidBridge\",[\"BaseBridge\"],function(e,t){\"use strict\";var n,i;var r=t&&t.id;return{setters:[function(e){n=e}],execute:function(){i=function(e){__extends(t,e);function t(){return e!==null&&e.apply(this,arguments)||this}t.prototype.postMessage=function(e){var t=typeof e===\"string\"?e:JSON.stringify(e);window._vuplexBridge.postMessage(t)};return t}(n.default);e(\"default\",i)}}});System.register(\"IFrameBridge\",[\"BaseBridge\"],function(e,t){\"use strict\";var n,i;var r=t&&t.id;return{setters:[function(e){n=e}],execute:function(){i=function(e){__extends(t,e);function t(){return e!==null&&e.apply(this,arguments)||this}t.prototype.postMessage=function(e){};return t}(n.default);e(\"default\",i)}}});System.register(\"MessageType\",[],function(e,t){\"use strict\";var n;var i=t&&t.id;return{setters:[],execute:function(){(function(e){e[\"FocusedInputFieldChanged\"]=\"vuplex.webview.focusedInputFieldChanged\";e[\"PageTransparencyDetermined\"]=\"vuplex.webview.pageTransparencyDetermined\";e[\"TitleChanged\"]=\"vuplex.webview.titleChanged\";e[\"UrlChanged\"]=\"vuplex.webview.urlChanged\"})(n||(n={}));e(\"default\",n)}}});System.register(\"utils/flattenPrototypes\",[],function(e,t){\"use strict\";var n=t&&t.id;function i(e,t){var n,i;while(t.constructor.name!==\"Object\"){for(var r=0,o=Object.getOwnPropertyNames(t);r<o.length;r++){var s=o[r];var a=Object.getOwnPropertyDescriptor(t,s);if(a.get||a.set){(n=a.get)===null||n===void 0?void 0:n.bind(e);(i=a.set)===null||i===void 0?void 0:i.bind(e)}else{var u=t[s];if(typeof u===\"function\"&&s!==\"constructor\"){e[s]=u.bind(e)}}}t=Object.getPrototypeOf(t)}}e(\"default\",i);return{setters:[],execute:function(){}}});System.register(\"UrlActionType\",[],function(e,t){\"use strict\";var n;var i=t&&t.id;return{setters:[],execute:function(){(function(e){e[\"Load\"]=\"LOAD\";e[\"PushState\"]=\"PUSH_STATE\";e[\"ReplaceState\"]=\"REPLACE_STATE\";e[\"HashChange\"]=\"HASH_CHANGE\"})(n||(n={}));e(\"default\",n)}}});System.register(\"FocusedInputFieldType\",[],function(e,t){\"use strict\";var n;var i=t&&t.id;return{setters:[],execute:function(){(function(e){e[\"Text\"]=\"TEXT\";e[\"None\"]=\"NONE\"})(n||(n={}));e(\"default\",n)}}});System.register(\"isTextInputOrTextarea\",[],function(e,t){\"use strict\";var i;var n=t&&t.id;function r(e,t){if(e instanceof t.HTMLInputElement){var n=i[e.type.toLowerCase()];return!n}return e instanceof t.HTMLTextAreaElement}e(\"default\",r);return{setters:[],execute:function(){i={button:true,checkbox:true,color:true,file:true,hidden:true,image:true,radio:true,range:true,reset:true,submit:true}}}});System.register(\"getActiveElement\",[],function(e,t){\"use strict\";var n=t&&t.id;function i(e){return r(e.document.activeElement)}e(\"default\",i);function r(e){if(e===null||e===void 0?void 0:e.shadowRoot){return r(e.shadowRoot.activeElement)}return e}return{setters:[],execute:function(){}}});System.register(\"focusedElementIsEditable\",[\"isTextInputOrTextarea\",\"getActiveElement\"],function(e,t){\"use strict\";var n,i;var r=t&&t.id;function o(e){var t=i.default(e);return t&&(n.default(t,e)||t.isContentEditable)}e(\"default\",o);return{setters:[function(e){n=e},function(e){i=e}],execute:function(){}}});System.register(\"BrowserAgent\",[\"utils/EventEmitter\",\"IFrameBridge\",\"MessageType\",\"utils/flattenPrototypes\",\"UrlActionType\",\"FocusedInputFieldType\",\"focusedElementIsEditable\",\"getActiveElement\"],function(e,t){\"use strict\";var n,o,s,a,u,c,l,d,i;var r=t&&t.id;return{setters:[function(e){n=e},function(e){o=e},function(e){s=e},function(e){a=e},function(e){u=e},function(e){c=e},function(e){l=e},function(e){d=e}],execute:function(){i=function(n){__extends(r,n);function r(e,t){var i=n.call(this)||this;i._consoleApiPatched=false;i._consoleMessageEventsEnabled=false;i._focusedInputField=null;i._focusedInputFieldIntervalToken=0;i._isInIframe=parent!==window;i._title=\"\";i._checkFocusedInputField=function(){var e=l.default(i._window);var t=e?d.default(i._window):null;if(i._focusedInputField!==t){if(i._focusedInputField){i._focusedInputField.removeEventListener(\"click\",i._handleFocusedInputFieldClicked)}if(t){t.addEventListener(\"click\",i._handleFocusedInputFieldClicked)}var n=e?c.default.Text:c.default.None;i._focusedInputField=t;i._bridge.postMessage({type:s.default.FocusedInputFieldChanged,value:n})}};i._handleFocusedInputFieldClicked=function(){i._bridge.postMessage({type:s.default.FocusedInputFieldChanged,value:c.default.Text})};i._consoleMessageEventsEnabled=!!(t===null||t===void 0?void 0:t.enableConsoleMessageEvents);i._windowReference=t===null||t===void 0?void 0:t.window;i._patchConsoleApiIfNeeded();a.default(i,r.prototype);if(i._isInIframe){i._bridge=new o.default}else{i._bridge=e}if(i._document.readyState===\"loading\"||!i._document.head){i._document.addEventListener(\"DOMContentLoaded\",function(){i._performPostDomLoadInitialization(t===null||t===void 0?void 0:t.enableFocusedInputFieldEvents)})}else{i._performPostDomLoadInitialization(t===null||t===void 0?void 0:t.enableFocusedInputFieldEvents)}if(i._isInMainFrame){i._emitUrlChange(u.default.Load);i._watchForUrlChanges()}return i}r.prototype.setConsoleMessageEventsEnabled=function(e){this._consoleMessageEventsEnabled=e;this._patchConsoleApiIfNeeded()};r.prototype.setFocusedInputFieldEventsEnabled=function(e){if(e&&!this._focusedInputFieldIntervalToken){this._focusedInputFieldIntervalToken=this._window.setInterval(this._checkFocusedInputField,200)}};Object.defineProperty(r.prototype,\"_document\",{get:function(){return this._window.document},enumerable:false,configurable:true});Object.defineProperty(r.prototype,\"_window\",{get:function(){return this._windowReference||window},enumerable:false,configurable:true});r.prototype._checkForTitleChanges=function(){var e=this._document.title;if(!e||this._title===e){return}this._title=e;this._bridge.postMessage({type:s.default.TitleChanged,value:e})};r.prototype._determinePageTransparency=function(){var e=this._document.head.getElementsByTagName(\"meta\");var t=Array.prototype.filter.call(e,function(e){return e.getAttribute(\"name\")===\"transparent\"})[0];var n=!!t&&t.getAttribute(\"content\")===\"true\";this._bridge.postMessage({type:s.default.PageTransparencyDetermined,value:n})};r.prototype._emitUrlChange=function(e){try{var t=this._document.URL;if(t.indexOf(\"chrome-error://\")===0){return}if(t.indexOf(\"about:\")===0){return}if(t.indexOf(\"ms-local-stream://\")===0){return}if(t.indexOf(\".pdf?file=\")!==-1){return}this._bridge.postMessage({type:s.default.UrlChanged,urlAction:{Url:t,Title:this._document.title,Type:e}})}catch(e){console.error(\"An error occurred while handling the URL change.\",e)}};Object.defineProperty(r.prototype,\"_isInMainFrame\",{get:function(){return parent===window},enumerable:false,configurable:true});r.prototype._onHashChange=function(){this._emitUrlChange(u.default.HashChange)};r.prototype._onPushState=function(){this._emitUrlChange(u.default.PushState)};r.prototype._onReplaceState=function(){this._emitUrlChange(u.default.ReplaceState)};r.prototype._patchConsoleApiIfNeeded=function(){if(this._consoleApiPatched||!this._consoleMessageEventsEnabled){return}this._consoleApiPatched=true;this._patchConsoleMethod(\"log\",\"LOG\");this._patchConsoleMethod(\"info\",\"LOG\");this._patchConsoleMethod(\"debug\",\"DEBUG\");this._patchConsoleMethod(\"error\",\"ERROR\");this._patchConsoleMethod(\"warn\",\"WARNING\")};r.prototype._patchConsoleMethod=function(e,i){var r=this;var o=this._window.console[e].bind(this._window.console);this._window.console[e]=function(){var e=[];for(var t=0;t<arguments.length;t++){e[t]=arguments[t]}if(r._consoleMessageEventsEnabled){try{var n=e.map(function(e){return typeof e===\"object\"&&!(e instanceof r._window.Error)?JSON.stringify(e):e}).join(\", \");r._bridge.postMessage({type:\"vuplex.webview.consoleMessageLogged\",level:i,message:n})}catch(e){}}o.apply(void 0,e)}};r.prototype._performPostDomLoadInitialization=function(e){if(this._isInMainFrame){this._window.setInterval(this._checkForTitleChanges.bind(this),200);this._determinePageTransparency()}if(e){this.setFocusedInputFieldEventsEnabled(true)}};r.prototype._watchForUrlChanges=function(){var i=this;var r=this._window.history.pushState;this._window.history.pushState=function(){var e=[];for(var t=0;t<arguments.length;t++){e[t]=arguments[t]}var n=r.apply(i._window.history,e);i._onPushState();return n};var o=this._window.history.replaceState;this._window.history.replaceState=function(){var e=[];for(var t=0;t<arguments.length;t++){e[t]=arguments[t]}var n=o.apply(i._window.history,e);i._onReplaceState();return n};this._window.addEventListener(\"hashchange\",this._onHashChange.bind(this));this._window.addEventListener(\"yt-navigate-finish\",this._onPushState.bind(this))};return r}(n.default);e(\"default\",i)}}});System.register(\"initBrowserAgent\",[\"BrowserAgent\"],function(e,t){\"use strict\";var r;var n=t&&t.id;function i(e,t){var n;var i=((n=t===null||t===void 0?void 0:t.browserAgentOptions)===null||n===void 0?void 0:n.window)||window;if(i.vuplex&&i._vuplexInternal){return}i.vuplex=e;i._vuplexInternal={browserAgent:new r.default(e,t===null||t===void 0?void 0:t.browserAgentOptions)};if(t===null||t===void 0?void 0:t.optionalComponents){Object.assign(i._vuplexInternal,t===null||t===void 0?void 0:t.optionalComponents)}i.dispatchEvent(new Event(\"vuplexready\"))}e(\"default\",i);return{setters:[function(e){r=e}],execute:function(){}}});System.register(\"IFramePostMessageDomain\",[],function(e,t){\"use strict\";var n;var i=t&&t.id;return{setters:[],execute:function(){(function(e){e[\"IFrameBridgeDownstream\"]=\"vuplex.iframeBridgeDownstream\";e[\"IFrameBridgeUpstream\"]=\"vuplex.iframeBridgeUpstream\"})(n||(n={}));e(\"default\",n)}}});System.register(\"optional/KeyboardInputManager\",[\"isTextInputOrTextarea\",\"IFramePostMessageDomain\",\"focusedElementIsEditable\"],function(e,t){\"use strict\";var s,i,f,r,n;var o=t&&t.id;return{setters:[function(e){s=e},function(e){i=e},function(e){f=e}],execute:function(){r=\"vuplex.webview.sendKey\";n=function(){function e(e){var n=this;this._textInputEventsEnabled=false;this._handleIFrameMessage=function(e){if(!e.data){return}var t=e.data.message;if(e.data.domain===i.default.IFrameBridgeDownstream&&t.type===r){n.sendKey(t.input)}};this._window=(e===null||e===void 0?void 0:e.window)||window;this._textInputEventsEnabled=!!(e===null||e===void 0?void 0:e.enableTextInputEvents);this._window.addEventListener(\"message\",this._handleIFrameMessage)}e.prototype.sendKey=function(e){if(this._document.activeElement instanceof this._window.HTMLIFrameElement){this._document.activeElement.contentWindow.postMessage({domain:i.default.IFrameBridgeDownstream,message:{type:r,input:e}},\"*\");return}if(e===\"Backspace\"){e=\"\\b\"}else if(e===\"Enter\"){e=\"\\n\"}var t=Array.from(e).length;if(t===1){this._dispatchCharacter(e);return}if(f.default(this._window)&&(e===\"ArrowLeft\"||e===\"ArrowRight\")){this._dispatchCharacter(e);return}switch(e){case\"ArrowUp\":this._window.scrollBy(0,-50);break;case\"ArrowDown\":this._window.scrollBy(0,50);break;case\"ArrowLeft\":this._window.scrollBy(-50,0);break;case\"ArrowRight\":this._window.scrollBy(50,0);break}};Object.defineProperty(e.prototype,\"_document\",{get:function(){return this._window.document},enumerable:false,configurable:true});e.prototype._dispatchCharacter=function(e){if(e===\"\\n\"&&this._document.activeElement instanceof this._window.HTMLInputElement){var t=this._getFocusedForm();if(t){t.submit()}else{this._dispatchKeyPressEvents(this._document.activeElement,\"\\r\")}return}if(this._document.activeElement){this._dispatchKeyPressEvents(this._document.activeElement,e)}var n=this._document.activeElement;if(!f.default(this._window)){return}var i=this._getSelection(n),r=i.selectionStart,o=i.selectionEnd;var s=this._getTextValue(n);if(e===\"\\b\"){var a=r===o&&r===0;if(a){return}var u=r!==o;if(u){var c=this._spliceString(s,r,o-r,\"\");this._setTextValue(n,c);this._setSelection(n,r,r)}else{var c=this._spliceString(s,r-1,1,\"\");this._setTextValue(n,c);var l=r-1;this._setSelection(n,l,l)}}else if(e===\"ArrowLeft\"){if(r===o){var d=Math.max(r-1,0);this._setSelection(n,d,d)}else{this._setSelection(n,r,r)}}else if(e===\"ArrowRight\"){if(r===o){var d=Math.min(o+1,s.length);this._setSelection(n,d,d)}else{this._setSelection(n,o,o)}}else{var c=this._spliceString(s,r,o-r,e);this._setTextValue(n,c);var l=r+1;this._setSelection(n,l,l)}};e.prototype._dispatchKeyboardEvent=function(e,t,n){var i=n.charCodeAt(0);var r=new KeyboardEvent(t,{key:n,keyCode:i,bubbles:true,cancelable:true});Object.defineProperty(r,\"keyCode\",{value:i,writable:false});e.dispatchEvent(r)};e.prototype._dispatchKeyPressEvents=function(e,t){this._dispatchKeyboardEvent(e,\"keydown\",t);this._dispatchKeyboardEvent(e,\"keypress\",t);if(this._textInputEventsEnabled){var n=this._document.createEvent(\"TextEvent\");n.initTextEvent(\"textInput\",true,true,this._window,t,0,\"en-US\");e.dispatchEvent(n)}this._dispatchKeyboardEvent(e,\"keyup\",t)};e.prototype._getFocusedForm=function(){var e=this._document.activeElement||null;while(e){if(e instanceof this._window.HTMLFormElement){return e}e=e.parentElement}return null};e.prototype._getSelection=function(e){if(s.default(e,this._window)){return{selectionStart:e.selectionStart||0,selectionEnd:e.selectionEnd||0}}var t=this._window.getSelection();if(t&&t.rangeCount){var n=t.getRangeAt(0);if(n.commonAncestorContainer.parentNode==e){return{selectionStart:n.startOffset,selectionEnd:n.endOffset}}}return{selectionStart:0,selectionEnd:0}};e.prototype._getTextValue=function(e){if(s.default(e,this._window)){return e.value}return e.innerText||\"\"};e.prototype._setSelection=function(e,t,n){if(s.default(e,this._window)){e.setSelectionRange(t,n);return}var i=this._document.createRange();var r=this._window.getSelection();var o=e.childNodes[0];i.setStart(o,t);i.setStart(o,n);if(r){r.removeAllRanges();r.addRange(i)}};e.prototype._setTextValue=function(e,t){if(e instanceof this._window.HTMLInputElement){Object.getOwnPropertyDescriptor(this._window.HTMLInputElement.prototype,\"value\").set.call(e,t)}else if(e instanceof this._window.HTMLTextAreaElement){Object.getOwnPropertyDescriptor(this._window.HTMLTextAreaElement.prototype,\"value\").set.call(e,t)}else{e.innerText=t}e.dispatchEvent(new Event(\"input\",{bubbles:true}))};e.prototype._spliceString=function(e,t,n,i){return e.slice(0,t)+i+e.slice(t+Math.abs(n))};return e}();e(\"default\",n)}}});System.register(\"utils/arrayFrom\",[],function(e,t){\"use strict\";var n=t&&t.id;function i(e){var t=[];for(var n=0;n<e.length;n++){t.push(e[n])}return t}e(\"default\",i);return{setters:[],execute:function(){}}});System.register(\"optional/SelectElementManager\",[\"utils/arrayFrom\"],function(e,t){\"use strict\";var _,o,y,n;var i=t&&t.id;function b(e,t,n,i,r){var o=document.createElement(\"vuplex-dropdown-option\");o.innerText=e.innerText;Object.assign(o.style,n);o.onclick=function(){t.value=e.value;t.dispatchEvent(new Event(\"input\",{bubbles:true}));t.dispatchEvent(new Event(\"change\",{bubbles:true}))};if(r){o.setAttribute(\"selected\",\"true\");var s=function(){o.removeAttribute(\"selected\");i.removeEventListener(\"mousemove\",s)};i.addEventListener(\"mousemove\",s)}return o}function s(w){return __awaiter(this,void 0,void 0,function(){function t(){if(document.body.contains(r)){document.body.removeChild(r)}i.removeEventListener(\"change\",t);i.blur()}var i,n,r,o,s,a,u,c,l,d,f,p,v,h,g,m;return __generator(this,function(e){switch(e.label){case 0:i=w.target;n=i.style.display;i.style.display=\"none\";return[4,new Promise(function(e){return setTimeout(e,10)})];case 1:e.sent();i.style.display=n;r=document.createElement(\"vuplex-dropdown-container\");Object.assign(r.style,{position:\"fixed\",top:0,right:0,bottom:0,left:0,zIndex:2147483648});document.body.appendChild(r);o=document.createElement(\"style\");o.innerText=\"\\n    vuplex-dropdown {\\n      position: absolute;\\n      background-color: white;\\n      display: block;\\n      box-shadow: 0 4px 10px rgba(0, 0, 0, .2);\\n      border: 1px solid #bcbcbc;\\n      z-index: 2147483648; /* max value */\\n      max-height: \"+y+\"px;\\n      overflow: scroll;\\n      text-align: left;\\n    }\\n\\n    vuplex-dropdown-option {\\n      display: block;\\n      padding: 6px 10px;\\n      color: #1e1e1e;\\n      cursor: default;\\n    }\\n\\n    vuplex-dropdown-option:hover {\\n      background-color: #1275ff;\\n      color: white;\\n    }\\n\\n    vuplex-dropdown-option[selected] {\\n      background-color: #1275ff;\\n      color: white;\\n    }\\n  \";r.appendChild(o);r.onclick=t;i.addEventListener(\"change\",t);r.onmousedown=function(e){return e.stopPropagation()};r.onmouseup=function(e){return e.stopPropagation()};s=document.createElement(\"vuplex-dropdown\");a=i.getBoundingClientRect();u=navigator.userAgent.indexOf(\"Firefox\")===-1?0:1;s.style.left=a.left-u+\"px\";s.style.width=a.width+\"px\";s.style.top=a.top+a.height+\"px\";r.appendChild(s);c=window.getComputedStyle(i);l=c.font,d=c.fontSize,f=c.fontWeight;p=_.default(i.querySelectorAll(\"option\"));v=p.find(function(e){return e.value===i.value});h={font:l,fontSize:d,fontWeight:f};p.forEach(function(e){var t=e===v;var n=b(e,i,h,s,t);s.appendChild(n);if(t){g=n}});r.addEventListener(\"wheel\",function(e){var t=e.target===s||s.contains(e.target);if(!t){e.preventDefault()}});m=s.getBoundingClientRect().height;if(m>y&&g.offsetTop>y){s.scrollTo(0,g.offsetTop)}return[2]}})})}return{setters:[function(e){_=e}],execute:function(){o=\"vuplex\";y=300;n=function(){function e(){setInterval(this._checkIfSelectElementsWereAddedOrRemoved.bind(this),250)}e.prototype._checkIfSelectElementsWereAddedOrRemoved=function(){var e=document.querySelectorAll(\"select:not([multiple]):not([disabled])\");var t=_.default(e);for(var n=0,i=t;n<i.length;n++){var r=i[n];if(!r.getAttributeNS(o,\"managed\")){r.setAttributeNS(o,\"managed\",\"true\");r.addEventListener(\"click\",s)}}};return e}();e(\"default\",n)}}});System.register(\"optional/ViewportMetaTagManager\",[],function(e,t){\"use strict\";var n;var i=t&&t.id;return{setters:[],execute:function(){n=function(){function e(e,t){var i=this;if(t===void 0){t=false}this.overrideViewportMetaTag=function(){var e=document.querySelector(\"meta[name=viewport]\");var t=!!e;if(!e){e=document.createElement(\"meta\");e.setAttribute(\"name\",\"viewport\")}var n=i._allowZoom?\"\":\", minimum-scale=1.0, maximum-scale=1.0, user-scalable=0\";e.setAttribute(\"content\",\"viewport-fit=cover, width=device-width, initial-scale=1.0\"+n);if(!t){document.head.appendChild(e)}};this._allowZoom=t;if(e){if(document.readyState===\"loading\"){document.addEventListener(\"DOMContentLoaded\",this.overrideViewportMetaTag)}else{this.overrideViewportMetaTag()}}}return e}();e(\"default\",n)}}});System.register(\"android/enableInputTypeWorkaround\",[],function(e,t){\"use strict\";var n=t&&t.id;function i(){setInterval(r,200)}e(\"default\",i);function r(){var e=document.activeElement;if(e instanceof HTMLInputElement&&(e.type===\"email\"||e.type===\"number\")){e.type=\"text\"}}return{setters:[],execute:function(){}}});System.register(\"android/enableAnchorTargetAttributeRemoval\",[],function(e,t){\"use strict\";var n=t&&t.id;function i(){setInterval(r,500)}e(\"default\",i);function r(){var e=document.querySelectorAll(\"a[target=_blank]\");e.forEach(function(e){return e.removeAttribute(\"target\")})}return{setters:[],execute:function(){}}});System.register(\"optional/FocusManager\",[],function(e,t){\"use strict\";var n;var i=t&&t.id;return{setters:[],execute:function(){n=function(){function e(e){if(e===void 0){e=window}this._activeElementDuringLastBlur=null;this._window=e}e.prototype.setFocused=function(e){if(e){var t=this._activeElementDuringLastBlur||this._document.activeElement;if(t instanceof this._window.HTMLElement){t.focus();this._activeElementDuringLastBlur=null}return}var n=this._document.activeElement;this._activeElementDuringLastBlur=n;if(n instanceof this._window.HTMLElement){n.blur()}};Object.defineProperty(e.prototype,\"_document\",{get:function(){return this._window.document},enumerable:false,configurable:true});return e}();e(\"default\",n)}}});System.register(\"android/index\",[\"android/AndroidBridge\",\"initBrowserAgent\",\"optional/KeyboardInputManager\",\"optional/SelectElementManager\",\"optional/ViewportMetaTagManager\",\"android/enableInputTypeWorkaround\",\"android/enableAnchorTargetAttributeRemoval\",\"optional/FocusManager\"],function(e,t){\"use strict\";var n,i,r,o,s,a,u,c;var l=t&&t.id;return{setters:[function(e){n=e},function(e){i=e},function(e){r=e},function(e){o=e},function(e){s=e},function(e){a=e},function(e){u=e},function(e){c=e}],execute:function(){window.__initVuplex=function(e){var t=new n.default;i.default(t,{browserAgentOptions:e,optionalComponents:{focusManager:new c.default,keyboardInputManager:new r.default,selectElementManager:(e===null||e===void 0?void 0:e.enableSelectElementManager)?new o.default:undefined,viewportMetaTagManager:new s.default(!!(e===null||e===void 0?void 0:e.overrideViewportMetaTag))}});if(e===null||e===void 0?void 0:e.enableInputTypeWorkaround){a.default()}if(e===null||e===void 0?void 0:e.removeAnchorTargetAttributes){u.default()}}}}});System.require(\"android/index\");";
        objArr[1] = q() ? "true" : "false";
        objArr[2] = this.j ? "true" : "false";
        objArr[3] = I ? "true" : "false";
        objArr[4] = p() ? "true" : "false";
        objArr[5] = J ? "true" : "false";
        this.a = String.format("%s;window.__initVuplex({ overrideViewportMetaTag: %s, enableFocusedInputFieldEvents: %s, enableInputTypeWorkaround: %s, enableSelectElementManager: %s, removeAnchorTargetAttributes: %s });", objArr);
    }

    private class g extends android.webkit.WebView {
        public g(WebView webView, Context context) {
            super(context);
        }

        public void a(Canvas canvas) {
            super.onDraw(canvas);
        }
    }

    private class f extends WebChromeClient {
        private f() {
        }

        /* synthetic */ f(WebView webView, a aVar) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(android.webkit.WebView webView) {
            WebView.this.e("HandleCloseRequested");
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            try {
                if (!WebView.this.d) {
                    return false;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "vuplex.webview.consoleMessageLogged");
                jSONObject.put("message", consoleMessage.message());
                jSONObject.put(FirebaseAnalytics.Param.LEVEL, WebView.this.a(consoleMessage.messageLevel()));
                String strSourceId = consoleMessage.sourceId();
                if (strSourceId.length() > 0) {
                    jSONObject.put("source", strSourceId);
                }
                jSONObject.put("line", consoleMessage.lineNumber());
                WebView.this.a(jSONObject.toString());
                return false;
            } catch (JSONException e2) {
                Log.e(WebView.TAG, "An unexpected error occurred while handling onConsoleMessage: " + e2);
                return false;
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(android.webkit.WebView webView, boolean z, boolean z2, Message message) {
            int i = e.b[WebView.this.x.ordinal()];
            if (i == 1) {
                Message messageObtainMessage = webView.getHandler().obtainMessage();
                webView.requestFocusNodeHref(messageObtainMessage);
                String string = messageObtainMessage.getData().getString(ImagesContract.URL);
                if (string == null) {
                    string = "";
                }
                WebView.this.w.callback(string, message);
                return true;
            }
            if (i != 2) {
                Log.e(WebView.TAG, String.format("Unexpected popup mode: %s", WebView.this.x));
                return false;
            }
            android.webkit.WebView webView2 = new android.webkit.WebView(WebView.f());
            webView2.setWebViewClient(new a(webView2));
            ((android.webkit.WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }

        class a extends WebViewClient {
            final /* synthetic */ android.webkit.WebView a;

            a(android.webkit.WebView webView) {
                this.a = webView;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
                WebView.this.w.callback(str, null);
                this.a.destroy();
                return true;
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            callback.invoke(str, WebView.R, false);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
            if (WebView.this.B == null) {
                return false;
            }
            WebView.this.B.callback(str2, new b(this, jsResult));
            return true;
        }

        class b implements BooleanCallback {
            final /* synthetic */ JsResult a;

            b(f fVar, JsResult jsResult) {
                this.a = jsResult;
            }

            @Override // com.vuplex.webview.BooleanCallback
            public void callback(boolean z) {
                this.a.confirm();
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsBeforeUnload(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
            if (WebView.this.m()) {
                return false;
            }
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
            if (WebView.this.C == null) {
                return false;
            }
            WebView.this.C.callback(str2, new c(this, jsResult));
            return true;
        }

        class c implements BooleanCallback {
            final /* synthetic */ JsResult a;

            c(f fVar, JsResult jsResult) {
                this.a = jsResult;
            }

            @Override // com.vuplex.webview.BooleanCallback
            public void callback(boolean z) {
                if (z) {
                    this.a.confirm();
                } else {
                    this.a.cancel();
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            ArrayList arrayList = new ArrayList();
            for (String str : permissionRequest.getResources()) {
                if ((str != "android.webkit.resource.AUDIO_CAPTURE" && str != "android.webkit.resource.VIDEO_CAPTURE") || !WebView.L) {
                    if (str == "android.webkit.resource.PROTECTED_MEDIA_ID" && WebView.Q) {
                        arrayList.add(str);
                    }
                } else {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                permissionRequest.grant((String[]) arrayList.toArray(new String[0]));
            } else {
                permissionRequest.deny();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(android.webkit.WebView webView, int i) {
            if (WebView.this.s) {
                WebView webView2 = WebView.this;
                webView2.b("HandleLoadProgressUpdate", webView2.r.format(((double) i) / 100.0d));
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(android.webkit.WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return a(valueCallback, fileChooserParams) || b(valueCallback, fileChooserParams);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Uri[] a(Uri[] uriArr) {
            ArrayList arrayList = new ArrayList();
            for (Uri uri : uriArr) {
                try {
                    InputStream inputStreamOpenInputStream = UnityPlayer.currentActivity.getContentResolver().openInputStream(uri);
                    File fileA = a(uri);
                    a(inputStreamOpenInputStream, fileA);
                    arrayList.add(Uri.fromFile(fileA));
                } catch (IOException e2) {
                    Log.e(WebView.TAG, "IOException while trying to open the file from the file picker: " + e2);
                }
            }
            return (Uri[]) arrayList.toArray(new Uri[0]);
        }

        private File a(Uri uri) {
            String str;
            String str2;
            Cursor cursorQuery = UnityPlayer.currentActivity.getContentResolver().query(uri, null, null, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                str = null;
                str2 = null;
            } else {
                String[] strArrSplit = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name")).split("\\.", 2);
                str2 = strArrSplit[0];
                if (strArrSplit.length > 1) {
                    str = "." + strArrSplit[1];
                } else {
                    str = null;
                }
                cursorQuery.close();
            }
            if (str2 == null) {
                str2 = "tempfile";
            }
            return File.createTempFile(str2, str, null);
        }

        private boolean a(ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (WebView.this.h == null) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("AcceptFilters", new JSONArray((Collection) Arrays.asList(fileChooserParams.getAcceptTypes())));
                d dVar = new d(this, valueCallback);
                e eVar = new e(this, valueCallback);
                jSONObject.put("MultipleAllowed", fileChooserParams.getMode() == 1);
                WebView.this.h.callback(jSONObject.toString(), dVar, eVar);
                return true;
            } catch (JSONException e2) {
                Log.e(WebView.TAG, "An exception occurred while emitting the FileSelectionRequested event.", e2);
                valueCallback.onReceiveValue(null);
                return false;
            }
        }

        class d implements Callback<String[]> {
            final /* synthetic */ ValueCallback a;

            d(f fVar, ValueCallback valueCallback) {
                this.a = valueCallback;
            }

            @Override // com.vuplex.webview.Callback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void callback(String[] strArr) {
                Uri[] uriArr = new Uri[strArr.length];
                for (int i = 0; i < strArr.length; i++) {
                    uriArr[i] = Uri.fromFile(new File(strArr[i]));
                }
                this.a.onReceiveValue(uriArr);
            }
        }

        class e implements BooleanCallback {
            final /* synthetic */ ValueCallback a;

            e(f fVar, ValueCallback valueCallback) {
                this.a = valueCallback;
            }

            @Override // com.vuplex.webview.BooleanCallback
            public void callback(boolean z) {
                this.a.onReceiveValue(null);
            }
        }

        private boolean b(ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (!WebView.this.p) {
                return false;
            }
            if (WebView.this.o != null) {
                WebView.this.o.onReceiveValue(null);
            }
            WebView.this.o = valueCallback;
            Intent intentCreateIntent = fileChooserParams.createIntent();
            String[] acceptTypes = fileChooserParams.getAcceptTypes();
            if (acceptTypes.length > 1) {
                intentCreateIntent.setType("*/*");
                intentCreateIntent.putExtra("android.intent.extra.MIME_TYPES", acceptTypes);
            }
            HelperActivity.intentToStart = intentCreateIntent;
            HelperActivity.resultCallback = new C0038f();
            try {
                UnityPlayer.currentActivity.startActivityForResult(new Intent(WebView.f(), (Class<?>) HelperActivity.class), 0);
                return true;
            } catch (ActivityNotFoundException e2) {
                Log.e(WebView.TAG, "An unexpected error occurred while launching the file picker activity: " + e2);
                valueCallback.onReceiveValue(null);
                return false;
            }
        }

        /* JADX INFO: renamed from: com.vuplex.webview.WebView$f$f, reason: collision with other inner class name */
        class C0038f implements com.vuplex.webview.a<Integer, Intent> {
            C0038f() {
            }

            @Override // com.vuplex.webview.a
            public void a(Integer num, Intent intent) {
                if (WebView.this.o != null) {
                    Uri[] result = WebChromeClient.FileChooserParams.parseResult(num.intValue(), intent);
                    if (result == null) {
                        WebView.this.o.onReceiveValue(null);
                    } else {
                        WebView.this.o.onReceiveValue(f.this.a(result));
                    }
                }
                WebView.this.o = null;
            }
        }

        private void a(InputStream inputStream, File file) throws IOException {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            inputStream.close();
                            return;
                        }
                        inputStream.close();
                        throw th;
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                inputStream.close();
                throw th3;
            }
        }
    }

    static /* synthetic */ class e {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[i.values().length];
            b = iArr;
            try {
                iArr[i.LOAD_IN_NEW_WEBVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[i.NOTIFY_WITHOUT_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ConsoleMessage.MessageLevel.values().length];
            a = iArr2;
            try {
                iArr2[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConsoleMessage.MessageLevel.TIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private class h extends f {
        private View b;

        private h(WebView webView) {
            super(webView, null);
        }

        /* synthetic */ h(WebView webView, a aVar) {
            this(webView);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            View view = this.b;
            if (view == null) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.b);
            }
            this.b = null;
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            this.b = view;
            WebView.g().addView(view);
            view.bringToFront();
        }
    }

    private class k extends WebViewClient {
        private k() {
        }

        /* synthetic */ k(WebView webView, a aVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(android.webkit.WebView webView, String str, Bitmap bitmap) {
            try {
                WebView.this.u = false;
                if (str.startsWith("about:blank#")) {
                    return;
                }
                WebView.this.b(str);
                WebView.this.s = true;
                WebView.this.d();
            } catch (Exception e) {
                Log.e(WebView.TAG, "An exception occurred during page start", e);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(android.webkit.WebView webView, String str) {
            try {
                boolean z = WebView.this.s;
                WebView.this.s = false;
                if (WebView.this.n && !str.startsWith("about:blank#")) {
                    WebView.this.n = false;
                    WebView.this.F.clearHistory();
                }
                if (WebView.this.d(str)) {
                    return;
                }
                if (!WebView.this.b()) {
                    WebView webView2 = WebView.this;
                    webView2.c(webView2.a);
                }
                if (WebView.this.u) {
                    WebView.this.c();
                } else if (z) {
                    WebView.this.e("HandleLoadFinished");
                }
            } catch (Exception e) {
                Log.e(WebView.TAG, "An exception occurred while reading the JavaScript file.", e);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceRequest.isForMainFrame()) {
                Log.e(WebView.TAG, String.format("Page load failed with error code: %s, description: %s", WebView.this.a(webResourceError.getErrorCode()), webResourceError.getDescription().toString()));
                WebView.this.u = true;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (webResourceRequest.isForMainFrame()) {
                Log.e(WebView.TAG, String.format("Server responded with HTTP status: %d", Integer.valueOf(webResourceResponse.getStatusCode())));
                WebView.this.u = true;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(android.webkit.WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (WebView.S) {
                sslErrorHandler.proceed();
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(android.webkit.WebView webView, float f, float f2) {
            WebView.this.z = f2;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
            if ((str.startsWith("http:") || str.startsWith("https:") || str.startsWith("data:") || str.startsWith("file:") || str.startsWith("about:")) ? false : true) {
                if (WebView.N) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    try {
                        WebView.f().startActivity(intent);
                        return true;
                    } catch (ActivityNotFoundException unused) {
                        Log.w(WebView.TAG, "No activity not found for URL with custom URI scheme: " + str);
                    }
                }
                WebView.this.b(str);
                WebView.this.d();
                WebView.this.c();
                return true;
            }
            if (WebView.this.z != 1.0f && WebView.this.A) {
                WebView.this.setInitialScale(1.0f);
            }
            WebView webView2 = WebView.this;
            if (webView2.e) {
                webView2.E = str;
                WebView webView3 = WebView.this;
                webView3.e = false;
                webView3.h();
                return true;
            }
            if (!str.startsWith("file:") && !str.startsWith("jar:") && !str.endsWith(".pdf")) {
                return false;
            }
            WebView.this.loadUrl(str);
            return true;
        }
    }

    private class l extends k {
        private l() {
            super(WebView.this, null);
        }

        /* synthetic */ l(WebView webView, a aVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(android.webkit.WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.e(WebView.TAG, String.format("The browser render process is gone because %s. For more information, visit https://developer.vuplex.com/webview/AndroidWebView#RenderProcessGone .", renderProcessGoneDetail.didCrash() ? "it crashed" : "the OS terminated it"));
            WebView.this.e("HandleRenderProcessGone");
            return true;
        }
    }
}
