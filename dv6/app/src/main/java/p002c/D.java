package p002c;

import android.app.RemoteInput;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {
    static RemoteInput a(D d2) {
        throw null;
    }

    static RemoteInput[] b(D[] dArr) {
        if (dArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[dArr.length];
        for (int i2 = 0; i2 < dArr.length; i2++) {
            D d2 = dArr[i2];
            remoteInputArr[i2] = a(null);
        }
        return remoteInputArr;
    }
}
