package C;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class L extends N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Callable f97f;

    /* synthetic */ L(Callable callable, K k2) {
        super();
        this.f97f = callable;
    }

    @Override // C.N
    final String a() {
        try {
            return (String) this.f97f.call();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
