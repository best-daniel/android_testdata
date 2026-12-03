package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a86 implements fu {
    public final ze4 a;
    public final ks9 b;

    public a86(ze4 ze4Var, ks9 ks9Var) {
        this.a = ze4Var;
        this.b = ks9Var;
        if (ze4Var instanceof wec) {
            wec wecVar = (wec) ze4Var;
            if (wecVar.a != 0 || wecVar.b != 0) {
                return;
            }
        } else if (ze4Var instanceof zab) {
            if (((zab) ze4Var).a != 0) {
                return;
            }
        } else if (!(ze4Var instanceof jt6) || ((jt6) ze4Var).a.a != 0) {
            return;
        }
        oq3.n("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // defpackage.fu
    public final ooc a(xec xecVar) {
        qoc qocVarA = this.a.a(xecVar);
        sy0 sy0Var = new sy0();
        sy0Var.c = qocVarA;
        sy0Var.d = this.b;
        sy0Var.a = ((long) (qocVarA.q() + qocVarA.m())) * 1000000;
        sy0Var.b = 0L;
        return sy0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a86)) {
            return false;
        }
        a86 a86Var = (a86) obj;
        return a86Var.a.equals(this.a) && a86Var.b == this.b;
    }

    public final int hashCode() {
        return Long.hashCode(0L) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
