package u0;

import kotlin.KotlinVersion;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static String a() {
        try {
            return KotlinVersion.CURRENT.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
