package p023x;

import android.util.SparseArray;
import java.util.HashMap;
import p010k.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray f4104a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f4105b;

    static {
        HashMap map = new HashMap();
        f4105b = map;
        map.put(d.DEFAULT, 0);
        f4105b.put(d.VERY_LOW, 1);
        f4105b.put(d.HIGHEST, 2);
        for (d dVar : f4105b.keySet()) {
            f4104a.append(((Integer) f4105b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f4105b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i2) {
        d dVar = (d) f4104a.get(i2);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i2);
    }
}
