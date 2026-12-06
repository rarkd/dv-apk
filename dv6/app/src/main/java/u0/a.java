package u0;

/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4088b;

    a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f4087a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f4088b = str2;
    }

    @Override // u0.f
    public String b() {
        return this.f4087a;
    }

    @Override // u0.f
    public String c() {
        return this.f4088b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f4087a.equals(fVar.b()) && this.f4088b.equals(fVar.c());
    }

    public int hashCode() {
        return ((this.f4087a.hashCode() ^ 1000003) * 1000003) ^ this.f4088b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f4087a + ", version=" + this.f4088b + "}";
    }
}
