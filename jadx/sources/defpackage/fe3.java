package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fe3 extends utb implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 0;
    public int b;
    public final /* synthetic */ long c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe3(o19 o19Var, String str, long j, p5c p5cVar, l3c l3cVar, qh8 qh8Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = o19Var;
        this.e = str;
        this.c = j;
        this.f = p5cVar;
        this.g = l3cVar;
        this.X = qh8Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.X;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (i) {
            case 0:
                fe3 fe3Var = new fe3((njc) obj5, (he3) obj4, (mz0) obj3, this.c, (dm6) obj2, jf3Var);
                fe3Var.d = obj;
                return fe3Var;
            default:
                return new fe3((o19) this.d, (String) obj5, this.c, (p5c) obj4, (l3c) obj3, (qh8) obj2, jf3Var);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((fe3) create((xja) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((fe3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object objG;
        int i = this.a;
        Object obj2 = this.f;
        zh3 zh3Var = zh3.a;
        Object obj3 = this.g;
        Object obj4 = this.e;
        Object obj5 = this.X;
        iic iicVar = iic.a;
        jf3 jf3Var = null;
        switch (i) {
            case 0:
                mz0 mz0Var = (mz0) obj3;
                he3 he3Var = (he3) obj2;
                njc njcVar = (njc) obj4;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    xja xjaVar = (xja) this.d;
                    njcVar.e = he3Var.a1(mz0Var, this.c);
                    dz dzVar = new dz(he3Var, njcVar, (dm6) obj5, xjaVar);
                    jl2 jl2Var = new jl2(8, he3Var, njcVar, mz0Var);
                    this.b = 1;
                    if (njcVar.a(dzVar, jl2Var, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iicVar;
            default:
                qh8 qh8Var = (qh8) obj5;
                String str = (String) obj4;
                l3c l3cVar = (l3c) obj3;
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    o19 o19Var = (o19) this.d;
                    this.b = 1;
                    o19Var.getClass();
                    if (str.length() == 0) {
                        objG = null;
                    } else {
                        long j = this.c;
                        if (p5c.c(j)) {
                            objG = null;
                        } else {
                            objG = wye.g(o19Var.a, new er5(o19Var, new n19(str, j, o19Var, null), jf3Var, 17), this);
                        }
                    }
                    if (objG == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                    objG = obj;
                }
                p5c p5cVar = (p5c) objG;
                if (p5cVar != null) {
                    long j2 = p5cVar.a;
                    long jD = faf.d(qh8Var.transformedToOriginal((int) (j2 >> 32)), qh8Var.transformedToOriginal((int) (j2 & 4294967295L)));
                    if (!p5c.a((p5c) obj2, jD) && rg6.d(l3cVar.l().a.b, str) && qh8Var == l3cVar.b) {
                        l3cVar.c.invoke(l3c.b(l3cVar.l().a, jD));
                        l3cVar.w = new p5c(jD);
                    }
                }
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe3(njc njcVar, he3 he3Var, mz0 mz0Var, long j, dm6 dm6Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = njcVar;
        this.f = he3Var;
        this.g = mz0Var;
        this.c = j;
        this.X = dm6Var;
    }
}
