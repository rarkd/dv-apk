package p012m;

import java.util.Arrays;
import p010k.b;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3172b;

    public i(b bVar, byte[] bArr) {
        if (bVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f3171a = bVar;
        this.f3172b = bArr;
    }

    public byte[] a() {
        return this.f3172b;
    }

    public b b() {
        return this.f3171a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f3171a.equals(iVar.f3171a)) {
            return Arrays.equals(this.f3172b, iVar.f3172b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3171a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3172b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f3171a + ", bytes=[...]}";
    }
}
