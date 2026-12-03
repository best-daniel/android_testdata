package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class br8 extends utb implements bb5 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ dr8 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;
    public final /* synthetic */ fu f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br8(dr8 dr8Var, int i, float f, fu fuVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = dr8Var;
        this.d = i;
        this.e = f;
        this.f = fuVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        br8 br8Var = new br8(this.c, this.d, this.e, this.f, jf3Var);
        br8Var.b = obj;
        return br8Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((br8) create((fja) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        fja fjaVar = (fja) this.b;
        dr8 dr8Var = this.c;
        iv3 iv3Var = new iv3(fjaVar, dr8Var);
        this.a = 1;
        er8 er8Var = fr8.a;
        int i2 = this.d;
        ((obb) dr8Var.q).m(dr8Var.j(new Integer(i2).intValue()));
        boolean z = i2 > dr8Var.e;
        int i3 = (((qs7) jv2.W(dr8Var.l().a)).a - dr8Var.e) + 1;
        if (((z && i2 > ((qs7) jv2.W(dr8Var.l().a)).a) || (!z && i2 < dr8Var.e)) && Math.abs(i2 - dr8Var.e) >= 3) {
            int i4 = dr8Var.e;
            if (z) {
                int i5 = i2 - i3;
                if (i5 >= i4) {
                    i4 = i5;
                }
            } else {
                int i6 = i3 + i2;
                if (i6 <= i4) {
                    i4 = i6;
                }
            }
            float fO = dr8Var.o();
            dr8Var.u(fO == 0.0f ? 0.0f : 0.0f / fO, i4, true);
        }
        Object objC = m6f.c(0.0f, ((int) (pj1.e(fpd.e(dr8Var) + ((long) qr7.o(((dr8Var.o() * (i2 - dr8Var.d.c())) - (dr8Var.k() * dr8Var.o())) + 0.0f)), dr8Var.h, dr8Var.g) - fpd.e(dr8Var))) + this.e, this.f, new zv3(27, new lo9(), iv3Var), this, 4);
        zh3 zh3Var = zh3.a;
        if (objC != zh3Var) {
            objC = iicVar;
        }
        return objC == zh3Var ? zh3Var : iicVar;
    }
}
