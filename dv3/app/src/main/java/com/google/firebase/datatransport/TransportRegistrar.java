package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import c0.C0099d;
import c0.InterfaceC0100e;
import c0.h;
import c0.r;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import p010k.g;
import p012m.u;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g lambda$getComponents$0(InterfaceC0100e interfaceC0100e) {
        u.f((Context) interfaceC0100e.a(Context.class));
        return u.c().g(a.f809h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0099d> getComponents() {
        return Arrays.asList(C0099d.c(g.class).h(LIBRARY_NAME).b(r.i(Context.class)).f(new h() { // from class: d0.a
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return TransportRegistrar.lambda$getComponents$0(interfaceC0100e);
            }
        }).d(), u0.h.b(LIBRARY_NAME, "18.1.7"));
    }
}
