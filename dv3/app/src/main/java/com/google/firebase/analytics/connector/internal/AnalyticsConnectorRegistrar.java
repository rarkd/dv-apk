package com.google.firebase.analytics.connector.internal;

import a0.d;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import c0.C0099d;
import c0.InterfaceC0100e;
import c0.h;
import c0.r;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<C0099d> getComponents() {
        return Arrays.asList(C0099d.c(b0.a.class).b(r.i(d.class)).b(r.i(Context.class)).b(r.i(j0.d.class)).f(new h() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return b0.b.c((d) interfaceC0100e.a(d.class), (Context) interfaceC0100e.a(Context.class), (j0.d) interfaceC0100e.a(j0.d.class));
            }
        }).e().d(), u0.h.b("fire-analytics", "21.2.0"));
    }
}
