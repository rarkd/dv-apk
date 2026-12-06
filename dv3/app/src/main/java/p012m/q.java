package p012m;

import java.util.Set;
import p010k.b;
import p010k.e;
import p010k.f;
import p010k.g;

/* JADX INFO: loaded from: classes.dex */
final class q implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f3177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f3178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f3179c;

    q(Set set, p pVar, t tVar) {
        this.f3177a = set;
        this.f3178b = pVar;
        this.f3179c = tVar;
    }

    @Override // p010k.g
    public f a(String str, Class cls, b bVar, e eVar) {
        if (this.f3177a.contains(bVar)) {
            return new s(this.f3178b, str, bVar, eVar, this.f3179c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f3177a));
    }
}
