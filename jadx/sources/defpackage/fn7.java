package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fn7 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ mz9 b;

    public /* synthetic */ fn7(mz9 mz9Var, int i) {
        this.a = i;
        this.b = mz9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ma5
    public final Object invoke() {
        v1b v1bVar;
        p73 p73Var;
        p73 p73Var2;
        String str;
        int i = this.a;
        rz9 rz9Var = rz9.a;
        int i2 = 0;
        int i3 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        iic iicVar = iic.a;
        mz9 mz9Var = this.b;
        switch (i) {
            case 0:
                if (!rg6.d(mz9Var.p.a.getValue(), rz9Var) || (v1bVar = mz9Var.d) == null) {
                    return null;
                }
                return v1bVar.d;
            case 1:
                mz9Var.i();
                return iicVar;
            case 2:
                mz9Var.l();
                return iicVar;
            case 3:
                wye.e(mz9Var.b, null, null, new jz9(mz9Var, objArr == true ? 1 : 0, i2), 3);
                return iicVar;
            case 4:
                wye.e(mz9Var.b, null, null, new jz9(mz9Var, objArr2 == true ? 1 : 0, i3), 3);
                return iicVar;
            case 5:
                mz9Var.i = null;
                w10 w10Var = mz9Var.a;
                w10Var.D(g00.a);
                g8 g8Var = mz9Var.c;
                if (rg6.d(g8Var != null ? g8Var.a : null, w10Var.h())) {
                    v1b v1bVar2 = mz9Var.d;
                    if (v1bVar2 != null && (p73Var = v1bVar2.d) != null) {
                        p73Var.M = true;
                        v0b v0bVar = p73Var.O;
                        v0bVar.h = false;
                        v0bVar.n.b(new sza(true, v0bVar.g));
                    }
                } else {
                    mz9Var.i();
                }
                return iicVar;
            case 6:
                mz9Var.a.E(h00.a);
                v1b v1bVar3 = mz9Var.d;
                if (v1bVar3 != null && (p73Var2 = v1bVar3.d) != null) {
                    p73Var2.M = true;
                    v0b v0bVar2 = p73Var2.O;
                    v0bVar2.h = false;
                    v0bVar2.n.b(new sza(true, v0bVar2.g));
                }
                return iicVar;
            case 7:
                mz9Var.a.D(g00.c);
                return iicVar;
            case 8:
                mz9Var.n();
                return iicVar;
            case 9:
                mz9Var.a.E(h00.c);
                return iicVar;
            case 10:
                mz9Var.n();
                return iicVar;
            case 11:
                mz9Var.n();
                return iicVar;
            case 12:
                mz9Var.k();
                return iicVar;
            case 13:
                mz9Var.l();
                return iicVar;
            case 14:
                mz9Var.l();
                return iicVar;
            case 15:
                mz9Var.k();
                return iicVar;
            case 16:
                return Boolean.valueOf(rg6.d(mz9Var.p.a.getValue(), rz9Var));
            case 17:
                mz9Var.l();
                return iicVar;
            case 18:
                mz9Var.r();
                return iicVar;
            case 19:
                mz9Var.p();
                return iicVar;
            case 20:
                g8 g8Var2 = mz9Var.c;
                if (g8Var2 == null || (str = ((x7) g8Var2.h.a.getValue()).e) == null) {
                    str = "";
                }
                return tn6.c(str);
            case 21:
                mz9Var.p();
                return iicVar;
            default:
                mz9Var.p();
                return iicVar;
        }
    }
}
