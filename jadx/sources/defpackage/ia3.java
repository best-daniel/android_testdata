package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ia3 extends utb implements Function1 {
    public final /* synthetic */ int a = 0;
    public int b;
    public final /* synthetic */ int c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia3(int i, p73 p73Var, jf3 jf3Var, bca bcaVar, String str) {
        super(1, jf3Var);
        this.d = bcaVar;
        this.c = i;
        this.e = p73Var;
        this.f = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                p73 p73Var = (p73) obj2;
                return new ia3(this.c, p73Var, jf3Var, (bca) this.d, (String) obj);
            default:
                return new ia3((mz3) obj2, this.c, (wu5) obj, jf3Var);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        jf3 jf3Var = (jf3) obj;
        switch (i) {
            case 0:
                break;
        }
        return ((ia3) create(jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x0142  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object objU;
        String str;
        vy3 vy3VarW;
        Object objG;
        ny3 ny3Var;
        ekb ekbVar;
        int i = this.a;
        int i2 = 4;
        zh3 zh3Var = zh3.a;
        Object obj2 = this.e;
        Object obj3 = this.f;
        jf3 jf3Var = null;
        switch (i) {
            case 0:
                String str2 = (String) obj3;
                bca bcaVar = (bca) this.d;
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
                        objU = obj;
                    }
                    str = (String) objU;
                    if (str == null) {
                        return str;
                    }
                    bcaVar.b(this.c, new ad2(str2, 14));
                    return str;
                }
                mwc.g(obj);
                vwa vwaVar = bcaVar.b;
                this.b = 1;
                if (vwaVar.k(this) == zh3Var) {
                    return zh3Var;
                }
                fa3 fa3Var = new fa3((p73) obj2, str2, jf3Var, i2);
                this.b = 2;
                objU = eb3.U(fa3Var, this);
                if (objU == zh3Var) {
                    return zh3Var;
                }
                str = (String) objU;
                if (str == null) {
                    return str;
                }
                bcaVar.b(this.c, new ad2(str2, 14));
                return str;
            default:
                wu5 wu5Var = (wu5) obj3;
                mz3 mz3Var = (mz3) obj2;
                int i4 = this.b;
                int i5 = this.c;
                jf3 jf3Var2 = null;
                iic iicVar = iic.a;
                try {
                    if (i4 == 0) {
                        mwc.g(obj);
                        vy3VarW = mz3Var.w();
                        if (i5 == mz3Var.O && wu5Var.a.equals(mz3Var.e.invoke())) {
                            fv3 fv3Var = q84.a;
                            ut3 ut3Var = ut3.c;
                            vp3 vp3Var = new vp3(vy3VarW, wu5Var, jf3Var2, i2);
                            this.d = vy3VarW;
                            this.b = 1;
                            if (wye.g(ut3Var, vp3Var, this) == zh3Var) {
                                return zh3Var;
                            }
                        }
                        return iicVar;
                    }
                    if (i4 == 1) {
                        vy3VarW = (vy3) this.d;
                        mwc.g(obj);
                    } else {
                        if (i4 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mwc.g(obj);
                        objG = obj;
                    }
                    ny3Var = (ny3) objG;
                    if (i5 == mz3Var.O) {
                        mz3Var.R = ny3Var.a.a;
                        if (((cy2) mz3Var.j.getValue()).a == k14.Public) {
                            ekbVar = mz3Var.v;
                            if (ekbVar != null) {
                                ekbVar.cancel(null);
                            }
                            ekb ekbVarE = wye.e(mz3Var.c, null, bi3.b, new a8(mz3Var, ny3Var, i5, jf3Var2, 5), 1);
                            mz3Var.v = ekbVarE;
                            ekbVarE.start();
                        }
                    }
                    return iicVar;
                    vy3 vy3Var = vy3VarW;
                    fy3 fy3Var = vy3Var.c;
                    if (mz3Var.R == null && !mz3Var.S && fy3Var != null && wu5Var.b.equals(fy3Var.a)) {
                        String str3 = (String) mz3Var.b.invoke();
                        fv3 fv3Var2 = q84.a;
                        ut3 ut3Var2 = ut3.c;
                        d70 d70Var = new d70(fy3Var, wu5Var, vy3Var, mz3Var, str3, null, 5);
                        this.d = null;
                        this.b = 2;
                        objG = wye.g(ut3Var2, d70Var, this);
                        if (objG == zh3Var) {
                            return zh3Var;
                        }
                        ny3Var = (ny3) objG;
                        if (i5 == mz3Var.O) {
                            mz3Var.R = ny3Var.a.a;
                            if (((cy2) mz3Var.j.getValue()).a == k14.Public) {
                                ekbVar = mz3Var.v;
                                if (ekbVar != null) {
                                    ekbVar.cancel(null);
                                }
                                ekb ekbVarE2 = wye.e(mz3Var.c, null, bi3.b, new a8(mz3Var, ny3Var, i5, jf3Var2, 5), 1);
                                mz3Var.v = ekbVarE2;
                                ekbVarE2.start();
                            }
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    String message = e2.getMessage();
                    if (message == null) {
                        message = e2.toString();
                    }
                    if (message != null && !mz3Var.V) {
                        mz3Var.V = true;
                        mz3Var.U = message;
                    }
                }
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia3(mz3 mz3Var, int i, wu5 wu5Var, jf3 jf3Var) {
        super(1, jf3Var);
        this.e = mz3Var;
        this.c = i;
        this.f = wu5Var;
    }
}
