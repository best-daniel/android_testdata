package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b53 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public b53(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b53)) {
            return false;
        }
        b53 b53Var = (b53) obj;
        return this.a == b53Var.a && this.b == b53Var.b && this.c == b53Var.c && this.d == b53Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ksb.i(ksb.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "ComposerMorphKey(expanded=" + this.a + ", replying=" + this.b + ", attaching=" + this.c + ", trailingHidden=" + this.d + ")";
    }
}
