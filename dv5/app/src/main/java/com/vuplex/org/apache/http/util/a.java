package com.vuplex.org.apache.http.util;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class a {
    private char[] a;
    private int b;

    public a(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Buffer capacity may not be negative");
        }
        this.a = new char[i];
    }

    private void c(int i) {
        char[] cArr = new char[Math.max(this.a.length << 1, i)];
        System.arraycopy(this.a, 0, cArr, 0, this.b);
        this.a = cArr;
    }

    public void a(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i = this.b + length;
        if (i > this.a.length) {
            c(i);
        }
        str.getChars(0, length, this.a, this.b);
        this.b = i;
    }

    public void a(char c) {
        int i = this.b + 1;
        if (i > this.a.length) {
            c(i);
        }
        this.a[this.b] = c;
        this.b = i;
    }

    public void a() {
        this.b = 0;
    }

    public char a(int i) {
        return this.a[i];
    }

    public int b() {
        return this.b;
    }

    public void b(int i) {
        int length = this.a.length;
        int i2 = this.b;
        if (i > length - i2) {
            c(i2 + i);
        }
    }

    public int a(int i, int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i4 = this.b;
        if (i3 > i4) {
            i3 = i4;
        }
        if (i2 > i3) {
            return -1;
        }
        while (i2 < i3) {
            if (this.a[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public int d(int i) {
        return a(i, 0, this.b);
    }

    public String a(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 > this.b) {
            throw new IndexOutOfBoundsException();
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException();
        }
        return new String(this.a, i, i2 - i);
    }

    public String b(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 > this.b) {
            throw new IndexOutOfBoundsException();
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException();
        }
        while (i < i2 && com.vuplex.org.apache.http.protocol.a.a(this.a[i])) {
            i++;
        }
        while (i2 > i && com.vuplex.org.apache.http.protocol.a.a(this.a[i2 - 1])) {
            i2--;
        }
        return new String(this.a, i, i2 - i);
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }
}
