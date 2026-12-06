package Z;

/* JADX INFO: renamed from: Z.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0084b extends IllegalStateException {
    private C0084b(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(AbstractC0091i abstractC0091i) {
        String strConcat;
        if (!abstractC0091i.l()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excH = abstractC0091i.h();
        if (excH != null) {
            strConcat = "failure";
        } else if (abstractC0091i.m()) {
            strConcat = "result ".concat(String.valueOf(abstractC0091i.i()));
        } else {
            strConcat = abstractC0091i.k() ? "cancellation" : "unknown issue";
        }
        return new C0084b("Complete with: ".concat(strConcat), excH);
    }
}
