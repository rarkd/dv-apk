package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class M extends AbstractC0274y {
    @Override // com.google.android.gms.internal.measurement.AbstractC0274y
    public final r a(String str, R1 r1, List list) {
        if (str == null || str.isEmpty() || !r1.h(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        r rVarD = r1.d(str);
        if (rVarD instanceof AbstractC0177k) {
            return ((AbstractC0177k) rVarD).a(r1, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
