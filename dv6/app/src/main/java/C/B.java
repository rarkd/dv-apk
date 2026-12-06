package C;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
abstract class B extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakReference f74c = new WeakReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference f75b;

    B(byte[] bArr) {
        super(bArr);
        this.f75b = f74c;
    }

    @Override // C.z
    final byte[] L() {
        byte[] bArrM;
        synchronized (this) {
            try {
                bArrM = (byte[]) this.f75b.get();
                if (bArrM == null) {
                    bArrM = M();
                    this.f75b = new WeakReference(bArrM);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrM;
    }

    protected abstract byte[] M();
}
