package com.google.firebase.installations;

import androidx.annotation.Keep;
import c0.C0099d;
import c0.InterfaceC0100e;
import c0.r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import k0.j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n0.e lambda$getComponents$0(InterfaceC0100e interfaceC0100e) {
        return new c((a0.d) interfaceC0100e.a(a0.d.class), interfaceC0100e.b(j.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0099d> getComponents() {
        return Arrays.asList(C0099d.c(n0.e.class).h(LIBRARY_NAME).b(r.i(a0.d.class)).b(r.h(j.class)).f(new c0.h() { // from class: n0.f
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(interfaceC0100e);
            }
        }).d(), k0.i.a(), u0.h.b(LIBRARY_NAME, "17.1.0"));
    }
}
