package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f627a = (IconCompat) aVar.v(remoteActionCompat.f627a, 1);
        remoteActionCompat.f628b = aVar.l(remoteActionCompat.f628b, 2);
        remoteActionCompat.f629c = aVar.l(remoteActionCompat.f629c, 3);
        remoteActionCompat.f630d = (PendingIntent) aVar.r(remoteActionCompat.f630d, 4);
        remoteActionCompat.f631e = aVar.h(remoteActionCompat.f631e, 5);
        remoteActionCompat.f632f = aVar.h(remoteActionCompat.f632f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f627a, 1);
        aVar.D(remoteActionCompat.f628b, 2);
        aVar.D(remoteActionCompat.f629c, 3);
        aVar.H(remoteActionCompat.f630d, 4);
        aVar.z(remoteActionCompat.f631e, 5);
        aVar.z(remoteActionCompat.f632f, 6);
    }
}
