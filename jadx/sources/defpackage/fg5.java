package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fg5 implements a94 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y68 b;

    public /* synthetic */ fg5(y68 y68Var, int i) {
        this.a = i;
        this.b = y68Var;
    }

    @Override // defpackage.a94
    public final void a() {
        int i = this.a;
        y68 y68Var = this.b;
        switch (i) {
            case 0:
                wf5 wf5Var = (wf5) y68Var.getValue();
                if (wf5Var != null) {
                    wf5Var.b.b.c();
                    qkf.c(wf5Var.a, null);
                }
                break;
            case 1:
                if (y68Var != null) {
                    y68Var.setValue(null);
                }
                break;
            default:
                ryc rycVar = (ryc) y68Var.getValue();
                if (rycVar != null && !rycVar.n) {
                    rycVar.n = true;
                    ekb ekbVar = rycVar.r;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    ekb ekbVar2 = rycVar.s;
                    if (ekbVar2 != null) {
                        ekbVar2.cancel(null);
                    }
                    ma5 ma5Var = rycVar.q;
                    if (ma5Var != null) {
                        ma5Var.invoke();
                    }
                    rycVar.q = null;
                    vxc vxcVar = rycVar.i;
                    vxcVar.c = null;
                    vxcVar.b = null;
                    ((l83) rycVar.c.c).invoke(rycVar.a);
                    break;
                }
                break;
        }
    }
}
