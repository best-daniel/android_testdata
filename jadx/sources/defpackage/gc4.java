package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gc4 extends t08 implements dw6 {
    public ej C1;
    public bb5 D1;
    public an8 E1;
    public boolean F1;

    @Override // defpackage.t08
    public final void T0() {
        this.F1 = false;
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        p09 p09VarZ = fs7Var.z(j);
        if (!ls7Var.f0() || !this.F1) {
            lr8 lr8Var = (lr8) this.D1.invoke(new xa6((((long) p09VarZ.b) & 4294967295L) | (((long) p09VarZ.a) << 32)), new bd3(j));
            ej ejVar = this.C1;
            zo7 zo7Var = (zo7) lr8Var.a;
            Object obj = lr8Var.b;
            if (!rg6.d(ejVar.e(), zo7Var)) {
                ((tbb) ((y68) ejVar.i)).setValue(zo7Var);
                n78 n78Var = ((bc6) ejVar.e).b;
                boolean zG = n78Var.g();
                if (zG) {
                    try {
                        bj bjVar = (bj) ejVar.m;
                        float fD = ejVar.e().d(obj);
                        if (!Float.isNaN(fD)) {
                            bj.a(bjVar, fD);
                            ejVar.j(null);
                        }
                        ejVar.i(obj);
                        n78Var.h(null);
                    } catch (Throwable th) {
                        n78Var.h(null);
                        throw th;
                    }
                }
                if (!zG) {
                    ejVar.j(obj);
                }
            }
        }
        int i = 0;
        this.F1 = ls7Var.f0() || this.F1;
        return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new fc4(i, ls7Var, this, p09VarZ));
    }
}
