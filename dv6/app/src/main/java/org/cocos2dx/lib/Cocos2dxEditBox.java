package org.cocos2dx.lib;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class Cocos2dxEditBox {
    private static final int DARK_GREEN = Color.parseColor("#1fa014");
    private static final int DARK_GREEN_PRESS = Color.parseColor("#008e26");
    private static Cocos2dxEditBox sThis = null;
    private Cocos2dxActivity mActivity;
    private RelativeLayout.LayoutParams mButtonParams;
    private g mEditText = null;
    private Button mButton = null;
    private String mButtonTitle = null;
    private boolean mConfirmHold = true;
    private RelativeLayout mButtonLayout = null;
    private int mEditTextID = 1;
    private int mButtonLayoutID = 2;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Cocos2dxEditBox cocos2dxEditBox = Cocos2dxEditBox.this;
            cocos2dxEditBox.onKeyboardConfirm(cocos2dxEditBox.mEditText.getText().toString());
            if (Cocos2dxEditBox.this.mConfirmHold) {
                return;
            }
            Cocos2dxEditBox.this.hide();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f3346i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f3347j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f3348k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f3349l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f3350m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f3351n;

        b(String str, int i2, boolean z2, boolean z3, String str2, String str3) {
            this.f3346i = str;
            this.f3347j = i2;
            this.f3348k = z2;
            this.f3349l = z3;
            this.f3350m = str2;
            this.f3351n = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxEditBox.sThis.show(this.f3346i, this.f3347j, this.f3348k, this.f3349l, this.f3350m, this.f3351n);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxEditBox.sThis.hide();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f3352i;

        d(String str) {
            this.f3352i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxEditBox.onKeyboardInputNative(this.f3352i);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f3354i;

        e(String str) {
            this.f3354i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxEditBox.onKeyboardCompleteNative(this.f3354i);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f3356i;

        f(String str) {
            this.f3356i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxEditBox.onKeyboardConfirmNative(this.f3356i);
        }
    }

    class g extends EditText {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextWatcher f3360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Paint f3361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f3363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f3364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f3365h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3366i;

        class a implements TextWatcher {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Cocos2dxEditBox f3368a;

            a(Cocos2dxEditBox cocos2dxEditBox) {
                this.f3368a = cocos2dxEditBox;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                Cocos2dxEditBox.this.onKeyboardInput(editable.toString());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        }

        class b implements TextView.OnEditorActionListener {
            b() {
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                if (g.this.f3359b) {
                    return false;
                }
                Cocos2dxEditBox.this.hide();
                return false;
            }
        }

        class c implements ViewTreeObserver.OnGlobalLayoutListener {
            c() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect rect = new Rect();
                g.this.getWindowVisibleDisplayFrame(rect);
                if (g.this.getRootView().getHeight() - (rect.bottom - rect.top) > g.this.f3365h / 4) {
                    if (!g.this.f3364g) {
                        g.this.f3364g = true;
                    }
                } else if (g.this.f3364g) {
                    g.this.f3364g = false;
                    Cocos2dxEditBox.this.hide();
                }
                if (g.this.f3366i != 0 || rect.bottom == g.this.getRootView().getHeight()) {
                    return;
                }
                g.this.m(rect.bottom);
            }
        }

        public g(Cocos2dxActivity cocos2dxActivity) {
            super(cocos2dxActivity);
            this.f3358a = "Cocos2dxEditBox";
            this.f3359b = false;
            this.f3360c = null;
            this.f3362e = Cocos2dxEditBox.DARK_GREEN;
            this.f3363f = 2.0f;
            this.f3364g = false;
            this.f3366i = 0;
            setBackground(null);
            setTextColor(-16777216);
            this.f3365h = ((WindowManager) cocos2dxActivity.getSystemService("window")).getDefaultDisplay().getHeight();
            Paint paint = new Paint();
            this.f3361d = paint;
            paint.setStrokeWidth(this.f3363f);
            this.f3361d.setStyle(Paint.Style.FILL);
            this.f3361d.setColor(this.f3362e);
            this.f3360c = new a(Cocos2dxEditBox.this);
            i();
        }

        private void g() {
            setOnEditorActionListener(new b());
            addTextChangedListener(this.f3360c);
        }

        private void i() {
            getViewTreeObserver().addOnGlobalLayoutListener(new c());
        }

        private void j() {
            setOnEditorActionListener(null);
            removeTextChangedListener(this.f3360c);
        }

        private void k(String str) {
            if (str.contentEquals("done")) {
                setImeOptions(268435462);
                Cocos2dxEditBox cocos2dxEditBox = Cocos2dxEditBox.this;
                cocos2dxEditBox.mButtonTitle = cocos2dxEditBox.mActivity.getResources().getString(R.string.done);
                return;
            }
            if (str.contentEquals("next")) {
                setImeOptions(268435461);
                Cocos2dxEditBox cocos2dxEditBox2 = Cocos2dxEditBox.this;
                cocos2dxEditBox2.mButtonTitle = cocos2dxEditBox2.mActivity.getResources().getString(R.string.next);
                return;
            }
            if (str.contentEquals("search")) {
                setImeOptions(268435459);
                Cocos2dxEditBox cocos2dxEditBox3 = Cocos2dxEditBox.this;
                cocos2dxEditBox3.mButtonTitle = cocos2dxEditBox3.mActivity.getResources().getString(R.string.search);
                return;
            }
            if (str.contentEquals("go")) {
                setImeOptions(268435458);
                Cocos2dxEditBox cocos2dxEditBox4 = Cocos2dxEditBox.this;
                cocos2dxEditBox4.mButtonTitle = cocos2dxEditBox4.mActivity.getResources().getString(R.string.go);
            } else if (str.contentEquals("send")) {
                setImeOptions(268435460);
                Cocos2dxEditBox cocos2dxEditBox5 = Cocos2dxEditBox.this;
                cocos2dxEditBox5.mButtonTitle = cocos2dxEditBox5.mActivity.getResources().getString(R.string.send);
            } else {
                Cocos2dxEditBox.this.mButtonTitle = null;
                Log.e("Cocos2dxEditBox", "unknown confirm type " + str);
            }
        }

        private void l(String str, boolean z2) {
            if (str.contentEquals("text")) {
                if (z2) {
                    setInputType(131073);
                    return;
                } else {
                    setInputType(1);
                    return;
                }
            }
            if (str.contentEquals("email")) {
                setInputType(32);
                return;
            }
            if (str.contentEquals("number")) {
                setInputType(12290);
                return;
            }
            if (str.contentEquals("phone")) {
                setInputType(3);
                return;
            }
            if (str.contentEquals("password")) {
                setInputType(129);
                return;
            }
            Log.e("Cocos2dxEditBox", "unknown input type " + str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(int i2) {
            this.f3366i = i2;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) Cocos2dxEditBox.this.mEditText.getLayoutParams();
            layoutParams.topMargin = this.f3366i - getHeight();
            setLayoutParams(layoutParams);
            requestLayout();
        }

        public void h() {
            Cocos2dxEditBox.this.mEditText.setVisibility(4);
            j();
        }

        public void n(String str, int i2, boolean z2, boolean z3, String str2, String str3) {
            this.f3359b = z2;
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i2)});
            setText(str);
            if (getText().length() >= str.length()) {
                setSelection(str.length());
            } else {
                setSelection(getText().length());
            }
            k(str2);
            l(str3, this.f3359b);
            setVisibility(0);
            requestFocus();
            g();
        }

        @Override // android.widget.TextView, android.view.View
        protected void onDraw(Canvas canvas) {
            int paddingBottom = getPaddingBottom() / 2;
            canvas.drawLine(getScrollX(), (getHeight() - paddingBottom) - this.f3363f, getScrollX() + getWidth(), (getHeight() - paddingBottom) - this.f3363f, this.f3361d);
            super.onDraw(canvas);
        }
    }

    public Cocos2dxEditBox(Cocos2dxActivity cocos2dxActivity, FrameLayout frameLayout) {
        sThis = this;
        this.mActivity = cocos2dxActivity;
        addItems(cocos2dxActivity, frameLayout);
    }

    private void addButton(Cocos2dxActivity cocos2dxActivity, RelativeLayout relativeLayout) {
        this.mButton = new Button(cocos2dxActivity);
        this.mButtonParams = new RelativeLayout.LayoutParams(-2, -2);
        this.mButton.setTextColor(-1);
        this.mButton.setBackground(getRoundRectShape());
        RelativeLayout relativeLayout2 = new RelativeLayout(Cocos2dxHelper.getActivity());
        this.mButtonLayout = relativeLayout2;
        relativeLayout2.setVisibility(4);
        this.mButtonLayout.setBackgroundColor(-1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(8, this.mEditTextID);
        layoutParams.addRule(6, this.mEditTextID);
        this.mButtonLayout.addView(this.mButton, this.mButtonParams);
        this.mButtonLayout.setId(this.mButtonLayoutID);
        relativeLayout.addView(this.mButtonLayout, layoutParams);
        this.mButton.setOnClickListener(new a());
    }

    private void addEditText(Cocos2dxActivity cocos2dxActivity, RelativeLayout relativeLayout) {
        g gVar = new g(cocos2dxActivity);
        this.mEditText = gVar;
        gVar.setVisibility(4);
        this.mEditText.setBackgroundColor(-1);
        this.mEditText.setId(this.mEditTextID);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(0, this.mButtonLayoutID);
        relativeLayout.addView(this.mEditText, layoutParams);
    }

    private void addItems(Cocos2dxActivity cocos2dxActivity, FrameLayout frameLayout) {
        RelativeLayout relativeLayout = new RelativeLayout(cocos2dxActivity);
        addEditText(cocos2dxActivity, relativeLayout);
        addButton(cocos2dxActivity, relativeLayout);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        frameLayout.addView(relativeLayout, layoutParams);
    }

    private void closeKeyboard() {
        ((InputMethodManager) this.mActivity.getSystemService("input_method")).hideSoftInputFromWindow(this.mEditText.getWindowToken(), 0);
        onKeyboardComplete(this.mEditText.getText().toString());
    }

    public static void complete() {
        sThis.hide();
    }

    private Drawable getRoundRectShape() {
        float f2 = 7;
        RoundRectShape roundRectShape = new RoundRectShape(new float[]{f2, f2, f2, f2, f2, f2, f2, f2}, null, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(roundRectShape);
        Paint paint = shapeDrawable.getPaint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        shapeDrawable.getPaint().setColor(DARK_GREEN);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        shapeDrawable2.setShape(roundRectShape);
        shapeDrawable2.getPaint().setStyle(style);
        shapeDrawable2.getPaint().setColor(DARK_GREEN_PRESS);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, shapeDrawable2);
        stateListDrawable.addState(new int[0], shapeDrawable);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hide() {
        Utils.hideVirtualButton();
        this.mEditText.h();
        this.mButtonLayout.setVisibility(4);
        closeKeyboard();
        this.mActivity.getGLSurfaceView().requestFocus();
        this.mActivity.getGLSurfaceView().setStopHandleTouchAndKeyEvents(false);
    }

    private static void hideNative() {
        Cocos2dxEditBox cocos2dxEditBox = sThis;
        if (cocos2dxEditBox != null) {
            cocos2dxEditBox.mActivity.runOnUiThread(new c());
        }
    }

    private void onKeyboardComplete(String str) {
        this.mActivity.getGLSurfaceView().requestFocus();
        this.mActivity.getGLSurfaceView().setStopHandleTouchAndKeyEvents(false);
        this.mActivity.runOnGLThread(new e(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onKeyboardCompleteNative(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public void onKeyboardConfirm(String str) {
        this.mActivity.runOnGLThread(new f(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onKeyboardConfirmNative(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public void onKeyboardInput(String str) {
        this.mActivity.runOnGLThread(new d(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onKeyboardInputNative(String str);

    private void openKeyboard() {
        ((InputMethodManager) this.mActivity.getSystemService("input_method")).showSoftInput(this.mEditText, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show(String str, int i2, boolean z2, boolean z3, String str2, String str3) {
        this.mConfirmHold = z3;
        this.mEditText.n(str, i2, z2, z3, str2, str3);
        int paddingBottom = this.mEditText.getPaddingBottom();
        int paddingTop = this.mEditText.getPaddingTop();
        this.mEditText.setPadding(paddingTop, paddingTop, paddingTop, paddingBottom);
        this.mButton.setText(this.mButtonTitle);
        if (TextUtils.isEmpty(this.mButtonTitle)) {
            this.mButton.setPadding(0, 0, 0, 0);
            this.mButtonParams.setMargins(0, 0, 0, 0);
            this.mButtonLayout.setVisibility(4);
        } else {
            int paddingBottom2 = this.mEditText.getPaddingBottom() / 2;
            this.mButton.setPadding(paddingTop, paddingBottom2, paddingTop, paddingBottom2);
            this.mButtonParams.setMargins(0, paddingBottom2, 2, 0);
            this.mButtonLayout.setVisibility(0);
        }
        this.mActivity.getGLSurfaceView().setStopHandleTouchAndKeyEvents(true);
        openKeyboard();
    }

    private static void showNative(String str, int i2, boolean z2, boolean z3, String str2, String str3) {
        Cocos2dxEditBox cocos2dxEditBox = sThis;
        if (cocos2dxEditBox != null) {
            cocos2dxEditBox.mActivity.runOnUiThread(new b(str, i2, z2, z3, str2, str3));
        }
    }
}
