package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d54 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public d54(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d54)) {
            return false;
        }
        d54 d54Var = (d54) obj;
        return rg6.d(this.a, d54Var.a) && this.b == d54Var.b && this.c == d54Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ksb.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DictationLinkEnd(reason=");
        sb.append(this.a);
        sb.append(", retryable=");
        sb.append(this.b);
        sb.append(", clean=");
        return hh3.m(sb, this.c, ")");
    }
}
