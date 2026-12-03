package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dz1 {
    public final String a;
    public final jh2 b;

    public dz1(String str, jh2 jh2Var) {
        str.getClass();
        this.a = str;
        this.b = jh2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz1)) {
            return false;
        }
        dz1 dz1Var = (dz1) obj;
        return rg6.d(this.a, dz1Var.a) && rg6.d(this.b, dz1Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        jh2 jh2Var = this.b;
        return iHashCode + (jh2Var == null ? 0 : jh2Var.hashCode());
    }

    public final String toString() {
        return "ChatComposerDraft(text=" + this.a + ", reply=" + this.b + ")";
    }
}
