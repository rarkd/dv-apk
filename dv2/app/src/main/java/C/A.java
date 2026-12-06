package C;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class A extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f73b;

    A(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f73b = bArr;
    }

    @Override // C.z
    final byte[] L() {
        return this.f73b;
    }
}
