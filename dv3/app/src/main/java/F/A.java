package F;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
final class A extends B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ E.e f193b;

    A(Intent intent, E.e eVar, int i2) {
        this.f192a = intent;
        this.f193b = eVar;
    }

    @Override // F.B
    public final void a() {
        Intent intent = this.f192a;
        if (intent != null) {
            this.f193b.startActivityForResult(intent, 2);
        }
    }
}
