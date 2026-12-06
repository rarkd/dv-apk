package a0;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends Exception {
    protected j() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(str);
        AbstractC0066n.f(str, "Detail message must not be empty");
    }
}
