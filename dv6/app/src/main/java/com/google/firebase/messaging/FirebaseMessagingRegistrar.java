package com.google.firebase.messaging;

import androidx.annotation.Keep;
import c0.C0099d;
import c0.InterfaceC0100e;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(InterfaceC0100e interfaceC0100e) {
        a0.d dVar = (a0.d) interfaceC0100e.a(a0.d.class);
        p012m.b.a(interfaceC0100e.a(l0.a.class));
        return new FirebaseMessaging(dVar, null, interfaceC0100e.b(u0.i.class), interfaceC0100e.b(k0.k.class), (n0.e) interfaceC0100e.a(n0.e.class), (p010k.g) interfaceC0100e.a(p010k.g.class), (j0.d) interfaceC0100e.a(j0.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C0099d> getComponents() {
        return Arrays.asList(C0099d.c(FirebaseMessaging.class).h(LIBRARY_NAME).b(c0.r.i(a0.d.class)).b(c0.r.g(l0.a.class)).b(c0.r.h(u0.i.class)).b(c0.r.h(k0.k.class)).b(c0.r.g(p010k.g.class)).b(c0.r.i(n0.e.class)).b(c0.r.i(j0.d.class)).f(new c0.h() { // from class: com.google.firebase.messaging.B
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return FirebaseMessagingRegistrar.lambda$getComponents$0(interfaceC0100e);
            }
        }).c().d(), u0.h.b(LIBRARY_NAME, "23.1.1"));
    }
}
