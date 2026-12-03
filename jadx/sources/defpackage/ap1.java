package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class ap1 extends zo1 {
    public final /* synthetic */ int d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap1(Object obj, lh3 lh3Var, int i, d21 d21Var, int i2) {
        super(lh3Var, i, d21Var);
        this.d = i2;
        this.e = obj;
    }

    @Override // defpackage.zo1
    public Object h(wa9 wa9Var, jf3 jf3Var) {
        int i = this.d;
        iic iicVar = iic.a;
        Object obj = this.e;
        switch (i) {
            case 0:
                Object objInvoke = ((bb5) obj).invoke(wa9Var, jf3Var);
                return objInvoke == zh3.a ? objInvoke : iicVar;
            default:
                qua quaVar = new qua(wa9Var);
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    wye.e(wa9Var, null, null, new gk1((u25) it.next(), quaVar, null, 4), 3);
                }
                return iicVar;
        }
    }

    @Override // defpackage.zo1
    public zo1 i(lh3 lh3Var, int i, d21 d21Var) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                return new ap1((bb5) obj, lh3Var, i, d21Var, 0);
            default:
                return new ap1((Iterable) obj, lh3Var, i, d21Var, 1);
        }
    }

    @Override // defpackage.zo1
    public wo1 k(xh3 xh3Var) throws Throwable {
        switch (this.d) {
            case 1:
                bb5 gk1Var = new gk1(this, null, 2);
                wa9 wa9Var = new wa9(mkf.z(xh3Var, this.a), a4f.a(this.b, d21.a, null, 4));
                wa9Var.i0(bi3.a, wa9Var, gk1Var);
                return wa9Var;
            default:
                return super.k(xh3Var);
        }
    }

    @Override // defpackage.zo1
    public String toString() {
        switch (this.d) {
            case 0:
                return "block[" + ((bb5) this.e) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }
}
