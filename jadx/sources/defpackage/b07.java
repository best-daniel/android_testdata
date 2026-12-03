package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b07 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c07 b;

    public /* synthetic */ b07(c07 c07Var, int i) {
        this.a = i;
        this.b = c07Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        c07 c07Var = this.b;
        switch (i) {
            case 0:
                return Float.valueOf(c07Var.D1.c());
            case 1:
                return Float.valueOf(c07Var.D1.e());
            default:
                return Float.valueOf(c07Var.D1.b() - c07Var.D1.d());
        }
    }
}
