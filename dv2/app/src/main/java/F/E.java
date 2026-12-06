package F;

import C.C0047k;
import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f196a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0047k f197b;

    public E(C0047k c0047k) {
        AbstractC0066n.i(c0047k);
        this.f197b = c0047k;
    }

    public final int a(Context context, int i2) {
        return this.f196a.get(i2, -1);
    }

    public final int b(Context context, D.a.f fVar) {
        AbstractC0066n.i(context);
        AbstractC0066n.i(fVar);
        int i2 = 0;
        if (!fVar.o()) {
            return 0;
        }
        int iP = fVar.p();
        int iA = a(context, iP);
        if (iA == -1) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.f196a.size()) {
                    i2 = -1;
                    break;
                }
                int iKeyAt = this.f196a.keyAt(i3);
                if (iKeyAt > iP && this.f196a.get(iKeyAt) == 0) {
                    break;
                }
                i3++;
            }
            iA = i2 == -1 ? this.f197b.h(context, iP) : i2;
            this.f196a.put(iP, iA);
        }
        return iA;
    }

    public final void c() {
        this.f196a.clear();
    }
}
