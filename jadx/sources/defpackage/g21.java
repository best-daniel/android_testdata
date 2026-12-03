package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g21 implements uvc {
    public Object a = n21.p;
    public ji1 b;
    public final /* synthetic */ l21 c;

    public g21(l21 l21Var) {
        this.c = l21Var;
    }

    @Override // defpackage.uvc
    public final void a(gra graVar, int i) {
        ji1 ji1Var = this.b;
        if (ji1Var != null) {
            ji1Var.a(graVar, i);
        }
    }

    public final Object b(kf3 kf3Var) throws Throwable {
        op1 op1VarI;
        Boolean bool;
        Object obj = this.a;
        boolean z = true;
        if (obj == n21.p || obj == n21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l21.Y;
            l21 l21Var = this.c;
            op1 op1Var = (op1) atomicReferenceFieldUpdater.get(l21Var);
            while (!l21Var.y()) {
                long andIncrement = l21.e.getAndIncrement(l21Var);
                long j = n21.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (op1Var.d != j2) {
                    op1VarI = l21Var.i(j2, op1Var);
                    if (op1VarI == null) {
                        continue;
                    }
                } else {
                    op1VarI = op1Var;
                }
                Object objK = l21Var.K(op1VarI, i, andIncrement, null);
                ee eeVar = n21.m;
                sq2 sq2Var = null;
                if (objK == eeVar) {
                    oq3.j("unreachable");
                    return null;
                }
                ee eeVar2 = n21.o;
                if (objK == eeVar2) {
                    if (andIncrement < l21Var.t()) {
                        op1VarI.a();
                    }
                    op1Var = op1VarI;
                } else {
                    if (objK == n21.n) {
                        l21 l21Var2 = this.c;
                        ji1 ji1VarE = s2f.e(kxe.j(kf3Var));
                        try {
                            this.b = ji1VarE;
                            Object objK2 = l21Var2.K(op1VarI, i, andIncrement, this);
                            Function1 function1 = l21Var2.b;
                            if (objK2 != eeVar) {
                                if (objK2 == eeVar2) {
                                    if (andIncrement < l21Var2.t()) {
                                        op1VarI.a();
                                    }
                                    op1 op1Var2 = (op1) l21.Y.get(l21Var2);
                                    while (true) {
                                        if (l21Var2.y()) {
                                            ji1 ji1Var = this.b;
                                            ji1Var.getClass();
                                            this.b = null;
                                            this.a = n21.l;
                                            Throwable thN = l21Var.n();
                                            if (thN != null) {
                                                ji1Var.resumeWith(new ev9(thN));
                                                break;
                                            }
                                            ji1Var.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = l21.e.getAndIncrement(l21Var2);
                                        long j3 = n21.b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (op1Var2.d != j4) {
                                            op1 op1VarI2 = l21Var2.i(j4, op1Var2);
                                            if (op1VarI2 != null) {
                                                op1Var2 = op1VarI2;
                                            }
                                        }
                                        Object objK3 = l21Var2.K(op1Var2, i2, andIncrement2, this);
                                        if (objK3 == n21.m) {
                                            a(op1Var2, i2);
                                            break;
                                        }
                                        if (objK3 == n21.o) {
                                            if (andIncrement2 < l21Var2.t()) {
                                                op1Var2.a();
                                            }
                                        } else {
                                            if (objK3 == n21.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            op1Var2.a();
                                            this.a = objK3;
                                            this.b = null;
                                            bool = Boolean.TRUE;
                                            if (function1 != null) {
                                                sq2Var = new sq2(2, function1, objK3);
                                            }
                                        }
                                    }
                                } else {
                                    op1VarI.a();
                                    this.a = objK2;
                                    this.b = null;
                                    bool = Boolean.TRUE;
                                    if (function1 != null) {
                                        sq2Var = new sq2(2, function1, objK2);
                                    }
                                }
                                ji1VarE.k(bool, sq2Var);
                                break;
                            }
                            a(op1VarI, i);
                            return ji1VarE.s();
                        } catch (Throwable th) {
                            ji1VarE.B();
                            throw th;
                        }
                    }
                    op1VarI.a();
                    this.a = objK;
                }
            }
            this.a = n21.l;
            Throwable thN2 = l21Var.n();
            if (thN2 != null) {
                int i3 = xjb.a;
                throw thN2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final Object c() throws Throwable {
        Object obj = this.a;
        ee eeVar = n21.p;
        if (obj == eeVar) {
            oq3.j("`hasNext()` has not been invoked");
            return null;
        }
        this.a = eeVar;
        if (obj != n21.l) {
            return obj;
        }
        Throwable thQ = this.c.q();
        int i = xjb.a;
        throw thQ;
    }
}
