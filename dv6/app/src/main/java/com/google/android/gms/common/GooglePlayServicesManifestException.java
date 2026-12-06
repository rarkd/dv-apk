package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public abstract class GooglePlayServicesManifestException extends IllegalStateException {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f840i;

    public GooglePlayServicesManifestException(int i2, String str) {
        super(str);
        this.f840i = i2;
    }
}
