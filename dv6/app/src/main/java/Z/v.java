package Z;

/* JADX INFO: loaded from: classes.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ w f543j;

    v(w wVar, AbstractC0091i abstractC0091i) {
        this.f543j = wVar;
        this.f542i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f543j.f545b) {
            try {
                w wVar = this.f543j;
                if (wVar.f546c != null) {
                    wVar.f546c.a(this.f542i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
