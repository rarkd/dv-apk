package Z;

/* JADX INFO: loaded from: classes.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ q f529j;

    p(q qVar, AbstractC0091i abstractC0091i) {
        this.f529j = qVar;
        this.f528i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f528i.k()) {
            this.f529j.f532c.r();
            return;
        }
        try {
            this.f529j.f532c.q(this.f529j.f531b.a(this.f528i));
        } catch (C0089g e2) {
            if (e2.getCause() instanceof Exception) {
                this.f529j.f532c.p((Exception) e2.getCause());
            } else {
                this.f529j.f532c.p(e2);
            }
        } catch (Exception e3) {
            this.f529j.f532c.p(e3);
        }
    }
}
