package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ar5 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fr5 b;
    public final /* synthetic */ tr5 c;

    public /* synthetic */ ar5(tr5 tr5Var, fr5 fr5Var) {
        this.a = 2;
        this.c = tr5Var;
        this.b = fr5Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        jf3 jf3Var = null;
        iic iicVar = iic.a;
        fr5 fr5Var = this.b;
        tr5 tr5Var = this.c;
        switch (i) {
            case 0:
                vs5 vs5Var = fr5Var.r;
                if (vs5Var != null) {
                    boolean inSight = tr5Var.getInSight();
                    vs5Var.g = inSight;
                    if (vs5Var.e == ts5.a && inSight && !vs5Var.d.isEmpty()) {
                        vs5Var.e = ts5.b;
                        vs5Var.b.invoke();
                    }
                }
                break;
            case 1:
                wye.e(fr5Var.d, null, null, new v83(fr5Var, tr5Var, jf3Var, 27), 3);
                break;
            default:
                jr5 jr5Var = tr5Var.E1;
                if (jr5Var != null) {
                    jr5Var.o.invoke();
                }
                fr5Var.p.f(false);
                wye.e(fr5Var.d, null, null, new m64(fr5Var, jf3Var, 10), 3);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ar5(int i, fr5 fr5Var, tr5 tr5Var) {
        this.a = i;
        this.b = fr5Var;
        this.c = tr5Var;
    }
}
