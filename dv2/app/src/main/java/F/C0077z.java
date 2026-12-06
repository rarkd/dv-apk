package F;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: renamed from: F.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0077z extends B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f364c;

    C0077z(Intent intent, Activity activity, int i2) {
        this.f362a = intent;
        this.f363b = activity;
        this.f364c = i2;
    }

    @Override // F.B
    public final void a() {
        Intent intent = this.f362a;
        if (intent != null) {
            this.f363b.startActivityForResult(intent, this.f364c);
        }
    }
}
