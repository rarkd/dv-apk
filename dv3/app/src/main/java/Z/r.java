package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ s f534j;

    r(s sVar, AbstractC0091i abstractC0091i) {
        this.f534j = sVar;
        this.f533i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC0091i abstractC0091i = (AbstractC0091i) this.f534j.f536b.a(this.f533i);
            if (abstractC0091i == null) {
                this.f534j.c(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = k.f526b;
            abstractC0091i.e(executor, this.f534j);
            abstractC0091i.d(executor, this.f534j);
            abstractC0091i.a(executor, this.f534j);
        } catch (C0089g e2) {
            if (e2.getCause() instanceof Exception) {
                this.f534j.f537c.p((Exception) e2.getCause());
            } else {
                this.f534j.f537c.p(e2);
            }
        } catch (Exception e3) {
            this.f534j.f537c.p(e3);
        }
    }
}
