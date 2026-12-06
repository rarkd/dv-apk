package p005f;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f2852a;

    k(LocaleList localeList) {
        this.f2852a = localeList;
    }

    @Override // p005f.f
    public Object a() {
        return this.f2852a;
    }

    public boolean equals(Object obj) {
        return this.f2852a.equals(((f) obj).a());
    }

    @Override // p005f.f
    public Locale get(int i2) {
        return this.f2852a.get(i2);
    }

    public int hashCode() {
        return this.f2852a.hashCode();
    }

    public String toString() {
        return this.f2852a.toString();
    }
}
