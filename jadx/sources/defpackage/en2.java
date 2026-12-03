package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class en2 extends utb implements bb5 {
    public int a;
    public final /* synthetic */ hn2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en2(hn2 hn2Var, String str, int i, int i2, int i3, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = hn2Var;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new en2(this.b, this.c, this.d, this.e, this.f, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((en2) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        hn2 hn2Var = this.b;
        if (i == 0) {
            mwc.g(obj);
            f22 f22Var = hn2Var.a;
            this.a = 1;
            obj = f22Var.k(this.c, this.d, this.e, this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        wb2 wb2Var = (wb2) obj;
        int i2 = this.f;
        int i3 = hn2Var.v;
        iic iicVar = iic.a;
        if (i2 != i3) {
            return iicVar;
        }
        hn2Var.c(wb2Var);
        return iicVar;
    }
}
