package F;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: F.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0065m {

    /* JADX INFO: renamed from: F.m$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f340b;

        /* synthetic */ a(Object obj, S s2) {
            AbstractC0066n.i(obj);
            this.f340b = obj;
            this.f339a = new ArrayList();
        }

        public a a(String str, Object obj) {
            List list = this.f339a;
            AbstractC0066n.i(str);
            list.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f340b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f339a.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append((String) this.f339a.get(i2));
                if (i2 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }
}
