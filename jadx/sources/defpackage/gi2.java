package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gi2 implements ji2 {
    public final String a;
    public final int b;
    public final boolean c;

    public gi2(String str, int i, boolean z) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi2)) {
            return false;
        }
        gi2 gi2Var = (gi2) obj;
        return rg6.d(this.a, gi2Var.a) && this.b == gi2Var.b && this.c == gi2Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + px3.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return hh3.m(ch0.m(this.b, "CardBundle(entryId=", this.a, ", firstItemIndex=", ", list="), this.c, ")");
    }
}
