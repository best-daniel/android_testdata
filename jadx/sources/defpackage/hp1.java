package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hp1 extends cp1 {
    public final Function3 e;

    public hp1(Function3 function3, u25 u25Var, lh3 lh3Var, int i, d21 d21Var) {
        super(i, d21Var, lh3Var, u25Var);
        this.e = function3;
    }

    @Override // defpackage.zo1
    public final zo1 i(lh3 lh3Var, int i, d21 d21Var) {
        return new hp1(this.e, this.d, lh3Var, i, d21Var);
    }

    @Override // defpackage.cp1
    public final Object l(x25 x25Var, jf3 jf3Var) {
        Object objD = qkf.d(new ep1(this, x25Var, null), jf3Var);
        return objD == zh3.a ? objD : iic.a;
    }
}
