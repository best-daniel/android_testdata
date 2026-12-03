package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hr5 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ au5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr5(au5 au5Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = au5Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new hr5(this.b, jf3Var, 0);
            default:
                return new hr5(this.b, jf3Var, 1);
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
                break;
        }
        return ((hr5) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        au5 au5Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                Map map = lx5.k;
                break;
            default:
                mwc.g(obj);
                Map map2 = lx5.k;
                break;
        }
        return hud.m(au5Var.a);
    }
}
