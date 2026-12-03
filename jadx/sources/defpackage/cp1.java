package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cp1 extends zo1 {
    public final u25 d;

    public cp1(int i, d21 d21Var, lh3 lh3Var, u25 u25Var) {
        super(lh3Var, i, d21Var);
        this.d = u25Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[RETURN] */
    @Override // defpackage.zo1, defpackage.u25
    public final Object collect(x25 x25Var, jf3 jf3Var) {
        Object objCollect;
        int i = this.b;
        zh3 zh3Var = zh3.a;
        if (i == -3) {
            lh3 context = jf3Var.getContext();
            Boolean bool = Boolean.FALSE;
            mh3 mh3Var = new mh3(0);
            lh3 lh3Var = this.a;
            lh3 lh3VarPlus = !((Boolean) lh3Var.fold(bool, mh3Var)).booleanValue() ? context.plus(lh3Var) : mkf.p(context, lh3Var, false);
            if (rg6.d(lh3VarPlus, context)) {
                Object objL = l(x25Var, jf3Var);
                if (objL == zh3Var) {
                    return objL;
                }
            } else {
                mm5 mm5Var = mm5.E1;
                if (rg6.d(lh3VarPlus.get(mm5Var), context.get(mm5Var))) {
                    lh3 context2 = jf3Var.getContext();
                    if (!(x25Var instanceof qua) && !(x25Var instanceof nf8)) {
                        x25Var = new xi(x25Var, context2);
                    }
                    Object objC = y3f.c(lh3VarPlus, x25Var, gof.d(lh3VarPlus), new gk1(this, null, 3), jf3Var);
                    if (objC == zh3Var) {
                        return objC;
                    }
                } else {
                    objCollect = super.collect(x25Var, jf3Var);
                    if (objCollect == zh3Var) {
                        return objCollect;
                    }
                }
            }
        } else {
            objCollect = super.collect(x25Var, jf3Var);
            if (objCollect == zh3Var) {
                return objCollect;
            }
        }
        return iic.a;
    }

    @Override // defpackage.zo1
    public final Object h(wa9 wa9Var, jf3 jf3Var) {
        Object objL = l(new qua(wa9Var), jf3Var);
        return objL == zh3.a ? objL : iic.a;
    }

    public abstract Object l(x25 x25Var, jf3 jf3Var);

    @Override // defpackage.zo1
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
