package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b28 extends utb implements bb5 {
    public int a;
    public final /* synthetic */ yr b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b28(yr yrVar, double d, double d2, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = yrVar;
        this.c = d;
        this.d = d2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new b28(this.b, this.c, this.d, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((b28) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            Float f = new Float((float) this.c);
            int iN = qr7.n(this.d * 1000.0d);
            if (iN < 1) {
                iN = 1;
            }
            wec wecVarH = uhd.h(iN, 0, oh4.b, 2);
            this.a = 1;
            Object objA = yr.a(this.b, f, wecVarH, null, null, this, 12);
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
