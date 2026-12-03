package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bfb extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bfb(String str, int i, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = i;
        this.d = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        String str = this.d;
        switch (i) {
            case 0:
                bfb bfbVar = new bfb(str, 0, jf3Var);
                bfbVar.c = obj;
                return bfbVar;
            case 1:
                bfb bfbVar2 = new bfb(str, 1, jf3Var);
                bfbVar2.c = obj;
                return bfbVar2;
            case 2:
                bfb bfbVar3 = new bfb(str, 2, jf3Var);
                bfbVar3.c = obj;
                return bfbVar3;
            case 3:
                bfb bfbVar4 = new bfb(str, 3, jf3Var);
                bfbVar4.c = obj;
                return bfbVar4;
            case 4:
                bfb bfbVar5 = new bfb(str, 4, jf3Var);
                bfbVar5.c = obj;
                return bfbVar5;
            default:
                bfb bfbVar6 = new bfb(str, 5, jf3Var);
                bfbVar6.c = obj;
                return bfbVar6;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        peb pebVar = (peb) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((bfb) create(pebVar, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        String str = this.d;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                peb pebVar = (peb) this.c;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    this.c = null;
                    this.b = 1;
                    return pebVar.b(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i2 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                peb pebVar2 = (peb) this.c;
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    this.c = null;
                    this.b = 1;
                    return pebVar2.f(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i3 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                peb pebVar3 = (peb) this.c;
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    this.c = null;
                    this.b = 1;
                    return pebVar3.k(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i4 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                peb pebVar4 = (peb) this.c;
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    this.c = null;
                    this.b = 1;
                    return pebVar4.s(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i5 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                peb pebVar5 = (peb) this.c;
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    this.c = null;
                    this.b = 1;
                    return pebVar5.z(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i6 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                peb pebVar6 = (peb) this.c;
                int i7 = this.b;
                if (i7 == 0) {
                    mwc.g(obj);
                    this.c = null;
                    this.b = 1;
                    return pebVar6.E(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i7 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
