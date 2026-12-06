package p012m;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p020u.InterfaceC0445d;

/* JADX INFO: loaded from: classes.dex */
abstract class v implements Closeable {

    interface a {
        v a();

        a b(Context context);
    }

    v() {
    }

    abstract InterfaceC0445d a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a().close();
    }

    abstract u e();
}
