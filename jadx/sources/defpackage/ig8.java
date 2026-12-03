package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ig8 {
    public final String a;
    public final hg8 b;
    public final List c;

    public ig8(String str, hg8 hg8Var, List list) {
        this.a = str;
        this.b = hg8Var;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ig8)) {
            return false;
        }
        ig8 ig8Var = (ig8) obj;
        return this.a.equals(ig8Var.a) && this.b == ig8Var.b && this.c.equals(ig8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyMessage(path=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", screens=");
        return ih1.k(sb, this.c, ")");
    }
}
