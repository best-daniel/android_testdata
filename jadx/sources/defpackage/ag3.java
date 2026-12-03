package defpackage;

import androidx.compose.runtime.Composer;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ag3 implements bb5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ tc6 b;
    public final /* synthetic */ Map c;

    public /* synthetic */ ag3(tc6 tc6Var, Map map) {
        this.b = tc6Var;
        this.c = map;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    Object objS = qc5Var.S();
                    j48 j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = new vo2(22);
                        qc5Var.o0(objS);
                    }
                    ma5 ma5Var = (ma5) objS;
                    Object objS2 = qc5Var.S();
                    int i2 = 23;
                    if (objS2 == j48Var) {
                        objS2 = new l33(i2);
                        qc5Var.o0(objS2);
                    }
                    Map map = this.c;
                    tc6 tc6Var = this.b;
                    pf6.b("live_video", "live_video", null, map, tc6Var, ma5Var, (Function3) objS2, null, null, false, false, qc5Var, 1769526, 0, 3972);
                    Object objS3 = qc5Var.S();
                    if (objS3 == j48Var) {
                        objS3 = new vo2(23);
                        qc5Var.o0(objS3);
                    }
                    ma5 ma5Var2 = (ma5) objS3;
                    Object objS4 = qc5Var.S();
                    if (objS4 == j48Var) {
                        objS4 = new l33(24);
                        qc5Var.o0(objS4);
                    }
                    pf6.b("caption", "caption", null, map, tc6Var, ma5Var2, (Function3) objS4, null, null, false, false, qc5Var, 1769526, 0, 3972);
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    pf6.d("drawer", cn4.a, this.b, this.c, false, false, false, null, null, null, qc5Var2, 54, 1008);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ag3(Map map, tc6 tc6Var) {
        this.c = map;
        this.b = tc6Var;
    }
}
