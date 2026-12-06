package C;

import F.AbstractC0066n;
import F.AbstractC0076y;
import Z.AbstractC0091i;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: renamed from: C.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0046j extends C0047k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f119c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f117e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0046j f118f = new C0046j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f116d = C0047k.f120a;

    public static C0046j n() {
        return f118f;
    }

    @Override // C.C0047k
    public Intent b(Context context, int i2, String str) {
        return super.b(context, i2, str);
    }

    @Override // C.C0047k
    public PendingIntent c(Context context, int i2, int i3) {
        return super.c(context, i2, i3);
    }

    @Override // C.C0047k
    public final String e(int i2) {
        return super.e(i2);
    }

    @Override // C.C0047k
    public int g(Context context) {
        return super.g(context);
    }

    @Override // C.C0047k
    public int h(Context context, int i2) {
        return super.h(context, i2);
    }

    @Override // C.C0047k
    public final boolean j(int i2) {
        return super.j(i2);
    }

    public Dialog k(Activity activity, int i2, int i3) {
        return l(activity, i2, i3, null);
    }

    public Dialog l(Activity activity, int i2, int i3, DialogInterface.OnCancelListener onCancelListener) {
        return r(activity, i2, F.B.b(activity, b(activity, i2, "d"), i3), onCancelListener);
    }

    public PendingIntent m(Context context, C0038b c0038b) {
        return c0038b.j() ? c0038b.h() : c(context, c0038b.d(), 0);
    }

    public AbstractC0091i o(Activity activity) {
        int i2 = f116d;
        AbstractC0066n.d("makeGooglePlayServicesAvailable must be called from the main thread");
        int iH = h(activity, i2);
        if (iH == 0) {
            return Z.l.e(null);
        }
        com.google.android.gms.common.api.internal.p pVarT = com.google.android.gms.common.api.internal.p.t(activity);
        pVarT.s(new C0038b(iH, null), 0);
        return pVarT.u();
    }

    public boolean p(Activity activity, int i2, int i3, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogL = l(activity, i2, i3, onCancelListener);
        if (dialogL == null) {
            return false;
        }
        u(activity, dialogL, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void q(Context context, int i2) {
        v(context, i2, null, d(context, i2, 0, "n"));
    }

    final Dialog r(Context context, int i2, F.B b2, DialogInterface.OnCancelListener onCancelListener) {
        if (i2 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(AbstractC0076y.d(context, i2));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strC = AbstractC0076y.c(context, i2);
        if (strC != null) {
            builder.setPositiveButton(strC, b2);
        }
        String strG = AbstractC0076y.g(context, i2);
        if (strG != null) {
            builder.setTitle(strG);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i2)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog s(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(AbstractC0076y.d(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        u(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final E.p t(Context context, E.o oVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        E.p pVar = new E.p(oVar);
        P.g.g(context, pVar, intentFilter);
        pVar.a(context);
        if (i(context, "com.google.android.gms")) {
            return pVar;
        }
        oVar.a();
        pVar.b();
        return null;
    }

    final void u(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC0039c.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    final void v(Context context, int i2, String str, PendingIntent pendingIntent) {
        int i3;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i2), null), new IllegalArgumentException());
        if (i2 == 18) {
            w(context);
            return;
        }
        if (pendingIntent == null) {
            if (i2 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = AbstractC0076y.f(context, i2);
        String strE = AbstractC0076y.e(context, i2);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) AbstractC0066n.i(context.getSystemService("notification"));
        c.i.e eVarW = new c.i.e(context).q(true).f(true).k(strF).w(new c.i.c().g(strE));
        if (J.h.c(context)) {
            AbstractC0066n.l(J.k.e());
            eVarW.u(context.getApplicationInfo().icon).s(2);
            if (J.h.d(context)) {
                eVarW.a(A.a.f0a, resources.getString(A.b.f15o), pendingIntent);
            } else {
                eVarW.i(pendingIntent);
            }
        } else {
            eVarW.u(R.drawable.stat_sys_warning).x(resources.getString(A.b.f8h)).A(System.currentTimeMillis()).i(pendingIntent).j(strE);
        }
        if (J.k.h()) {
            AbstractC0066n.l(J.k.h());
            synchronized (f117e) {
                str2 = this.f119c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strB = AbstractC0076y.b(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(AbstractC0045i.a("com.google.android.gms.availability", strB, 4));
                } else if (!strB.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strB);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarW.g(str2);
        }
        Notification notificationB = eVarW.b();
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            AbstractC0050n.f125b.set(false);
            i3 = 10436;
        } else {
            i3 = 39789;
        }
        notificationManager.notify(i3, notificationB);
    }

    final void w(Context context) {
        new q(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean x(Activity activity, E.e eVar, int i2, int i3, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogR = r(activity, i2, F.B.c(eVar, b(activity, i2, "d"), 2), onCancelListener);
        if (dialogR == null) {
            return false;
        }
        u(activity, dialogR, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean y(Context context, C0038b c0038b, int i2) {
        PendingIntent pendingIntentM;
        if (L.b.a(context) || (pendingIntentM = m(context, c0038b)) == null) {
            return false;
        }
        v(context, c0038b.d(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentM, i2, true), P.h.f414a | 134217728));
        return true;
    }
}
