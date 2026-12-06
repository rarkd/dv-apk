package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import p004e.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final PorterDuff.Mode f633j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f642i;

    public IconCompat() {
        this.f634a = -1;
        this.f636c = null;
        this.f637d = null;
        this.f638e = 0;
        this.f639f = 0;
        this.f640g = null;
        this.f641h = f633j;
        this.f642i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z2) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f2 = iMin;
        float f3 = 0.5f * f2;
        float f4 = 0.9166667f * f3;
        if (z2) {
            float f5 = 0.010416667f * f2;
            paint.setColor(0);
            paint.setShadowLayer(f5, 0.0f, f2 * 0.020833334f, 1023410176);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.setShadowLayer(f5, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2, (-(bitmap.getHeight() - iMin)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f3, f3, f4, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Resources resources, String str, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        }
        if (i2 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f638e = i2;
        if (resources != null) {
            try {
                iconCompat.f635b = resources.getResourceName(i2);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f635b = str;
        }
        return iconCompat;
    }

    private static int d(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", null).invoke(icon, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        }
    }

    private static String f(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", null).invoke(icon, null);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        }
    }

    private static int h(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", null).invoke(icon, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e2);
            return -1;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e3);
            return -1;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e4);
            return -1;
        }
    }

    private static String l(int i2) {
        if (i2 == 1) {
            return "BITMAP";
        }
        if (i2 == 2) {
            return "RESOURCE";
        }
        if (i2 == 3) {
            return "DATA";
        }
        if (i2 != 4) {
            return i2 != 5 ? "UNKNOWN" : "BITMAP_MASKABLE";
        }
        return "URI";
    }

    public int c() {
        int i2 = this.f634a;
        if (i2 == -1 && Build.VERSION.SDK_INT >= 23) {
            return d(a.a(this.f635b));
        }
        if (i2 == 2) {
            return this.f638e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String e() {
        int i2 = this.f634a;
        if (i2 == -1 && Build.VERSION.SDK_INT >= 23) {
            return f(a.a(this.f635b));
        }
        if (i2 == 2) {
            return ((String) this.f635b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i2 = this.f634a;
        return (i2 != -1 || Build.VERSION.SDK_INT < 23) ? i2 : h(a.a(this.f635b));
    }

    public void i() {
        this.f641h = PorterDuff.Mode.valueOf(this.f642i);
        int i2 = this.f634a;
        if (i2 == -1) {
            Parcelable parcelable = this.f637d;
            if (parcelable == null) {
                throw new IllegalArgumentException("Invalid icon");
            }
            this.f635b = parcelable;
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    this.f635b = this.f636c;
                    return;
                } else if (i2 != 4) {
                    if (i2 != 5) {
                        return;
                    }
                }
            }
            this.f635b = new String(this.f636c, Charset.forName("UTF-16"));
            return;
        }
        Parcelable parcelable2 = this.f637d;
        if (parcelable2 != null) {
            this.f635b = parcelable2;
            return;
        }
        byte[] bArr = this.f636c;
        this.f635b = bArr;
        this.f634a = 3;
        this.f638e = 0;
        this.f639f = bArr.length;
    }

    public void j(boolean z2) {
        this.f642i = this.f641h.name();
        int i2 = this.f634a;
        if (i2 == -1) {
            if (z2) {
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            }
            this.f637d = (Parcelable) this.f635b;
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                this.f636c = ((String) this.f635b).getBytes(Charset.forName("UTF-16"));
                return;
            }
            if (i2 == 3) {
                this.f636c = (byte[]) this.f635b;
                return;
            } else if (i2 == 4) {
                this.f636c = this.f635b.toString().getBytes(Charset.forName("UTF-16"));
                return;
            } else if (i2 != 5) {
                return;
            }
        }
        if (!z2) {
            this.f637d = (Parcelable) this.f635b;
            return;
        }
        Bitmap bitmap = (Bitmap) this.f635b;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
        this.f636c = byteArrayOutputStream.toByteArray();
    }

    public Icon k() {
        Icon iconCreateWithBitmap;
        int i2 = this.f634a;
        if (i2 == -1) {
            return a.a(this.f635b);
        }
        if (i2 == 1) {
            iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f635b);
        } else if (i2 == 2) {
            iconCreateWithBitmap = Icon.createWithResource(e(), this.f638e);
        } else if (i2 == 3) {
            iconCreateWithBitmap = Icon.createWithData((byte[]) this.f635b, this.f638e, this.f639f);
        } else if (i2 == 4) {
            iconCreateWithBitmap = Icon.createWithContentUri((String) this.f635b);
        } else {
            if (i2 != 5) {
                throw new IllegalArgumentException("Unknown type");
            }
            iconCreateWithBitmap = Build.VERSION.SDK_INT >= 26 ? Icon.createWithAdaptiveBitmap((Bitmap) this.f635b) : Icon.createWithBitmap(a((Bitmap) this.f635b, false));
        }
        ColorStateList colorStateList = this.f640g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f641h;
        if (mode != f633j) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    public String toString() {
        if (this.f634a == -1) {
            return String.valueOf(this.f635b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(l(this.f634a));
        int i2 = this.f634a;
        if (i2 == 1) {
            sb.append(" size=");
            sb.append(((Bitmap) this.f635b).getWidth());
            sb.append("x");
            sb.append(((Bitmap) this.f635b).getHeight());
        } else if (i2 == 2) {
            sb.append(" pkg=");
            sb.append(e());
            sb.append(" id=");
            sb.append(String.format("0x%08x", Integer.valueOf(c())));
        } else if (i2 == 3) {
            sb.append(" len=");
            sb.append(this.f638e);
            if (this.f639f != 0) {
                sb.append(" off=");
                sb.append(this.f639f);
            }
        } else if (i2 == 4) {
            sb.append(" uri=");
            sb.append(this.f635b);
        } else if (i2 == 5) {
            sb.append(" size=");
            sb.append(((Bitmap) this.f635b).getWidth());
            sb.append("x");
            sb.append(((Bitmap) this.f635b).getHeight());
        }
        if (this.f640g != null) {
            sb.append(" tint=");
            sb.append(this.f640g);
        }
        if (this.f641h != f633j) {
            sb.append(" mode=");
            sb.append(this.f641h);
        }
        sb.append(")");
        return sb.toString();
    }

    private IconCompat(int i2) {
        this.f636c = null;
        this.f637d = null;
        this.f638e = 0;
        this.f639f = 0;
        this.f640g = null;
        this.f641h = f633j;
        this.f642i = null;
        this.f634a = i2;
    }
}
