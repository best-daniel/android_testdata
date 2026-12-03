package defpackage;

import com.pickle.client.app.auth.LoginSessionRequestError;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cw extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public double c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw(double d, Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = d;
        this.d = obj;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                return new cw((ew) obj2, jf3Var);
            case 1:
                return new cw(this.c, (px1) obj2, jf3Var, 1);
            case 2:
                return new cw(this.c, (vd2) obj2, jf3Var, 2);
            case 3:
                return new cw((yr) obj2, this.c, jf3Var, 3);
            case 4:
                return new cw(this.c, (c89) obj2, jf3Var, 4);
            default:
                return new cw((tfb) obj2, this.c, jf3Var, 5);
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((cw) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws LoginSessionRequestError {
        double dDoubleValue;
        Object objG;
        int i = this.a;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                ew ewVar = (ew) obj2;
                t6 t6Var = ewVar.g;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    lr8 lr8Var = ewVar.q;
                    if (lr8Var != null) {
                        String str = (String) lr8Var.a;
                        if (((Number) t6Var.invoke()).doubleValue() < ((Number) lr8Var.b).doubleValue()) {
                            return str;
                        }
                    }
                    dDoubleValue = ((Number) t6Var.invoke()).doubleValue();
                    hj7 hj7Var = ewVar.a;
                    this.c = dDoubleValue;
                    this.b = 1;
                    objG = hj7Var.g(this);
                    if (objG == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dDoubleValue = this.c;
                    mwc.g(obj);
                    objG = obj;
                }
                y20 y20Var = (y20) objG;
                ewVar.q = new lr8(y20Var.a, new Double((dDoubleValue + ((double) y20Var.b)) - 60.0d));
                return y20Var.a;
            case 1:
                px1 px1Var = (px1) obj2;
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    double d = this.c;
                    this.b = 1;
                    nf4 nf4Var = c28.a;
                    Object objG2 = wye.g((lh3) sq.A1.getValue(), new z18(d, null), this);
                    if (objG2 != zh3Var) {
                        objG2 = iicVar;
                    }
                    if (objG2 == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                if (!px1Var.i() || px1Var.h()) {
                    return iicVar;
                }
                px1Var.n = false;
                lha lhaVar = px1Var.b.r0;
                ArrayList arrayListA = lhaVar.A();
                qea qeaVar = qea.b;
                if (!arrayListA.contains(qeaVar)) {
                    lha.P(lhaVar, qeaVar, null, null, 6);
                }
                px1Var.p(false);
                px1Var.o(false);
                px1Var.n(false);
                px1Var.q(false);
                px1Var.b();
                return iicVar;
            case 2:
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    long j = (long) (this.c * 1000.0d);
                    this.b = 1;
                    if (zmf.d(j, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i4 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                ((tbb) ((vd2) obj2).c).setValue(null);
                return iicVar;
            case 3:
                int i5 = this.b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                Float f = new Float((float) this.c);
                rib ribVarA = fi2.a.a();
                this.b = 1;
                return yr.a((yr) obj2, f, ribVarA, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
            case 4:
                c89 c89Var = (c89) obj2;
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    long j2 = (long) (this.c * 1000.0d);
                    this.b = 1;
                    if (zmf.d(j2, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i6 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                if (c89Var.b()) {
                    return iicVar;
                }
                ((tbb) c89Var.c).setValue(Boolean.FALSE);
                return iicVar;
            default:
                tfb tfbVar = (tfb) obj2;
                int i7 = this.b;
                if (i7 == 0) {
                    mwc.g(obj);
                    d6 d6Var = tfbVar.k;
                    Double d2 = new Double(this.c);
                    this.b = 1;
                    if (d6Var.invoke(d2, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i7 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                tfbVar.T = null;
                tfbVar.B(tfbVar.Q);
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(ew ewVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 0;
        this.d = ewVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw(Object obj, double d, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.c = d;
    }
}
