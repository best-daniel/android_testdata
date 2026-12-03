package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d9c {
    public final c9c a;
    public final String b;
    public final c9c c;
    public final boolean d;

    public d9c(c9c c9cVar, String str, c9c c9cVar2, boolean z) {
        this.a = c9cVar;
        this.b = str;
        this.c = c9cVar2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d9c)) {
            return false;
        }
        d9c d9cVar = (d9c) obj;
        return this.a.equals(d9cVar.a) && rg6.d(this.b, d9cVar.b) && this.c.equals(d9cVar.c) && this.d == d9cVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "GlassVariantValues(fill=" + this.a + ", effect=" + this.b + ", foreground=" + this.c + ", interactive=" + this.d + ")";
    }
}
