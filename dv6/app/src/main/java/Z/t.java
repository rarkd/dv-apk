package Z;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ u f538i;

    t(u uVar) {
        this.f538i = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f538i.f540b) {
            try {
                u uVar = this.f538i;
                if (uVar.f541c != null) {
                    uVar.f541c.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
