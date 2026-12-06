package p002c;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f670a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f671b = new Object();

    static Bundle a(i.a aVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("icon", aVar.d());
        bundle.putCharSequence("title", aVar.i());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.f()));
        bundle.putBoolean("showsUserInterface", aVar.h());
        bundle.putInt("semanticAction", aVar.g());
        return bundle;
    }

    private static Bundle b(D d2) {
        new Bundle();
        throw null;
    }

    private static Bundle[] c(D[] dArr) {
        if (dArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[dArr.length];
        for (int i2 = 0; i2 < dArr.length; i2++) {
            D d2 = dArr[i2];
            bundleArr[i2] = b(null);
        }
        return bundleArr;
    }
}
