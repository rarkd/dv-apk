package com.vuplex.org.apache.http.message;

import com.vuplex.org.apache.http.g;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class c implements g, Cloneable {
    private final com.vuplex.org.apache.http.f a;
    private final int b;
    private final String c;

    public c(com.vuplex.org.apache.http.f fVar, int i, String str) {
        if (fVar == null) {
            throw new IllegalArgumentException("Protocol version may not be null.");
        }
        if (i < 0) {
            throw new IllegalArgumentException("Status code may not be negative.");
        }
        this.a = fVar;
        this.b = i;
        this.c = str;
    }

    @Override // com.vuplex.org.apache.http.g
    public int a() {
        return this.b;
    }

    @Override // com.vuplex.org.apache.http.g
    public com.vuplex.org.apache.http.f c() {
        return this.a;
    }

    @Override // com.vuplex.org.apache.http.g
    public String b() {
        return this.c;
    }

    public String toString() {
        return a.a.b(null, this).toString();
    }

    public Object clone() {
        return super.clone();
    }
}
