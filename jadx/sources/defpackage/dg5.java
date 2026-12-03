package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dg5 implements ma5 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ y68 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dg5(y68 y68Var, boolean z) {
        this.b = y68Var;
        this.c = z;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        boolean z = this.c;
        y68 y68Var = this.b;
        switch (i) {
            case 0:
                wf5 wf5Var = (wf5) y68Var.getValue();
                if (!z) {
                    if (wf5Var != null) {
                        wf5Var.b.b.c();
                        qkf.c(wf5Var.a, null);
                    }
                } else if (wf5Var != null && wf5Var.c) {
                    wf5Var.b.b.c();
                    qkf.c(wf5Var.a, null);
                    y68Var.setValue(null);
                }
                break;
            default:
                y68Var.setValue(Boolean.valueOf(z));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ dg5(boolean z, y68 y68Var) {
        this.c = z;
        this.b = y68Var;
    }
}
