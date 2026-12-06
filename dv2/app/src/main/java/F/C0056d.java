package F;

import android.accounts.Account;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: F.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0056d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final W.a f270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f271j;

    /* JADX INFO: renamed from: F.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p000a.b f273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private W.a f276e = W.a.f448j;

        public C0056d a() {
            return new C0056d(this.f272a, this.f273b, null, 0, null, this.f274c, this.f275d, this.f276e, false);
        }

        public a b(String str) {
            this.f274c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f273b == null) {
                this.f273b = new p000a.b();
            }
            this.f273b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f272a = account;
            return this;
        }

        public final a e(String str) {
            this.f275d = str;
            return this;
        }
    }

    public C0056d(Account account, Set set, Map map, int i2, View view, String str, String str2, W.a aVar, boolean z2) {
        this.f262a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f263b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f265d = map;
        this.f267f = view;
        this.f266e = i2;
        this.f268g = str;
        this.f269h = str2;
        this.f270i = aVar == null ? W.a.f448j : aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            p012m.b.a(it.next());
            throw null;
        }
        this.f264c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f262a;
    }

    public Account b() {
        Account account = this.f262a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set c() {
        return this.f264c;
    }

    public String d() {
        return this.f268g;
    }

    public Set e() {
        return this.f263b;
    }

    public final W.a f() {
        return this.f270i;
    }

    public final Integer g() {
        return this.f271j;
    }

    public final String h() {
        return this.f269h;
    }

    public final void i(Integer num) {
        this.f271j = num;
    }
}
