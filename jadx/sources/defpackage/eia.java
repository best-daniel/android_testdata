package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eia extends utb implements bb5 {
    public int a;
    public final /* synthetic */ gja b;
    public final /* synthetic */ hia c;
    public final /* synthetic */ double d;
    public final /* synthetic */ float e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eia(gja gjaVar, hia hiaVar, double d, float f, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = gjaVar;
        this.c = hiaVar;
        this.d = d;
        this.e = f;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new eia(this.b, this.c, this.d, this.e, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((eia) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            yp3 yp3VarE = m0f.e(new xha(this.b, 6));
            dia diaVar = new dia(this.b, this.c, this.d, this.e);
            this.a = 1;
            Object objCollect = yp3VarE.collect(diaVar, this);
            zh3 zh3Var = zh3.a;
            if (objCollect == zh3Var) {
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
