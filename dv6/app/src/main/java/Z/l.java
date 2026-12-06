package Z;

import F.AbstractC0066n;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static Object a(AbstractC0091i abstractC0091i) throws InterruptedException {
        AbstractC0066n.g();
        AbstractC0066n.j(abstractC0091i, "Task must not be null");
        if (abstractC0091i.l()) {
            return f(abstractC0091i);
        }
        n nVar = new n(null);
        g(abstractC0091i, nVar);
        nVar.a();
        return f(abstractC0091i);
    }

    public static Object b(AbstractC0091i abstractC0091i, long j2, TimeUnit timeUnit) throws TimeoutException {
        AbstractC0066n.g();
        AbstractC0066n.j(abstractC0091i, "Task must not be null");
        AbstractC0066n.j(timeUnit, "TimeUnit must not be null");
        if (abstractC0091i.l()) {
            return f(abstractC0091i);
        }
        n nVar = new n(null);
        g(abstractC0091i, nVar);
        if (nVar.e(j2, timeUnit)) {
            return f(abstractC0091i);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static AbstractC0091i c(Executor executor, Callable callable) {
        AbstractC0066n.j(executor, "Executor must not be null");
        AbstractC0066n.j(callable, "Callback must not be null");
        H h2 = new H();
        executor.execute(new I(h2, callable));
        return h2;
    }

    public static AbstractC0091i d(Exception exc) {
        H h2 = new H();
        h2.p(exc);
        return h2;
    }

    public static AbstractC0091i e(Object obj) {
        H h2 = new H();
        h2.q(obj);
        return h2;
    }

    private static Object f(AbstractC0091i abstractC0091i) throws ExecutionException {
        if (abstractC0091i.m()) {
            return abstractC0091i.i();
        }
        if (abstractC0091i.k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC0091i.h());
    }

    private static void g(AbstractC0091i abstractC0091i, o oVar) {
        Executor executor = k.f526b;
        abstractC0091i.e(executor, oVar);
        abstractC0091i.d(executor, oVar);
        abstractC0091i.a(executor, oVar);
    }
}
