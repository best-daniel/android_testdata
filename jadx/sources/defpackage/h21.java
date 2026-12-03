package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h21 extends ob5 implements Function3 {
    public static final h21 a = new h21(3, l21.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        op1 op1Var;
        l21 l21Var = (l21) obj;
        zra zraVar = (zra) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = l21.d;
        l21Var.getClass();
        op1 op1Var2 = (op1) b50.a.getObjectVolatile(l21Var, l21.C1);
        while (!l21Var.y()) {
            long andIncrement = l21.e.getAndIncrement(l21Var);
            long j = n21.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (op1Var2.d != j2) {
                op1 op1VarI = l21Var.i(j2, op1Var2);
                if (op1VarI == null) {
                    continue;
                } else {
                    op1Var = op1VarI;
                }
            } else {
                op1Var = op1Var2;
            }
            Object objK = l21Var.K(op1Var, i, andIncrement, zraVar);
            op1 op1Var3 = op1Var;
            if (objK == n21.m) {
                if (zraVar == null) {
                    zraVar = null;
                }
                if (zraVar != null) {
                    zraVar.c = op1Var3;
                    zraVar.d = i;
                }
            } else if (objK == n21.o) {
                if (andIncrement < l21Var.t()) {
                    op1Var3.a();
                }
                op1Var2 = op1Var3;
            } else {
                if (objK == n21.n) {
                    oq3.j("unexpected");
                    return null;
                }
                op1Var3.a();
                zraVar.e = objK;
            }
            return iic.a;
        }
        zraVar.e = n21.l;
        return iic.a;
    }
}
