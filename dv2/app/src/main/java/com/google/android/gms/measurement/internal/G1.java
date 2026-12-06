package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
final class G1 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f1721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f1722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f1723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ I1 f1724l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    G1(I1 i1, Runnable runnable, boolean z2, String str) {
        super(runnable, null);
        this.f1724l = i1;
        AbstractC0066n.i(str);
        long andIncrement = I1.f1745l.getAndIncrement();
        this.f1721i = andIncrement;
        this.f1723k = str;
        this.f1722j = z2;
        if (andIncrement == Long.MAX_VALUE) {
            i1.f2160a.f().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        G1 g1 = (G1) obj;
        boolean z2 = this.f1722j;
        if (z2 == g1.f1722j) {
            long j2 = this.f1721i;
            long j3 = g1.f1721i;
            if (j2 < j3) {
                return -1;
            }
            if (j2 <= j3) {
                this.f1724l.f2160a.f().t().b("Two tasks share the same index. index", Long.valueOf(this.f1721i));
                return 0;
            }
        } else if (z2) {
            return -1;
        }
        return 1;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f1724l.f2160a.f().r().b(this.f1723k, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    G1(I1 i1, Callable callable, boolean z2, String str) {
        super(callable);
        this.f1724l = i1;
        AbstractC0066n.i("Task exception on worker thread");
        long andIncrement = I1.f1745l.getAndIncrement();
        this.f1721i = andIncrement;
        this.f1723k = "Task exception on worker thread";
        this.f1722j = z2;
        if (andIncrement == Long.MAX_VALUE) {
            i1.f2160a.f().r().a("Tasks index overflow");
        }
    }
}
