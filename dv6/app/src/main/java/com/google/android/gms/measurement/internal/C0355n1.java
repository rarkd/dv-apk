package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0355n1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b4 f2309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2311c;

    C0355n1(b4 b4Var) {
        AbstractC0066n.i(b4Var);
        this.f2309a = b4Var;
    }

    public final void b() {
        this.f2309a.g();
        this.f2309a.c().h();
        if (this.f2310b) {
            return;
        }
        this.f2309a.d().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f2311c = this.f2309a.Y().m();
        this.f2309a.f().v().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f2311c));
        this.f2310b = true;
    }

    public final void c() {
        this.f2309a.g();
        this.f2309a.c().h();
        this.f2309a.c().h();
        if (this.f2310b) {
            this.f2309a.f().v().a("Unregistering connectivity change receiver");
            this.f2310b = false;
            this.f2311c = false;
            try {
                this.f2309a.d().unregisterReceiver(this);
            } catch (IllegalArgumentException e2) {
                this.f2309a.f().r().b("Failed to unregister the network broadcast receiver", e2);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f2309a.g();
        String action = intent.getAction();
        this.f2309a.f().v().b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.f2309a.f().w().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM = this.f2309a.Y().m();
        if (this.f2311c != zM) {
            this.f2311c = zM;
            this.f2309a.c().z(new RunnableC0350m1(this, zM));
        }
    }
}
