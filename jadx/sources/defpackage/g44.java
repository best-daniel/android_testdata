package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g44 extends mv6 implements bb5 {
    public final /* synthetic */ n98 a;
    public final /* synthetic */ l44 b;
    public final /* synthetic */ a9a c;
    public final /* synthetic */ SnapshotStateList d;
    public final /* synthetic */ k44 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g44(n98 n98Var, l44 l44Var, c9a c9aVar, SnapshotStateList snapshotStateList, k44 k44Var) {
        super(2);
        this.a = n98Var;
        this.b = l44Var;
        this.c = c9aVar;
        this.d = snapshotStateList;
        this.e = k44Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        qc5 qc5Var;
        n98 n98Var;
        l44 l44Var;
        boolean zG;
        Object objS;
        Composer composer = (Composer) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            qc5 qc5Var2 = (qc5) composer;
            if (qc5Var2.G()) {
                qc5Var2.Y();
            } else {
                qc5Var = (qc5) composer;
                n98Var = this.a;
                boolean zI = qc5Var.i(n98Var);
                l44Var = this.b;
                zG = zI | qc5Var.g(l44Var);
                objS = qc5Var.S();
                if (zG || objS == s43.a) {
                    objS = new gr(2, this.d, n98Var, l44Var);
                    qc5Var.o0(objS);
                }
                xze.c(n98Var, (Function1) objS, qc5Var);
                wkf.a(n98Var, this.c, xse.k(-497631156, new c2(this.e, n98Var), qc5Var), qc5Var, 384);
            }
        } else {
            qc5Var = (qc5) composer;
            n98Var = this.a;
            boolean zI2 = qc5Var.i(n98Var);
            l44Var = this.b;
            zG = zI2 | qc5Var.g(l44Var);
            objS = qc5Var.S();
            if (zG) {
                objS = new gr(2, this.d, n98Var, l44Var);
                qc5Var.o0(objS);
            } else {
                objS = new gr(2, this.d, n98Var, l44Var);
                qc5Var.o0(objS);
            }
            xze.c(n98Var, (Function1) objS, qc5Var);
            wkf.a(n98Var, this.c, xse.k(-497631156, new c2(this.e, n98Var), qc5Var), qc5Var, 384);
        }
        return iic.a;
    }
}
