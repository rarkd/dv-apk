package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class g implements ComponentCallbacks2C0101a.InterfaceC0007a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f901a;

    g(b bVar) {
        this.f901a = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C0101a.InterfaceC0007a
    public final void a(boolean z2) {
        b bVar = this.f901a;
        bVar.f886p.sendMessage(bVar.f886p.obtainMessage(1, Boolean.valueOf(z2)));
    }
}
