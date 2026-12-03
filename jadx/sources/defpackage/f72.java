package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f72 {
    public final boolean a;
    public final String b;
    public final String c;

    public f72(boolean z, String str, String str2) {
        str2.getClass();
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f72)) {
            return false;
        }
        f72 f72Var = (f72) obj;
        return this.a == f72Var.a && this.b.equals(f72Var.b) && rg6.d(this.c, f72Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.h(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatMarkdownLink(image=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", destination=");
        return ch0.l(sb, this.c, ")");
    }
}
