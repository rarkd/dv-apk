package B;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class s extends t {
    s(int i2, int i3, Bundle bundle) {
        super(i2, 2, bundle);
    }

    @Override // B.t
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new u(4, "Invalid response to one way request", null));
        }
    }

    @Override // B.t
    final boolean b() {
        return true;
    }
}
