package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz3 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vy3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz3(vy3 vy3Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = vy3Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        vy3 vy3Var = this.b;
        switch (i) {
            case 0:
                return new cz3(vy3Var, jf3Var, 0);
            default:
                return new cz3(vy3Var, jf3Var, 1);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                ((cz3) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            default:
                return ((cz3) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        vy3 vy3Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                zr2 zr2Var = vy3Var.a;
                zr2Var.w(k14.Account);
                zr2Var.A().z();
                zr2Var.L();
                vy3Var.d.a.delete();
                return iic.a;
            default:
                mwc.g(obj);
                zr2 zr2Var2 = vy3Var.a;
                HashMap map = new HashMap();
                qq4 qq4Var = k14.f;
                x2 x2VarK = ksb.k(qq4Var, qq4Var);
                while (x2VarK.hasNext()) {
                    k14 k14Var = (k14) x2VarK.next();
                    tz3 tz3VarG = zr2Var2.G(k14Var);
                    sz3 sz3Var = tz3VarG instanceof sz3 ? (sz3) tz3VarG : null;
                    if (sz3Var != null) {
                        map.put(k14Var, sz3Var.a.a);
                    }
                }
                return map;
        }
    }
}
