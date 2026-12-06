package B;

import F.AbstractC0066n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class q implements ServiceConnection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    r f52c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ w f55f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f50a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Messenger f51b = new Messenger(new Q.f(Looper.getMainLooper(), new Handler.Callback() { // from class: B.j
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            q qVar = this.f42a;
            int i2 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                StringBuilder sb = new StringBuilder(41);
                sb.append("Received response to request: ");
                sb.append(i2);
                Log.d("MessengerIpcClient", sb.toString());
            }
            synchronized (qVar) {
                try {
                    t tVar = (t) qVar.f54e.get(i2);
                    if (tVar == null) {
                        StringBuilder sb2 = new StringBuilder(50);
                        sb2.append("Received response for unknown request: ");
                        sb2.append(i2);
                        Log.w("MessengerIpcClient", sb2.toString());
                        return true;
                    }
                    qVar.f54e.remove(i2);
                    qVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        tVar.c(new u(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    tVar.a(data);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Queue f53d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final SparseArray f54e = new SparseArray();

    /* synthetic */ q(w wVar, p pVar) {
        this.f55f = wVar;
    }

    final synchronized void a(int i2, String str) {
        b(i2, str, null);
    }

    final synchronized void b(int i2, String str, Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String strValueOf = String.valueOf(str);
                Log.d("MessengerIpcClient", strValueOf.length() != 0 ? "Disconnected: ".concat(strValueOf) : new String("Disconnected: "));
            }
            int i3 = this.f50a;
            if (i3 == 0) {
                throw new IllegalStateException();
            }
            if (i3 != 1 && i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                this.f50a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f50a = 4;
            I.b.b().c(this.f55f.f63a, this);
            u uVar = new u(i2, str, th);
            Iterator it = this.f53d.iterator();
            while (it.hasNext()) {
                ((t) it.next()).c(uVar);
            }
            this.f53d.clear();
            for (int i4 = 0; i4 < this.f54e.size(); i4++) {
                ((t) this.f54e.valueAt(i4)).c(uVar);
            }
            this.f54e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        this.f55f.f64b.execute(new Runnable() { // from class: B.l
            @Override // java.lang.Runnable
            public final void run() {
                final t tVar;
                final q qVar = this.f44i;
                while (true) {
                    synchronized (qVar) {
                        try {
                            if (qVar.f50a != 2) {
                                return;
                            }
                            if (qVar.f53d.isEmpty()) {
                                qVar.f();
                                return;
                            } else {
                                tVar = (t) qVar.f53d.poll();
                                qVar.f54e.put(tVar.f58a, tVar);
                                qVar.f55f.f64b.schedule(new Runnable() { // from class: B.o
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        qVar.e(tVar.f58a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        String strValueOf = String.valueOf(tVar);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
                        sb.append("Sending ");
                        sb.append(strValueOf);
                        Log.d("MessengerIpcClient", sb.toString());
                    }
                    Context context = qVar.f55f.f63a;
                    Messenger messenger = qVar.f51b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = tVar.f60c;
                    messageObtain.arg1 = tVar.f58a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", tVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", tVar.f61d);
                    messageObtain.setData(bundle);
                    try {
                        qVar.f52c.a(messageObtain);
                    } catch (RemoteException e2) {
                        qVar.a(2, e2.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.f50a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i2) {
        t tVar = (t) this.f54e.get(i2);
        if (tVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i2);
            Log.w("MessengerIpcClient", sb.toString());
            this.f54e.remove(i2);
            tVar.c(new u(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        try {
            if (this.f50a == 2 && this.f53d.isEmpty() && this.f54e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f50a = 3;
                I.b.b().c(this.f55f.f63a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(t tVar) {
        try {
            int i2 = this.f50a;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.f53d.add(tVar);
                    return true;
                }
                if (i2 != 2) {
                    return false;
                }
                this.f53d.add(tVar);
                c();
                return true;
            }
            this.f53d.add(tVar);
            AbstractC0066n.l(this.f50a == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.f50a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            try {
                if (I.b.b().a(this.f55f.f63a, intent, this, 1)) {
                    this.f55f.f64b.schedule(new Runnable() { // from class: B.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f45i.d();
                        }
                    }, 30L, TimeUnit.SECONDS);
                } else {
                    a(0, "Unable to bind to service");
                }
            } catch (SecurityException e2) {
                b(0, "Unable to bind to service", e2);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f55f.f64b.execute(new Runnable() { // from class: B.n
            @Override // java.lang.Runnable
            public final void run() {
                q qVar = this.f46i;
                IBinder iBinder2 = iBinder;
                synchronized (qVar) {
                    if (iBinder2 == null) {
                        qVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        qVar.f52c = new r(iBinder2);
                        qVar.f50a = 2;
                        qVar.c();
                    } catch (RemoteException e2) {
                        qVar.a(0, e2.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f55f.f64b.execute(new Runnable() { // from class: B.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f43i.a(2, "Service disconnected");
            }
        });
    }
}
