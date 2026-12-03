package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ak2 implements ma5 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ cl2 c;
    public final /* synthetic */ nc6 d;
    public final /* synthetic */ y68 e;
    public final /* synthetic */ y68 f;

    public /* synthetic */ ak2(boolean z, cl2 cl2Var, nc6 nc6Var, y68 y68Var, y68 y68Var2) {
        this.b = z;
        this.c = cl2Var;
        this.d = nc6Var;
        this.e = y68Var;
        this.f = y68Var2;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.f;
        y68 y68Var2 = this.e;
        nc6 nc6Var = this.d;
        cl2 cl2Var = this.c;
        boolean z = this.b;
        switch (i) {
            case 0:
                if (!z) {
                    zk2.v(nc6Var, cl2Var, y68Var2);
                }
                if (((Boolean) y68Var.getValue()).booleanValue() && z) {
                    y68Var.setValue(Boolean.FALSE);
                    nc6Var.w0.invoke();
                }
                break;
            default:
                if (z) {
                    tm2 tm2Var = (tm2) jv2.P(cl2Var.i());
                    String str = tm2Var != null ? tm2Var.a : null;
                    if (!((Boolean) y68Var2.getValue()).booleanValue() || !rg6.d((String) y68Var.getValue(), str)) {
                        y68Var2.setValue(Boolean.TRUE);
                        y68Var.setValue(str);
                        nc6Var.A.invoke();
                    }
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ak2(boolean z, nc6 nc6Var, cl2 cl2Var, y68 y68Var, y68 y68Var2) {
        this.b = z;
        this.d = nc6Var;
        this.c = cl2Var;
        this.e = y68Var;
        this.f = y68Var2;
    }
}
