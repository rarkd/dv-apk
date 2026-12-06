package D;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class b extends Exception {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Status f142i;

    public b(Status status) {
        super(status.g() + ": " + (status.h() != null ? status.h() : ""));
        this.f142i = status;
    }

    public Status a() {
        return this.f142i;
    }
}
