package com.vuplex.org.apache.http;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class c extends f {
    public static final c d = new c(0, 9);
    public static final c e = new c(1, 0);
    public static final c f = new c(1, 1);

    public c(int i, int i2) {
        super("HTTP", i, i2);
    }

    @Override // com.vuplex.org.apache.http.f
    public f a(int i, int i2) {
        if (i == this.b && i2 == this.c) {
            return this;
        }
        if (i == 1) {
            if (i2 == 0) {
                return e;
            }
            if (i2 == 1) {
                return f;
            }
        }
        if (i == 0 && i2 == 9) {
            return d;
        }
        return new c(i, i2);
    }
}
