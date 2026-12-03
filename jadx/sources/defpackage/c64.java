package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c64 {
    public final String a;
    public final int b;
    public final boolean c;

    public c64(String str, int i, boolean z) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c64)) {
            return false;
        }
        c64 c64Var = (c64) obj;
        return rg6.d(this.a, c64Var.a) && this.b == c64Var.b && this.c == c64Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + px3.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return hh3.m(ch0.m(this.b, "Anchor(text=", this.a, ", bytes=", ", wordStart="), this.c, ")");
    }

    public /* synthetic */ c64() {
        this("", 0, false);
    }
}
