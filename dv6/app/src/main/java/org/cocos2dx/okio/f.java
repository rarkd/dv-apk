package org.cocos2dx.okio;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f3766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f3769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f3770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    f f3771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    f f3772g;

    f() {
        this.f3766a = new byte[8192];
        this.f3770e = true;
        this.f3769d = false;
    }

    public final void a() {
        f fVar = this.f3772g;
        if (fVar == this) {
            throw new IllegalStateException();
        }
        if (fVar.f3770e) {
            int i2 = this.f3768c - this.f3767b;
            if (i2 > (8192 - fVar.f3768c) + (fVar.f3769d ? 0 : fVar.f3767b)) {
                return;
            }
            g(fVar, i2);
            b();
            g.a(this);
        }
    }

    public final f b() {
        f fVar = this.f3771f;
        f fVar2 = fVar != this ? fVar : null;
        f fVar3 = this.f3772g;
        fVar3.f3771f = fVar;
        this.f3771f.f3772g = fVar3;
        this.f3771f = null;
        this.f3772g = null;
        return fVar2;
    }

    public final f c(f fVar) {
        fVar.f3772g = this;
        fVar.f3771f = this.f3771f;
        this.f3771f.f3772g = fVar;
        this.f3771f = fVar;
        return fVar;
    }

    final f d() {
        this.f3769d = true;
        return new f(this.f3766a, this.f3767b, this.f3768c, true, false);
    }

    public final f e(int i2) {
        f fVarB;
        if (i2 <= 0 || i2 > this.f3768c - this.f3767b) {
            throw new IllegalArgumentException();
        }
        if (i2 >= 1024) {
            fVarB = d();
        } else {
            fVarB = g.b();
            System.arraycopy(this.f3766a, this.f3767b, fVarB.f3766a, 0, i2);
        }
        fVarB.f3768c = fVarB.f3767b + i2;
        this.f3767b += i2;
        this.f3772g.c(fVarB);
        return fVarB;
    }

    final f f() {
        return new f((byte[]) this.f3766a.clone(), this.f3767b, this.f3768c, false, true);
    }

    public final void g(f fVar, int i2) {
        if (!fVar.f3770e) {
            throw new IllegalArgumentException();
        }
        int i3 = fVar.f3768c;
        if (i3 + i2 > 8192) {
            if (fVar.f3769d) {
                throw new IllegalArgumentException();
            }
            int i4 = fVar.f3767b;
            if ((i3 + i2) - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = fVar.f3766a;
            System.arraycopy(bArr, i4, bArr, 0, i3 - i4);
            fVar.f3768c -= fVar.f3767b;
            fVar.f3767b = 0;
        }
        System.arraycopy(this.f3766a, this.f3767b, fVar.f3766a, fVar.f3768c, i2);
        fVar.f3768c += i2;
        this.f3767b += i2;
    }

    f(byte[] bArr, int i2, int i3, boolean z2, boolean z3) {
        this.f3766a = bArr;
        this.f3767b = i2;
        this.f3768c = i3;
        this.f3769d = z2;
        this.f3770e = z3;
    }
}
