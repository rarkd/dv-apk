package com.vuplex.org.apache.http.message;

import kotlin.text.Typography;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class f {
    private final int a;
    private final int b;
    private int c;

    public f(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Lower bound cannot be negative");
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        this.a = i;
        this.b = i2;
        this.c = i;
    }

    public int b() {
        return this.b;
    }

    public int a() {
        return this.c;
    }

    public void a(int i) {
        if (i < this.a) {
            throw new IndexOutOfBoundsException();
        }
        if (i > this.b) {
            throw new IndexOutOfBoundsException();
        }
        this.c = i;
    }

    public String toString() {
        com.vuplex.org.apache.http.util.a aVar = new com.vuplex.org.apache.http.util.a(16);
        aVar.a('[');
        aVar.a(Integer.toString(this.a));
        aVar.a(Typography.greater);
        aVar.a(Integer.toString(this.c));
        aVar.a(Typography.greater);
        aVar.a(Integer.toString(this.b));
        aVar.a(']');
        return aVar.toString();
    }
}
