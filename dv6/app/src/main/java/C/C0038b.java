package C;

import F.AbstractC0065m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: C.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0038b extends G.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PendingIntent f108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0038b f105m = new C0038b(0);
    public static final Parcelable.Creator<C0038b> CREATOR = new r();

    C0038b(int i2, int i3, PendingIntent pendingIntent, String str) {
        this.f106i = i2;
        this.f107j = i3;
        this.f108k = pendingIntent;
        this.f109l = str;
    }

    static String l(int i2) {
        if (i2 == 99) {
            return "UNFINISHED";
        }
        if (i2 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i2) {
            case -1:
                return "UNKNOWN";
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case Platform.INFO /* 4 */:
                return "SIGN_IN_REQUIRED";
            case Platform.WARN /* 5 */:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i2) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i2 + ")";
                }
        }
    }

    public int d() {
        return this.f107j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0038b)) {
            return false;
        }
        C0038b c0038b = (C0038b) obj;
        return this.f107j == c0038b.f107j && AbstractC0065m.a(this.f108k, c0038b.f108k) && AbstractC0065m.a(this.f109l, c0038b.f109l);
    }

    public String g() {
        return this.f109l;
    }

    public PendingIntent h() {
        return this.f108k;
    }

    public int hashCode() {
        return AbstractC0065m.b(Integer.valueOf(this.f107j), this.f108k, this.f109l);
    }

    public boolean j() {
        return (this.f107j == 0 || this.f108k == null) ? false : true;
    }

    public boolean k() {
        return this.f107j == 0;
    }

    public String toString() {
        AbstractC0065m.a aVarC = AbstractC0065m.c(this);
        aVarC.a("statusCode", l(this.f107j));
        aVarC.a("resolution", this.f108k);
        aVarC.a("message", this.f109l);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f106i);
        G.c.i(parcel, 2, d());
        G.c.m(parcel, 3, h(), i2, false);
        G.c.n(parcel, 4, g(), false);
        G.c.b(parcel, iA);
    }

    public C0038b(int i2) {
        this(i2, null, null);
    }

    public C0038b(int i2, PendingIntent pendingIntent) {
        this(i2, pendingIntent, null);
    }

    public C0038b(int i2, PendingIntent pendingIntent, String str) {
        this(1, i2, pendingIntent, str);
    }
}
