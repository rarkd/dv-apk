package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f654k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p000a.a(), new p000a.a(), new p000a.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f648e.writeInt(-1);
        } else {
            this.f648e.writeInt(bArr.length);
            this.f648e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f648e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i2) {
        this.f648e.writeInt(i2);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f648e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f648e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i2 = this.f652i;
        if (i2 >= 0) {
            int i3 = this.f647d.get(i2);
            int iDataPosition = this.f648e.dataPosition();
            this.f648e.setDataPosition(i3);
            this.f648e.writeInt(iDataPosition - i3);
            this.f648e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f648e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f653j;
        if (i2 == this.f649f) {
            i2 = this.f650g;
        }
        return new b(parcel, iDataPosition, i2, this.f651h + "  ", this.f644a, this.f645b, this.f646c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f648e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int i2 = this.f648e.readInt();
        if (i2 < 0) {
            return null;
        }
        byte[] bArr = new byte[i2];
        this.f648e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f648e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i2) {
        while (this.f653j < this.f650g) {
            int i3 = this.f654k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            this.f648e.setDataPosition(this.f653j);
            int i4 = this.f648e.readInt();
            this.f654k = this.f648e.readInt();
            this.f653j += i4;
        }
        return this.f654k == i2;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f648e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f648e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f648e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i2) {
        a();
        this.f652i = i2;
        this.f647d.put(i2, this.f648e.dataPosition());
        E(0);
        E(i2);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z2) {
        this.f648e.writeInt(z2 ? 1 : 0);
    }

    private b(Parcel parcel, int i2, int i3, String str, p000a.a aVar, p000a.a aVar2, p000a.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f647d = new SparseIntArray();
        this.f652i = -1;
        this.f654k = -1;
        this.f648e = parcel;
        this.f649f = i2;
        this.f650g = i3;
        this.f653j = i2;
        this.f651h = str;
    }
}
