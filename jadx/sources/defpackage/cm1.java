package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cm1 implements x25 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nm1 b;

    public /* synthetic */ cm1(nm1 nm1Var, int i) {
        this.a = i;
        this.b = nm1Var;
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        int i = this.a;
        iic iicVar = iic.a;
        nm1 nm1Var = this.b;
        switch (i) {
            case 0:
                if (((hb6) obj) instanceof cc4) {
                    nm1Var.g();
                }
                break;
            case 1:
                ((Number) obj).floatValue();
                nm1Var.j();
                break;
            default:
                ((Number) obj).floatValue();
                if (((Boolean) ((tbb) nm1Var.o).getValue()).booleanValue()) {
                    nm1Var.g();
                    tm1 tm1Var = nm1Var.h;
                    if (tm1Var != null) {
                        tm1Var.j();
                    }
                    dr8 dr8Var = nm1Var.a;
                    om1 om1Var = nm1Var.r;
                    dr8Var.r(om1Var != null ? om1Var.b : nm1Var.b(), 0.0f);
                }
                break;
        }
        return iicVar;
    }
}
