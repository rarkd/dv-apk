package p002c;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final D[] f674c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final D[] f675d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f676e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f677f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f678g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f679h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f680i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f681j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f682k;

        public a(int i2, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i2 != 0 ? IconCompat.b(null, "", i2) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f682k;
        }

        public boolean b() {
            return this.f676e;
        }

        public Bundle c() {
            return this.f672a;
        }

        public int d() {
            return this.f680i;
        }

        public IconCompat e() {
            int i2;
            if (this.f673b == null && (i2 = this.f680i) != 0) {
                this.f673b = IconCompat.b(null, "", i2);
            }
            return this.f673b;
        }

        public D[] f() {
            return this.f674c;
        }

        public int g() {
            return this.f678g;
        }

        public boolean h() {
            return this.f677f;
        }

        public CharSequence i() {
            return this.f681j;
        }

        public boolean j() {
            return this.f679h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, D[] dArr, D[] dArr2, boolean z2, int i2, boolean z3, boolean z4) {
            this.f677f = true;
            this.f673b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f680i = iconCompat.c();
            }
            this.f681j = e.d(charSequence);
            this.f682k = pendingIntent;
            this.f672a = bundle == null ? new Bundle() : bundle;
            this.f674c = dArr;
            this.f675d = dArr2;
            this.f676e = z2;
            this.f678g = i2;
            this.f677f = z3;
            this.f679h = z4;
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f683e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bitmap f684f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f685g;

        @Override // c.i.f
        public void b(h hVar) {
            Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle(hVar.a()).setBigContentTitle(this.f730b).bigPicture(this.f683e);
            if (this.f685g) {
                bigPictureStyleBigPicture.bigLargeIcon(this.f684f);
            }
            if (this.f732d) {
                bigPictureStyleBigPicture.setSummaryText(this.f731c);
            }
        }

        public b g(Bitmap bitmap) {
            this.f684f = bitmap;
            this.f685g = true;
            return this;
        }

        public b h(Bitmap bitmap) {
            this.f683e = bitmap;
            return this;
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f686e;

        @Override // c.i.f
        public void b(h hVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(hVar.a()).setBigContentTitle(this.f730b).bigText(this.f686e);
            if (this.f732d) {
                bigTextStyleBigText.setSummaryText(this.f731c);
            }
        }

        public c g(CharSequence charSequence) {
            this.f686e = e.d(charSequence);
            return this;
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static class e {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        String f687A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        Bundle f688B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        int f689C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        int f690D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        Notification f691E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        RemoteViews f692F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        RemoteViews f693G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        RemoteViews f694H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        String f695I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        int f696J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        String f697K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        long f698L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        int f699M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        boolean f700N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        Notification f701O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public ArrayList f702P;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ArrayList f705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CharSequence f706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f707e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        PendingIntent f708f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f709g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        RemoteViews f710h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Bitmap f711i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        CharSequence f712j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f713k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f714l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f715m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f716n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        f f717o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        CharSequence f718p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        CharSequence[] f719q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f720r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f721s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f722t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        String f723u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f724v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f725w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f726x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f727y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f728z;

        public e(Context context, String str) {
            this.f704b = new ArrayList();
            this.f705c = new ArrayList();
            this.f715m = true;
            this.f726x = false;
            this.f689C = 0;
            this.f690D = 0;
            this.f696J = 0;
            this.f699M = 0;
            Notification notification = new Notification();
            this.f701O = notification;
            this.f703a = context;
            this.f695I = str;
            notification.when = System.currentTimeMillis();
            this.f701O.audioStreamType = -1;
            this.f714l = 0;
            this.f702P = new ArrayList();
            this.f700N = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private Bitmap e(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f703a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(p001b.a.f656b);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(p001b.a.f655a);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
        }

        private void n(int i2, boolean z2) {
            if (z2) {
                Notification notification = this.f701O;
                notification.flags = i2 | notification.flags;
            } else {
                Notification notification2 = this.f701O;
                notification2.flags = (~i2) & notification2.flags;
            }
        }

        public e A(long j2) {
            this.f701O.when = j2;
            return this;
        }

        public e a(int i2, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f704b.add(new a(i2, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new B(this).c();
        }

        public Bundle c() {
            if (this.f688B == null) {
                this.f688B = new Bundle();
            }
            return this.f688B;
        }

        public e f(boolean z2) {
            n(16, z2);
            return this;
        }

        public e g(String str) {
            this.f695I = str;
            return this;
        }

        public e h(int i2) {
            this.f689C = i2;
            return this;
        }

        public e i(PendingIntent pendingIntent) {
            this.f708f = pendingIntent;
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f707e = d(charSequence);
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f706d = d(charSequence);
            return this;
        }

        public e l(int i2) {
            Notification notification = this.f701O;
            notification.defaults = i2;
            if ((i2 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e m(PendingIntent pendingIntent) {
            this.f701O.deleteIntent = pendingIntent;
            return this;
        }

        public e o(Bitmap bitmap) {
            this.f711i = e(bitmap);
            return this;
        }

        public e p(int i2, int i3, int i4) {
            Notification notification = this.f701O;
            notification.ledARGB = i2;
            notification.ledOnMS = i3;
            notification.ledOffMS = i4;
            notification.flags = ((i3 == 0 || i4 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e q(boolean z2) {
            this.f726x = z2;
            return this;
        }

        public e r(int i2) {
            this.f713k = i2;
            return this;
        }

        public e s(int i2) {
            this.f714l = i2;
            return this;
        }

        public e t(boolean z2) {
            this.f715m = z2;
            return this;
        }

        public e u(int i2) {
            this.f701O.icon = i2;
            return this;
        }

        public e v(Uri uri) {
            Notification notification = this.f701O;
            notification.sound = uri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        public e w(f fVar) {
            if (this.f717o != fVar) {
                this.f717o = fVar;
                if (fVar != null) {
                    fVar.f(this);
                }
            }
            return this;
        }

        public e x(CharSequence charSequence) {
            this.f701O.tickerText = d(charSequence);
            return this;
        }

        public e y(long[] jArr) {
            this.f701O.vibrate = jArr;
            return this;
        }

        public e z(int i2) {
            this.f690D = i2;
            return this;
        }

        public e(Context context) {
            this(context, null);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f732d = false;

        public abstract void b(h hVar);

        public RemoteViews c(h hVar) {
            return null;
        }

        public RemoteViews d(h hVar) {
            return null;
        }

        public RemoteViews e(h hVar) {
            return null;
        }

        public void f(e eVar) {
            if (this.f729a != eVar) {
                this.f729a = eVar;
                if (eVar != null) {
                    eVar.w(this);
                }
            }
        }

        public void a(Bundle bundle) {
        }
    }
}
