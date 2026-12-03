package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ed2 implements ma5 {
    public final /* synthetic */ f22 a;
    public final /* synthetic */ uc2 b;
    public final /* synthetic */ y68 c;

    public ed2(f22 f22Var, uc2 uc2Var, y68 y68Var) {
        this.a = f22Var;
        this.b = uc2Var;
        this.c = y68Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        f22 f22Var = this.a;
        sf2 sf2VarG = b9f.g(f22Var.e().c, this.b, bn4.a);
        if (sf2VarG != null) {
            f22Var.c();
            this.c.setValue(sf2VarG);
        }
        return iic.a;
    }
}
