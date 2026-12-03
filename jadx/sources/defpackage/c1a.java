package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c1a extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ lha c;
    public final /* synthetic */ w10 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1a(lha lhaVar, w10 w10Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = lhaVar;
        this.d = w10Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        w10 w10Var = this.d;
        lha lhaVar = this.c;
        switch (i) {
            case 0:
                return new c1a(lhaVar, w10Var, jf3Var, 0);
            default:
                return new c1a(lhaVar, w10Var, jf3Var, 1);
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
        return ((c1a) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        lha lhaVar = this.c;
        zh3 zh3Var = zh3.a;
        w10 w10Var = this.d;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                u25 u25VarB = k1f.b(new n73(lhaVar.d, lhaVar, 1));
                lz lzVar = new lz(w10Var, 4);
                this.b = 1;
                Object objCollect = u25VarB.collect(new q60(new mo9(), lzVar, 4), this);
                if (objCollect != zh3Var) {
                    objCollect = iicVar;
                }
                return objCollect == zh3Var ? zh3Var : iicVar;
            default:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                u25 u25VarB2 = k1f.b(new p93(lhaVar.d, w10Var.o0.j, new cg3(lhaVar, null, 1), 1));
                lz lzVar2 = new lz(w10Var, 5);
                this.b = 1;
                return u25VarB2.collect(lzVar2, this) == zh3Var ? zh3Var : iicVar;
        }
    }
}
