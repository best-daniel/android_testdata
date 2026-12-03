package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class azb extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b89 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ azb(b89 b89Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = b89Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        b89 b89Var = this.b;
        switch (i) {
            case 0:
                return new azb(b89Var, jf3Var, 0);
            case 1:
                return new azb(b89Var, jf3Var, 1);
            case 2:
                return new azb(b89Var, jf3Var, 2);
            case 3:
                return new azb(b89Var, jf3Var, 3);
            case 4:
                return new azb(b89Var, jf3Var, 4);
            case 5:
                return new azb(b89Var, jf3Var, 5);
            case 6:
                return new azb(b89Var, jf3Var, 6);
            default:
                return new azb(b89Var, jf3Var, 7);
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
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            case 1:
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            case 2:
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            case 3:
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            case 4:
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            case 5:
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            case 6:
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            default:
                ((azb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
        }
        return iicVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        b89 b89Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                b89Var.a();
                break;
            case 1:
                mwc.g(obj);
                b89Var.b();
                break;
            case 2:
                mwc.g(obj);
                b89Var.b();
                break;
            case 3:
                mwc.g(obj);
                b89Var.a();
                break;
            case 4:
                mwc.g(obj);
                b89Var.b();
                break;
            case 5:
                mwc.g(obj);
                b89Var.b();
                break;
            case 6:
                mwc.g(obj);
                b89Var.a();
                break;
            default:
                mwc.g(obj);
                b89Var.b();
                break;
        }
        return iicVar;
    }
}
