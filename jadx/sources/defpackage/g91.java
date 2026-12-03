package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g91 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ i71 c;
    public final /* synthetic */ ny7 d;
    public final /* synthetic */ h91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g91(i71 i71Var, ny7 ny7Var, h91 h91Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = i71Var;
        this.d = ny7Var;
        this.e = h91Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new g91(this.c, this.d, this.e, jf3Var, 0);
            default:
                return new g91(this.c, this.d, this.e, jf3Var, 1);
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
        return ((g91) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        h91 h91Var = this.e;
        ny7 ny7Var = this.d;
        i71 i71Var = this.c;
        zh3 zh3Var = zh3.a;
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
                yo1 yo1VarC = i71Var.c();
                f91 f91Var = new f91(ny7Var, h91Var, 0);
                this.b = 1;
                return yo1VarC.collect(f91Var, this) == zh3Var ? zh3Var : iicVar;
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
                yo1 yo1VarS = i71Var.s();
                f91 f91Var2 = new f91(ny7Var, h91Var, 1);
                this.b = 1;
                return yo1VarS.collect(f91Var2, this) == zh3Var ? zh3Var : iicVar;
        }
    }
}
