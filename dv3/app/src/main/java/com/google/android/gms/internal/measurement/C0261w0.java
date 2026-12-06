package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0261w0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1605m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1606n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ Context f1607o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ Bundle f1608p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V0 f1609q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0261w0(V0 v1, String str, String str2, Context context, Bundle bundle) {
        super(v1, true);
        this.f1609q = v1;
        this.f1605m = str;
        this.f1606n = str2;
        this.f1607o = context;
        this.f1608p = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            if (this.f1609q.k(this.f1605m, this.f1606n)) {
                str3 = this.f1606n;
                str2 = this.f1605m;
                str = this.f1609q.f1309a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            AbstractC0066n.i(this.f1607o);
            V0 v1 = this.f1609q;
            v1.f1317i = v1.p(this.f1607o, true);
            if (this.f1609q.f1317i == null) {
                Log.w(this.f1609q.f1309a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.f1607o, ModuleDescriptor.MODULE_ID);
            int iB = DynamiteModule.b(this.f1607o, ModuleDescriptor.MODULE_ID);
            ((InterfaceC0164i0) AbstractC0066n.i(this.f1609q.f1317i)).initialize(M.b.L(this.f1607o), new C0220q0(74029L, Math.max(iA, iB), iB < iA, str, str2, str3, this.f1608p, V.m.a(this.f1607o)), this.f1101i);
        } catch (Exception e2) {
            this.f1609q.h(e2, true, false);
        }
    }
}
