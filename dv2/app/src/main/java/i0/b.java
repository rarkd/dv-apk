package i0;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
final class b extends OutputStream {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2882i = 0;

    b() {
    }

    long a() {
        return this.f2882i;
    }

    @Override // java.io.OutputStream
    public void write(int i2) {
        this.f2882i++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f2882i += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        int i4;
        if (i2 >= 0 && i2 <= bArr.length && i3 >= 0 && (i4 = i2 + i3) <= bArr.length && i4 >= 0) {
            this.f2882i += (long) i3;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
