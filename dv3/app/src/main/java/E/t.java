package E;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ X.l f175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ v f176j;

    t(v vVar, X.l lVar) {
        this.f176j = vVar;
        this.f175i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.N(this.f176j, this.f175i);
    }
}
