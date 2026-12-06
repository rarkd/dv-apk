package com.google.firebase.messaging;

import Z.AbstractC0091i;
import Z.InterfaceC0083a;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.firebase.messaging.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0430n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f2820c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static m0 f2821d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2823b = new ExecutorC0423g();

    public C0430n(Context context) {
        this.f2822a = context;
    }

    private static AbstractC0091i d(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        if (W.b().e(context)) {
            h0.f(context, e(context, "com.google.firebase.MESSAGING_EVENT"), intent);
        } else {
            e(context, "com.google.firebase.MESSAGING_EVENT").c(intent);
        }
        return Z.l.e(-1);
    }

    private static m0 e(Context context, String str) {
        m0 m0Var;
        synchronized (f2820c) {
            try {
                if (f2821d == null) {
                    f2821d = new m0(context, str);
                }
                m0Var = f2821d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer f(Context context, Intent intent) {
        return Integer.valueOf(W.b().g(context, intent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer g(AbstractC0091i abstractC0091i) {
        return 403;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC0091i h(Context context, Intent intent, AbstractC0091i abstractC0091i) {
        return (J.k.h() && ((Integer) abstractC0091i.i()).intValue() == 402) ? d(context, intent).f(new ExecutorC0423g(), new InterfaceC0083a() { // from class: com.google.firebase.messaging.m
            @Override // Z.InterfaceC0083a
            public final Object a(AbstractC0091i abstractC0091i2) {
                return C0430n.g(abstractC0091i2);
            }
        }) : abstractC0091i;
    }

    public AbstractC0091i i(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return j(this.f2822a, intent);
    }

    public AbstractC0091i j(final Context context, final Intent intent) {
        return (!(J.k.h() && context.getApplicationInfo().targetSdkVersion >= 26) || ((intent.getFlags() & 268435456) != 0)) ? Z.l.c(this.f2823b, new Callable() { // from class: com.google.firebase.messaging.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0430n.f(context, intent);
            }
        }).g(this.f2823b, new InterfaceC0083a() { // from class: com.google.firebase.messaging.l
            @Override // Z.InterfaceC0083a
            public final Object a(AbstractC0091i abstractC0091i) {
                return C0430n.h(context, intent, abstractC0091i);
            }
        }) : d(context, intent);
    }
}
