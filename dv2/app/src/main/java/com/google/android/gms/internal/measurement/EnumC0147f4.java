package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'm' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0147f4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC0147f4 f1412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC0147f4 f1413m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumC0147f4 f1414n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final EnumC0147f4 f1415o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final EnumC0147f4 f1416p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final EnumC0147f4 f1417q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final EnumC0147f4 f1418r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final EnumC0147f4 f1419s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final EnumC0147f4 f1420t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final EnumC0147f4 f1421u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumC0147f4[] f1422v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class f1423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f1424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f1425k;

    static {
        EnumC0147f4 enumC0147f4 = new EnumC0147f4("VOID", 0, Void.class, Void.class, null);
        f1412l = enumC0147f4;
        Class cls = Integer.TYPE;
        EnumC0147f4 enumC0147f5 = new EnumC0147f4("INT", 1, cls, Integer.class, 0);
        f1413m = enumC0147f5;
        EnumC0147f4 enumC0147f6 = new EnumC0147f4("LONG", 2, Long.TYPE, Long.class, 0L);
        f1414n = enumC0147f6;
        EnumC0147f4 enumC0147f7 = new EnumC0147f4("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f1415o = enumC0147f7;
        EnumC0147f4 enumC0147f8 = new EnumC0147f4("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f1416p = enumC0147f8;
        EnumC0147f4 enumC0147f9 = new EnumC0147f4("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f1417q = enumC0147f9;
        EnumC0147f4 enumC0147f10 = new EnumC0147f4("STRING", 6, String.class, String.class, "");
        f1418r = enumC0147f10;
        EnumC0147f4 enumC0147f11 = new EnumC0147f4("BYTE_STRING", 7, AbstractC0278y3.class, AbstractC0278y3.class, AbstractC0278y3.f1634j);
        f1419s = enumC0147f11;
        EnumC0147f4 enumC0147f12 = new EnumC0147f4("ENUM", 8, cls, Integer.class, null);
        f1420t = enumC0147f12;
        EnumC0147f4 enumC0147f13 = new EnumC0147f4("MESSAGE", 9, Object.class, Object.class, null);
        f1421u = enumC0147f13;
        f1422v = new EnumC0147f4[]{enumC0147f4, enumC0147f5, enumC0147f6, enumC0147f7, enumC0147f8, enumC0147f9, enumC0147f10, enumC0147f11, enumC0147f12, enumC0147f13};
    }

    private EnumC0147f4(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f1423i = cls;
        this.f1424j = cls2;
        this.f1425k = obj;
    }

    public static EnumC0147f4[] values() {
        return (EnumC0147f4[]) f1422v.clone();
    }

    public final Class a() {
        return this.f1424j;
    }
}
