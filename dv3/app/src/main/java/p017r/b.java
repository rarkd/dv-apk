package p017r;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static Object a(int i2, Object obj, a aVar, c cVar) {
        Object objA;
        if (i2 < 1) {
            return aVar.a(obj);
        }
        do {
            objA = aVar.a(obj);
            obj = cVar.a(obj, objA);
            if (obj == null) {
                break;
            }
            i2--;
        } while (i2 >= 1);
        return objA;
    }
}
