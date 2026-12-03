package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gq5 {
    public final fq5 a;
    public final fq5 b;

    public gq5(fq5 fq5Var, fq5 fq5Var2) {
        this.a = fq5Var;
        this.b = fq5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq5)) {
            return false;
        }
        gq5 gq5Var = (gq5) obj;
        return this.a.equals(gq5Var.a) && this.b.equals(gq5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HtmlArtifactBackground(top=" + this.a + ", bottom=" + this.b + ")";
    }
}
