package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fl9 extends utb implements bb5 {
    public int a;
    public final /* synthetic */ yr b;
    public final /* synthetic */ double c;
    public final /* synthetic */ f05 d;
    public final /* synthetic */ y68 e;
    public final /* synthetic */ y68 f;
    public final /* synthetic */ bg1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl9(yr yrVar, double d, f05 f05Var, y68 y68Var, y68 y68Var2, bg1 bg1Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = yrVar;
        this.c = d;
        this.d = f05Var;
        this.e = y68Var;
        this.f = y68Var2;
        this.g = bg1Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new fl9(this.b, this.c, this.d, this.e, this.f, this.g, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((fl9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            Float f = new Float((float) this.c);
            fc4 fc4Var = new fc4(15, this.e, this.f, this.g);
            this.a = 1;
            Object objA = yr.a(this.b, f, this.d, null, fc4Var, this, 4);
            zh3 zh3Var = zh3.a;
            if (objA == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }
}
