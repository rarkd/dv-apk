package org.cocos2dx.lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CanvasRenderingContext2DImpl {
    private static final String TAG = "CanvasContext2D";
    private static final int TEXT_ALIGN_CENTER = 1;
    private static final int TEXT_ALIGN_LEFT = 0;
    private static final int TEXT_ALIGN_RIGHT = 2;
    private static final int TEXT_BASELINE_BOTTOM = 2;
    private static final int TEXT_BASELINE_MIDDLE = 1;
    private static final int TEXT_BASELINE_TOP = 0;
    private static float _sApproximatingOblique = -0.25f;
    private static WeakReference<Context> sContext;
    private static HashMap<String, Typeface> sTypefaceCache = new HashMap<>();
    private Bitmap mBitmap;
    private Paint mLinePaint;
    private Path mLinePath;
    private TextPaint mTextPaint;
    private Canvas mCanvas = new Canvas();
    private int mTextAlign = 0;
    private int mTextBaseline = 2;
    private int mFillStyleR = 0;
    private int mFillStyleG = 0;
    private int mFillStyleB = 0;
    private int mFillStyleA = 255;
    private int mStrokeStyleR = 0;
    private int mStrokeStyleG = 0;
    private int mStrokeStyleB = 0;
    private int mStrokeStyleA = 255;
    private String mFontName = "Arial";
    private float mFontSize = 40.0f;
    private float mLineWidth = 0.0f;
    private boolean mIsBoldFont = false;
    private boolean mIsItalicFont = false;
    private boolean mIsObliqueFont = false;
    private boolean mIsSmallCapsFontVariant = false;
    private String mLineCap = "butt";
    private String mLineJoin = "miter";

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3279b;

        b(float f2, float f3) {
            this.f3278a = f2;
            this.f3279b = f3;
        }
    }

    private CanvasRenderingContext2DImpl() {
    }

    private void _fillImageData(byte[] bArr, float f2, float f3, float f4, float f5) {
        Log.d(TAG, "_fillImageData: ");
        int i2 = (int) (f2 * f3);
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 4;
            iArr[i3] = ((bArr[i4 + 3] & 255) << 24) | ((bArr[i4] & 255) << 16) | ((bArr[i4 + 1] & 255) << 8) | (bArr[i4 + 2] & 255);
        }
        int i5 = (int) f2;
        this.mBitmap.setPixels(iArr, 0, i5, (int) f4, (int) f5, i5, (int) f3);
    }

    private void beginPath() {
        if (this.mLinePath == null) {
            this.mLinePath = new Path();
        }
        this.mLinePath.reset();
    }

    private void clearRect(float f2, float f3, float f4, float f5) {
        int i2 = (int) (f4 * f5);
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (int) f4;
        this.mBitmap.setPixels(iArr, 0, i4, (int) f2, (int) f3, i4, (int) f5);
    }

    private static void clearTypefaceCache() {
        sTypefaceCache.clear();
    }

    private void closePath() {
        this.mLinePath.close();
    }

    private a convertDrawPoint(a aVar, String str) {
        a aVar2 = new a(aVar);
        b bVarMeasureTextReturnSize = measureTextReturnSize(str);
        int i2 = this.mTextAlign;
        if (i2 == 1) {
            aVar2.f3275a -= bVarMeasureTextReturnSize.f3278a / 2.0f;
        } else if (i2 == 2) {
            aVar2.f3275a -= bVarMeasureTextReturnSize.f3278a;
        }
        int i3 = this.mTextBaseline;
        if (i3 == 0) {
            aVar2.f3276b += bVarMeasureTextReturnSize.f3279b;
        } else if (i3 == 1) {
            aVar2.f3276b += bVarMeasureTextReturnSize.f3279b / 2.0f;
        }
        return aVar2;
    }

    private void createTextPaintIfNeeded() {
        if (this.mTextPaint == null) {
            this.mTextPaint = newPaint(this.mFontName, (int) this.mFontSize, this.mIsBoldFont, this.mIsItalicFont, this.mIsObliqueFont, this.mIsSmallCapsFontVariant);
        }
    }

    static void destroy() {
        sContext = null;
    }

    private void fill() {
        if (this.mLinePaint == null) {
            this.mLinePaint = new Paint();
        }
        if (this.mLinePath == null) {
            this.mLinePath = new Path();
        }
        this.mLinePaint.setARGB(this.mFillStyleA, this.mFillStyleR, this.mFillStyleG, this.mFillStyleB);
        this.mLinePaint.setStyle(Paint.Style.FILL);
        this.mCanvas.drawPath(this.mLinePath, this.mLinePaint);
        this.mLinePaint.setStrokeWidth(0.0f);
        setStrokeCap(this.mLinePaint);
        setStrokeJoin(this.mLinePaint);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mCanvas.drawPath(this.mLinePath, this.mLinePaint);
        this.mLinePaint.setStrokeWidth(this.mLineWidth);
    }

    private void fillRect(float f2, float f3, float f4, float f5) {
        int i2 = ((this.mFillStyleA & 255) << 24) | ((this.mFillStyleR & 255) << 16) | ((this.mFillStyleG & 255) << 8) | (this.mFillStyleB & 255);
        int i3 = (int) (f4 * f5);
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = i2;
        }
        int i5 = (int) f4;
        this.mBitmap.setPixels(iArr, 0, i5, (int) f2, (int) f3, i5, (int) f5);
    }

    private void fillText(String str, float f2, float f3, float f4) {
        createTextPaintIfNeeded();
        this.mTextPaint.setARGB(this.mFillStyleA, this.mFillStyleR, this.mFillStyleG, this.mFillStyleB);
        this.mTextPaint.setStyle(Paint.Style.FILL);
        scaleX(this.mTextPaint, str, f4);
        a aVarConvertDrawPoint = convertDrawPoint(new a(f2, f3), str);
        this.mCanvas.drawText(str, aVarConvertDrawPoint.f3275a, aVarConvertDrawPoint.f3276b, this.mTextPaint);
    }

    private byte[] getDataRef() {
        Bitmap bitmap = this.mBitmap;
        if (bitmap == null) {
            Log.e(TAG, "getDataRef return null");
            return null;
        }
        byte[] bArr = new byte[bitmap.getWidth() * this.mBitmap.getHeight() * 4];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.nativeOrder());
        this.mBitmap.copyPixelsToBuffer(byteBufferWrap);
        return bArr;
    }

    static void init(Context context) {
        sContext = new WeakReference<>(context);
    }

    private void lineTo(float f2, float f3) {
        this.mLinePath.lineTo(f2, f3);
    }

    private static void loadTypeface(String str, String str2) {
        Typeface typefaceCreateFromAsset;
        if (sTypefaceCache.containsKey(str)) {
            return;
        }
        try {
            if (str2.startsWith("/")) {
                typefaceCreateFromAsset = Typeface.createFromFile(str2);
            } else if (sContext.get() != null) {
                if (str2.startsWith("@assets/")) {
                    str2 = str2.substring(8);
                }
                typefaceCreateFromAsset = Typeface.createFromAsset(sContext.get().getAssets(), str2);
            } else {
                typefaceCreateFromAsset = null;
            }
            if (typefaceCreateFromAsset != null) {
                sTypefaceCache.put(str, typefaceCreateFromAsset);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private float measureText(String str) {
        createTextPaintIfNeeded();
        return this.mTextPaint.measureText(str);
    }

    private b measureTextReturnSize(String str) {
        createTextPaintIfNeeded();
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        return new b(measureText(str), fontMetrics.descent - fontMetrics.ascent);
    }

    private void moveTo(float f2, float f3) {
        this.mLinePath.moveTo(f2, f3);
    }

    private static TextPaint newPaint(String str, int i2, boolean z2, boolean z3, boolean z4, boolean z5) {
        String str2;
        int i3;
        Typeface typefaceCreate;
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(i2);
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        if (z2) {
            str2 = str + "-Bold";
            textPaint.setFakeBoldText(true);
        } else {
            str2 = str;
        }
        if (z3) {
            str2 = str2 + "-Italic";
        }
        if (sTypefaceCache.containsKey(str2)) {
            typefaceCreate = sTypefaceCache.get(str2);
        } else {
            if (z2 && z3) {
                i3 = 3;
            } else if (z2) {
                i3 = 1;
            } else {
                i3 = z3 ? 2 : 0;
            }
            typefaceCreate = Typeface.create(str, i3);
        }
        textPaint.setTypeface(typefaceCreate);
        if (z4) {
            textPaint.setTextSkewX(_sApproximatingOblique);
        }
        if (z5) {
            Cocos2dxReflectionHelper.invokeInstanceMethod(textPaint, "setFontFeatureSettings", new Class[]{String.class}, new Object[]{"smcp"});
        }
        return textPaint;
    }

    private void recreateBuffer(float f2, float f3) {
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(f2), (int) Math.ceil(f3), Bitmap.Config.ARGB_8888);
        this.mBitmap = bitmapCreateBitmap;
        this.mCanvas.setBitmap(bitmapCreateBitmap);
    }

    private void rect(float f2, float f3, float f4, float f5) {
        beginPath();
        moveTo(f2, f3);
        float f6 = f5 + f3;
        lineTo(f2, f6);
        float f7 = f2 + f4;
        lineTo(f7, f6);
        lineTo(f7, f3);
        closePath();
    }

    private void restoreContext() {
        if (this.mCanvas.getSaveCount() > 1) {
            this.mCanvas.restore();
        }
    }

    private void saveContext() {
        this.mCanvas.save();
    }

    private void scaleX(TextPaint textPaint, String str, float f2) {
        if (f2 < Float.MIN_VALUE) {
            return;
        }
        float fMeasureText = measureText(str);
        if (fMeasureText - f2 < Float.MIN_VALUE) {
            return;
        }
        textPaint.setTextScaleX(f2 / fMeasureText);
    }

    private void setFillStyle(float f2, float f3, float f4, float f5) {
        this.mFillStyleR = (int) (f2 * 255.0f);
        this.mFillStyleG = (int) (f3 * 255.0f);
        this.mFillStyleB = (int) (f4 * 255.0f);
        this.mFillStyleA = (int) (f5 * 255.0f);
    }

    private void setLineCap(String str) {
        this.mLineCap = str;
    }

    private void setLineJoin(String str) {
        this.mLineJoin = str;
    }

    private void setLineWidth(float f2) {
        this.mLineWidth = f2;
    }

    private void setStrokeCap(Paint paint) {
        String str = this.mLineCap;
        str.hashCode();
        switch (str) {
            case "square":
                paint.setStrokeCap(Paint.Cap.SQUARE);
                break;
            case "butt":
                paint.setStrokeCap(Paint.Cap.BUTT);
                break;
            case "round":
                paint.setStrokeCap(Paint.Cap.ROUND);
                break;
        }
    }

    private void setStrokeJoin(Paint paint) {
        String str = this.mLineJoin;
        str.hashCode();
        switch (str) {
            case "bevel":
                paint.setStrokeJoin(Paint.Join.BEVEL);
                break;
            case "miter":
                paint.setStrokeJoin(Paint.Join.MITER);
                break;
            case "round":
                paint.setStrokeJoin(Paint.Join.ROUND);
                break;
        }
    }

    private void setStrokeStyle(float f2, float f3, float f4, float f5) {
        this.mStrokeStyleR = (int) (f2 * 255.0f);
        this.mStrokeStyleG = (int) (f3 * 255.0f);
        this.mStrokeStyleB = (int) (f4 * 255.0f);
        this.mStrokeStyleA = (int) (f5 * 255.0f);
    }

    private void setTextAlign(int i2) {
        this.mTextAlign = i2;
    }

    private void setTextBaseline(int i2) {
        this.mTextBaseline = i2;
    }

    private void stroke() {
        if (this.mLinePaint == null) {
            Paint paint = new Paint();
            this.mLinePaint = paint;
            paint.setAntiAlias(true);
        }
        if (this.mLinePath == null) {
            this.mLinePath = new Path();
        }
        this.mLinePaint.setARGB(this.mStrokeStyleA, this.mStrokeStyleR, this.mStrokeStyleG, this.mStrokeStyleB);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mLinePaint.setStrokeWidth(this.mLineWidth);
        setStrokeCap(this.mLinePaint);
        setStrokeJoin(this.mLinePaint);
        this.mCanvas.drawPath(this.mLinePath, this.mLinePaint);
    }

    private void strokeText(String str, float f2, float f3, float f4) {
        createTextPaintIfNeeded();
        this.mTextPaint.setARGB(this.mStrokeStyleA, this.mStrokeStyleR, this.mStrokeStyleG, this.mStrokeStyleB);
        this.mTextPaint.setStyle(Paint.Style.STROKE);
        this.mTextPaint.setStrokeWidth(this.mLineWidth);
        scaleX(this.mTextPaint, str, f4);
        a aVarConvertDrawPoint = convertDrawPoint(new a(f2, f3), str);
        this.mCanvas.drawText(str, aVarConvertDrawPoint.f3275a, aVarConvertDrawPoint.f3276b, this.mTextPaint);
    }

    private void updateFont(String str, float f2, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.mFontName = str;
        this.mFontSize = f2;
        this.mIsBoldFont = z2;
        this.mIsItalicFont = z3;
        this.mIsObliqueFont = z4;
        this.mIsSmallCapsFontVariant = z5;
        this.mTextPaint = null;
    }

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3276b;

        a(float f2, float f3) {
            this.f3275a = f2;
            this.f3276b = f3;
        }

        a(a aVar) {
            this.f3275a = aVar.f3275a;
            this.f3276b = aVar.f3276b;
        }
    }
}
