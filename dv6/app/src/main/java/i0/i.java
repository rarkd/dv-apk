package i0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class i implements f0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2904a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2905b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0.c f2906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f2907d;

    i(f fVar) {
        this.f2907d = fVar;
    }

    private void a() {
        if (this.f2904a) {
            throw new f0.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f2904a = true;
    }

    @Override // f0.g
    public f0.g b(String str) throws IOException {
        a();
        this.f2907d.g(this.f2906c, str, this.f2905b);
        return this;
    }

    @Override // f0.g
    public f0.g c(boolean z2) {
        a();
        this.f2907d.l(this.f2906c, z2, this.f2905b);
        return this;
    }

    void d(f0.c cVar, boolean z2) {
        this.f2904a = false;
        this.f2906c = cVar;
        this.f2905b = z2;
    }
}
