package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0153g3 {
    public static InterfaceC0122c3 a(InterfaceC0122c3 interfaceC0122c3) {
        if ((interfaceC0122c3 instanceof C0138e3) || (interfaceC0122c3 instanceof C0130d3)) {
            return interfaceC0122c3;
        }
        return interfaceC0122c3 instanceof Serializable ? new C0130d3(interfaceC0122c3) : new C0138e3(interfaceC0122c3);
    }

    public static InterfaceC0122c3 b(Object obj) {
        return new C0146f3(obj);
    }
}
