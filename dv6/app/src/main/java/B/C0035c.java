package B;

import Z.AbstractC0091i;
import Z.InterfaceC0083a;
import Z.InterfaceC0086d;
import Z.InterfaceC0090h;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: B.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0035c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f24h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static PendingIntent f25i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f26j = new Executor() { // from class: B.D
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f27k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f29b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f30c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f31d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Messenger f33f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f34g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p000a.f f28a = new p000a.f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Messenger f32e = new Messenger(new e(this, Looper.getMainLooper()));

    public C0035c(Context context) {
        this.f29b = context;
        this.f30c = new x(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f31d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ AbstractC0091i b(Bundle bundle) {
        return j(bundle) ? Z.l.e(null) : Z.l.e(bundle);
    }

    static /* bridge */ /* synthetic */ void d(C0035c c0035c, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new g());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof h) {
                        c0035c.f34g = (h) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        c0035c.f33f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                    if (Log.isLoggable("Rpc", 3)) {
                        String strValueOf = String.valueOf(action);
                        Log.d("Rpc", strValueOf.length() != 0 ? "Unexpected response action: ".concat(strValueOf) : new String("Unexpected response action: "));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f27k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", stringExtra.length() != 0 ? "Unexpected response string: ".concat(stringExtra) : new String("Unexpected response string: "));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        c0035c.i(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    String strValueOf2 = String.valueOf(intent2.getExtras());
                    StringBuilder sb = new StringBuilder(strValueOf2.length() + 49);
                    sb.append("Unexpected response, no error or registration id ");
                    sb.append(strValueOf2);
                    Log.w("Rpc", sb.toString());
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", stringExtra2.length() != 0 ? "Received InstanceID error ".concat(stringExtra2) : new String("Received InstanceID error "));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (c0035c.f28a) {
                        for (int i2 = 0; i2 < c0035c.f28a.size(); i2++) {
                            try {
                                c0035c.i((String) c0035c.f28a.i(i2), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !"ID".equals(strArrSplit[1])) {
                    Log.w("Rpc", stringExtra2.length() != 0 ? "Unexpected structured response ".concat(stringExtra2) : new String("Unexpected structured response "));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                c0035c.i(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    private final AbstractC0091i f(Bundle bundle) {
        final String strG = g();
        final Z.j jVar = new Z.j();
        synchronized (this.f28a) {
            this.f28a.put(strG, jVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f30c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        h(this.f29b, intent);
        StringBuilder sb = new StringBuilder(String.valueOf(strG).length() + 5);
        sb.append("|ID|");
        sb.append(strG);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        if (Log.isLoggable("Rpc", 3)) {
            String strValueOf = String.valueOf(intent.getExtras());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 8);
            sb2.append("Sending ");
            sb2.append(strValueOf);
            Log.d("Rpc", sb2.toString());
        }
        intent.putExtra("google.messenger", this.f32e);
        if (this.f33f != null || this.f34g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f33f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f34g.b(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f30c.b() == 2) {
                    this.f29b.sendBroadcast(intent);
                } else {
                    this.f29b.startService(intent);
                }
            }
        } else if (this.f30c.b() == 2) {
            this.f29b.sendBroadcast(intent);
        } else {
            this.f29b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f31d.schedule(new Runnable() { // from class: B.C
            @Override // java.lang.Runnable
            public final void run() {
                if (jVar.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        jVar.a().c(f26j, new InterfaceC0086d() { // from class: B.A
            @Override // Z.InterfaceC0086d
            public final void a(AbstractC0091i abstractC0091i) {
                this.f16a.e(strG, scheduledFutureSchedule, abstractC0091i);
            }
        });
        return jVar.a();
    }

    private static synchronized String g() {
        int i2;
        i2 = f24h;
        f24h = i2 + 1;
        return Integer.toString(i2);
    }

    private static synchronized void h(Context context, Intent intent) {
        try {
            if (f25i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f25i = Q.a.a(context, 0, intent2, Q.a.f415a);
            }
            intent.putExtra("app", f25i);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void i(String str, Bundle bundle) {
        synchronized (this.f28a) {
            try {
                Z.j jVar = (Z.j) this.f28a.remove(str);
                if (jVar != null) {
                    jVar.c(bundle);
                } else {
                    String strValueOf = String.valueOf(str);
                    Log.w("Rpc", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean j(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public AbstractC0091i a(final Bundle bundle) {
        if (this.f30c.a() < 12000000) {
            return this.f30c.b() != 0 ? f(bundle).g(f26j, new InterfaceC0083a() { // from class: B.y
                @Override // Z.InterfaceC0083a
                public final Object a(AbstractC0091i abstractC0091i) {
                    return this.f70a.c(bundle, abstractC0091i);
                }
            }) : Z.l.d(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return w.b(this.f29b).d(1, bundle).f(f26j, new InterfaceC0083a() { // from class: B.z
            @Override // Z.InterfaceC0083a
            public final Object a(AbstractC0091i abstractC0091i) throws IOException {
                if (abstractC0091i.m()) {
                    return (Bundle) abstractC0091i.i();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    String strValueOf = String.valueOf(abstractC0091i.h());
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
                    sb.append("Error making request: ");
                    sb.append(strValueOf);
                    Log.d("Rpc", sb.toString());
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", abstractC0091i.h());
            }
        });
    }

    public final /* synthetic */ AbstractC0091i c(Bundle bundle, AbstractC0091i abstractC0091i) {
        return (abstractC0091i.m() && j((Bundle) abstractC0091i.i())) ? f(bundle).o(f26j, new InterfaceC0090h() { // from class: B.B
            @Override // Z.InterfaceC0090h
            public final AbstractC0091i a(Object obj) {
                return C0035c.b((Bundle) obj);
            }
        }) : abstractC0091i;
    }

    public final /* synthetic */ void e(String str, ScheduledFuture scheduledFuture, AbstractC0091i abstractC0091i) {
        synchronized (this.f28a) {
            this.f28a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
