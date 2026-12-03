package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class htc implements ex6 {
    public final ms2 a;
    public final ma5 b;
    public final ma5 c;
    public final ma5 d;
    public etc e;

    public htc(ms2 ms2Var, ma5 ma5Var, ma5 ma5Var2, ma5 ma5Var3) {
        this.a = ms2Var;
        this.b = ma5Var;
        this.c = ma5Var2;
        this.d = ma5Var3;
    }

    @Override // defpackage.ex6
    public final boolean d() {
        return this.e != null;
    }

    @Override // defpackage.ex6
    public final Object getValue() {
        etc etcVar = this.e;
        if (etcVar != null) {
            return etcVar;
        }
        otc otcVar = (otc) this.b.invoke();
        ktc ktcVar = (ktc) this.c.invoke();
        si3 si3Var = (si3) this.d.invoke();
        otcVar.getClass();
        ktcVar.getClass();
        si3Var.getClass();
        ny7 ny7Var = new ny7(otcVar, ktcVar, si3Var);
        ms2 ms2Var = this.a;
        String strF = ms2Var.f();
        if (strF == null) {
            oq3.n("Local and anonymous classes can not be ViewModels");
            return null;
        }
        etc etcVarX = ny7Var.x(ms2Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
        this.e = etcVarX;
        return etcVarX;
    }
}
