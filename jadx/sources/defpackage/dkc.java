package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dkc implements ekc {
    public final String a;
    public final int b;
    public final yj3 c;

    public dkc(String str, int i, yj3 yj3Var) {
        this.a = str;
        this.b = i;
        this.c = yj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkc)) {
            return false;
        }
        dkc dkcVar = (dkc) obj;
        return this.a.equals(dkcVar.a) && this.b == dkcVar.b && rg6.d(this.c, dkcVar.c);
    }

    public final int hashCode() {
        int iC = px3.c(this.b, this.a.hashCode() * 31, 31);
        yj3 yj3Var = this.c;
        return iC + (yj3Var == null ? 0 : yj3Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = ch0.m(this.b, "Plan(value=", this.a, ", rank=", ", credits=");
        sbM.append(this.c);
        sbM.append(")");
        return sbM.toString();
    }
}
