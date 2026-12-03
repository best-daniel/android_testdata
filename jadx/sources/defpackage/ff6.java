package defpackage;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ff6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rd6 b;
    public final /* synthetic */ iz2 c;

    public /* synthetic */ ff6(rd6 rd6Var, iz2 iz2Var, int i) {
        this.a = i;
        this.b = rd6Var;
        this.c = iz2Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        j48 j48Var = s43.a;
        iz2 iz2Var = this.c;
        rd6 rd6Var = this.b;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(1 & iIntValue, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    boolean zI = qc5Var.i(rd6Var);
                    Object objS = qc5Var.S();
                    if (zI || objS == j48Var) {
                        objS = new th2(rd6Var, 10);
                        qc5Var.o0(objS);
                    }
                    sd6.a((Function1) objS, xse.k(-58282276, new i31(iz2Var, 6), qc5Var), qc5Var, 48);
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    Object[] objArr = {iicVar};
                    boolean zI2 = qc5Var2.i(rd6Var);
                    Object objS2 = qc5Var2.S();
                    if (zI2 || objS2 == j48Var) {
                        objS2 = new cf6(rd6Var, 2);
                        qc5Var2.o0(objS2);
                    }
                    v3f.a(objArr, true, (ma5) objS2, qc5Var2, 48, 0);
                    boolean zI3 = qc5Var2.i(rd6Var);
                    Object objS3 = qc5Var2.S();
                    if (zI3 || objS3 == j48Var) {
                        objS3 = new th2(rd6Var, 11);
                        qc5Var2.o0(objS3);
                    }
                    sd6.a((Function1) objS3, xse.k(-931003124, new i31(iz2Var, 4), qc5Var2), qc5Var2, 48);
                }
                break;
        }
        return iicVar;
    }
}
