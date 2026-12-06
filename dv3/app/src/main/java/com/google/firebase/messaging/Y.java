package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f2715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2717c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f2719e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque f2718d = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2720f = false;

    private Y(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f2715a = sharedPreferences;
        this.f2716b = str;
        this.f2717c = str2;
        this.f2719e = executor;
    }

    private boolean c(boolean z2) {
        if (z2 && !this.f2720f) {
            j();
        }
        return z2;
    }

    static Y d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        Y y2 = new Y(sharedPreferences, str, str2, executor);
        y2.e();
        return y2;
    }

    private void e() {
        synchronized (this.f2718d) {
            try {
                this.f2718d.clear();
                String string = this.f2715a.getString(this.f2716b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f2717c)) {
                    String[] strArrSplit = string.split(this.f2717c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f2718d.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f2718d) {
            this.f2715a.edit().putString(this.f2716b, h()).commit();
        }
    }

    private void j() {
        this.f2719e.execute(new Runnable() { // from class: com.google.firebase.messaging.X
            @Override // java.lang.Runnable
            public final void run() {
                this.f2714i.i();
            }
        });
    }

    public boolean b(String str) {
        boolean zC;
        if (TextUtils.isEmpty(str) || str.contains(this.f2717c)) {
            return false;
        }
        synchronized (this.f2718d) {
            zC = c(this.f2718d.add(str));
        }
        return zC;
    }

    public String f() {
        String str;
        synchronized (this.f2718d) {
            str = (String) this.f2718d.peek();
        }
        return str;
    }

    public boolean g(Object obj) {
        boolean zC;
        synchronized (this.f2718d) {
            zC = c(this.f2718d.remove(obj));
        }
        return zC;
    }

    public String h() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f2718d.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(this.f2717c);
        }
        return sb.toString();
    }
}
