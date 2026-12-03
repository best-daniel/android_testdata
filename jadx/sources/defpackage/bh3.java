package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bh3 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dh3 b;

    public /* synthetic */ bh3(dh3 dh3Var, int i) {
        this.a = i;
        this.b = dh3Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        mgb mgbVar;
        int i = this.a;
        iic iicVar = iic.a;
        dh3 dh3Var = this.b;
        switch (i) {
            case 0:
                anf.g(dh3Var);
                return iicVar;
            case 1:
                dh3Var.L1.e(true);
                break;
            case 2:
                dh3Var.L1.a(true);
                break;
            case 3:
                dh3Var.L1.c();
                break;
            case 4:
                anf.g(dh3Var);
                return iicVar;
            case 5:
                dh3Var.L1.o();
                break;
            case 6:
                dh3Var.G1.w.b.r.b(dh3Var.M1.e);
                break;
            default:
                t17 t17Var = dh3Var.G1;
                d55 d55Var = dh3Var.N1;
                boolean z = dh3Var.H1;
                if (!t17Var.b()) {
                    d55 d55Var2 = d55.b;
                    d55Var.a();
                } else if (!z && (mgbVar = t17Var.c) != null) {
                    ((d24) mgbVar).b();
                }
                return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}
