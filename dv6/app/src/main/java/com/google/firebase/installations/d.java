package com.google.firebase.installations;

import a0.j;

/* JADX INFO: loaded from: classes.dex */
public class d extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f2618i;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public d(a aVar) {
        this.f2618i = aVar;
    }

    public d(String str, a aVar) {
        super(str);
        this.f2618i = aVar;
    }
}
