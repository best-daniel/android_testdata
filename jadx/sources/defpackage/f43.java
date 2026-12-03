package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f43 extends utb implements bb5 {
    public final /* synthetic */ int a = 0;
    public int b;
    public /* synthetic */ float c;
    public boolean d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f43(g53 g53Var, float f, boolean z, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = g53Var;
        this.c = f;
        this.d = z;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                f43 f43Var = new f43((g43) obj2, jf3Var);
                f43Var.c = ((Number) obj).floatValue();
                return f43Var;
            default:
                return new f43((g53) obj2, this.c, this.d, jf3Var);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((f43) create(Float.valueOf(((Number) obj).floatValue()), (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((f43) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objInvoke;
        int i = this.a;
        zh3 zh3Var = zh3.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                g43 g43Var = (g43) obj2;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    float f = this.c;
                    Object objG = g43Var.a.d.a.g(pta.e);
                    bb5 bb5Var = (bb5) (objG != null ? objG : null);
                    if (bb5Var == null) {
                        throw hh3.s("Required value was null.");
                    }
                    z = ((gia) g43Var.a.d.f(aua.w)).c;
                    if (z) {
                        f = -f;
                    }
                    nh8 nh8Var = new nh8((((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32));
                    this.d = z;
                    this.b = 1;
                    objInvoke = bb5Var.invoke(nh8Var, this);
                    if (objInvoke == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    boolean z2 = this.d;
                    mwc.g(obj);
                    z = z2;
                    objInvoke = obj;
                }
                long j = ((nh8) objInvoke).a;
                return new Float(z ? -Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat((int) (j & 4294967295L)));
            default:
                boolean z3 = this.d;
                g53 g53Var = (g53) obj2;
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                    } else {
                        if (i3 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mwc.g(obj);
                    }
                    if (g53Var.a == z3) {
                        ((tbb) g53Var.d).setValue(Boolean.FALSE);
                    }
                    return iic.a;
                }
                mwc.g(obj);
                yr yrVar = g53Var.c;
                Float f2 = new Float(this.c);
                this.b = 1;
                if (yrVar.g(this, f2) == zh3Var) {
                    return zh3Var;
                }
                yr yrVar2 = g53Var.c;
                Float f3 = new Float(z3 ? 1.0f : 0.0f);
                rib ribVarA = fi2.a.a();
                this.b = 2;
                if (yr.a(yrVar2, f3, ribVarA, null, null, this, 12) == zh3Var) {
                    return zh3Var;
                }
                if (g53Var.a == z3) {
                    ((tbb) g53Var.d).setValue(Boolean.FALSE);
                }
                return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f43(g43 g43Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = g43Var;
    }
}
