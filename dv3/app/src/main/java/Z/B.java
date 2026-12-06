package Z;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class B implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C f508j;

    B(C c2, AbstractC0091i abstractC0091i) {
        this.f508j = c2;
        this.f507i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC0091i abstractC0091iA = this.f508j.f510b.a(this.f507i.i());
            if (abstractC0091iA == null) {
                this.f508j.c(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = k.f526b;
            abstractC0091iA.e(executor, this.f508j);
            abstractC0091iA.d(executor, this.f508j);
            abstractC0091iA.a(executor, this.f508j);
        } catch (C0089g e2) {
            if (e2.getCause() instanceof Exception) {
                this.f508j.c((Exception) e2.getCause());
            } else {
                this.f508j.c(e2);
            }
        } catch (CancellationException unused) {
            this.f508j.b();
        } catch (Exception e3) {
            this.f508j.c(e3);
        }
    }
}
