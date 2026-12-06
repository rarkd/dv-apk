package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class Y4 extends Z4 {
    Y4(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final double a(Object obj, long j2) {
        return Double.longBitsToDouble(k(obj, j2));
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final float b(Object obj, long j2) {
        return Float.intBitsToFloat(j(obj, j2));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.a5.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.a5.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Method inline failed with exception
    java.lang.ArrayIndexOutOfBoundsException: arraycopy: length -1 is negative
    	at java.base/java.lang.System.arraycopy(Native Method)
    	at java.base/java.util.ArrayList.shiftTailOverGap(ArrayList.java:837)
    	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1790)
    	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1759)
    	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:139)
    	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:172)
    	at jadx.core.dex.nodes.InsnNode.replaceArg(InsnNode.java:137)
    	at jadx.core.dex.regions.conditions.IfCondition.replaceArg(IfCondition.java:270)
    	at jadx.core.dex.instructions.mods.TernaryInsn.replaceArg(TernaryInsn.java:67)
    	at jadx.core.dex.nodes.InsnNode.replaceArg(InsnNode.java:141)
    	at jadx.core.dex.visitors.InlineMethods.replaceRegs(InlineMethods.java:127)
    	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:86)
    	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:78)
    	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:50)
     */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.measurement.a5.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.Z4
    public final void c(Object obj, long j2, boolean z2) {
        if (AbstractC0108a5.f1359h) {
            AbstractC0108a5.n(obj, j2, z2);
        } else {
            AbstractC0108a5.o(obj, j2, z2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final void d(Object obj, long j2, byte b2) {
        if (AbstractC0108a5.f1359h) {
            AbstractC0108a5.d(obj, j2, b2);
        } else {
            AbstractC0108a5.e(obj, j2, b2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final void e(Object obj, long j2, double d2) {
        o(obj, j2, Double.doubleToLongBits(d2));
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final void f(Object obj, long j2, float f2) {
        n(obj, j2, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final boolean g(Object obj, long j2) {
        return AbstractC0108a5.f1359h ? AbstractC0108a5.y(obj, j2) : AbstractC0108a5.z(obj, j2);
    }
}
