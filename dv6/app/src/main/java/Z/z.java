package Z;

/* JADX INFO: loaded from: classes.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f552i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ A f553j;

    z(A a2, AbstractC0091i abstractC0091i) {
        this.f553j = a2;
        this.f552i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f553j.f505b) {
            try {
                A a2 = this.f553j;
                if (a2.f506c != null) {
                    a2.f506c.d(this.f552i.i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
