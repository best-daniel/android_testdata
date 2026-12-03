package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f24 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h24 b;

    public /* synthetic */ f24(h24 h24Var, int i) {
        this.a = i;
        this.b = h24Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        h24 h24Var = this.b;
        switch (i) {
            case 0:
                xw9 xw9Var = (xw9) ijf.d(h24Var, bx9.a);
                gp gpVar = h24Var.I1;
                if (xw9Var == null) {
                    if (gpVar != null) {
                        h24Var.b1(gpVar);
                    }
                    h24Var.I1 = null;
                } else if (gpVar == null) {
                    g24 g24Var = new g24(h24Var, 0);
                    f24 f24Var = new f24(h24Var, 1);
                    r58 r58Var = h24Var.E1;
                    boolean z = h24Var.F1;
                    float f = h24Var.G1;
                    wec wecVar = cx9.a;
                    gp gpVar2 = new gp(r58Var, z, f, g24Var, f24Var);
                    h24Var.a1(gpVar2);
                    h24Var.I1 = gpVar2;
                }
                return iic.a;
            default:
                return fjf.a;
        }
    }
}
