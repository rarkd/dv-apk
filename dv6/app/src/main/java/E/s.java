package E;

import C.C0038b;

/* JADX INFO: loaded from: classes.dex */
final class s implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ v f174i;

    s(v vVar) {
        this.f174i = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f174i.f184g.c(new C0038b(4));
    }
}
