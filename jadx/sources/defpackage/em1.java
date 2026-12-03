package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class em1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dr8 b;

    public /* synthetic */ em1(dr8 dr8Var, int i) {
        this.a = i;
        this.b = dr8Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int iC;
        int i = this.a;
        dr8 dr8Var = this.b;
        switch (i) {
            case 0:
                return Float.valueOf(dr8Var.k() + dr8Var.d.c());
            case 1:
                return Integer.valueOf(dr8Var.m());
            case 2:
                return Integer.valueOf(dr8Var.m());
            case 3:
                return Integer.valueOf(dr8Var.k.a() ? ((obb) dr8Var.r).k() : dr8Var.d.c());
            case 4:
                q58 q58Var = dr8Var.q;
                boolean zA = dr8Var.k.a();
                z71 z71Var = dr8Var.d;
                if (!zA) {
                    iC = z71Var.c();
                } else if (((obb) q58Var).k() != -1) {
                    iC = ((obb) q58Var).k();
                } else {
                    float fAbs = Math.abs(dr8Var.k());
                    p24 p24Var = dr8Var.n;
                    er8 er8Var = fr8.a;
                    if (fAbs >= Math.abs(Math.min(p24Var.k0(56.0f), dr8Var.n() / 2.0f) / dr8Var.n())) {
                        boolean zBooleanValue = ((Boolean) ((tbb) dr8Var.F).getValue()).booleanValue();
                        int i2 = dr8Var.e;
                        iC = zBooleanValue ? i2 + 1 : i2;
                    } else {
                        iC = z71Var.c();
                    }
                }
                return Integer.valueOf(dr8Var.j(iC));
            default:
                return Integer.valueOf(dr8Var.m());
        }
    }
}
