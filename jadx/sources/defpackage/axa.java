package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class axa implements l8 {
    public final exa a;
    public final ny7 b;
    public final String c;

    static {
        List list = exa.k;
    }

    public axa(exa exaVar, ny7 ny7Var, String str) {
        exaVar.getClass();
        ny7Var.getClass();
        str.getClass();
        this.a = exaVar;
        this.b = ny7Var;
        this.c = str;
    }

    @Override // defpackage.l8
    public final Object a(r7 r7Var, jf3 jf3Var) {
        ny7 ny7Var = this.b;
        ny7Var.getClass();
        String str = this.c;
        str.getClass();
        lr8 lr8Var = (lr8) ny7Var.c;
        if (rg6.d(lr8Var != null ? (String) lr8Var.a : null, str)) {
            ny7Var.c = null;
            ny7Var.E();
        }
        exa exaVar = this.a;
        zw9 zw9VarB = exaVar.b(str);
        if (zw9VarB != null) {
            exaVar.h = null;
            exaVar.i.setValue(null);
            ((vwa) zw9VarB.c).e();
            u67 u67Var = (u67) zw9VarB.b;
            wye.e(((exa) u67Var.i).g, null, null, new cr9(u67Var, null, 5), 3);
        }
        return wye.e(exaVar.g, null, null, new cr9(exaVar, str, (jf3) null, 6), 3).join(jf3Var);
    }
}
