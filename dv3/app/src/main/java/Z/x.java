package Z;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ y f548j;

    x(y yVar, AbstractC0091i abstractC0091i) {
        this.f548j = yVar;
        this.f547i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f548j.f550b) {
            try {
                y yVar = this.f548j;
                if (yVar.f551c != null) {
                    yVar.f551c.c((Exception) AbstractC0066n.i(this.f547i.h()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
