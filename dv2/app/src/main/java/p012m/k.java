package p012m;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
abstract class k {
    static Executor a() {
        return new n(Executors.newSingleThreadExecutor());
    }
}
