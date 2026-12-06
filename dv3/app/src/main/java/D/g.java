package D;

import C.C0040d;

/* JADX INFO: loaded from: classes.dex */
public final class g extends UnsupportedOperationException {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0040d f159i;

    public g(C0040d c0040d) {
        this.f159i = c0040d;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f159i));
    }
}
