package defpackage;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g33 implements hb5 {
    public final /* synthetic */ int a;

    public /* synthetic */ g33(int i) {
        this.a = i;
    }

    @Override // defpackage.hb5
    public final Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, qc5 qc5Var, Integer num) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Modifier modifier = (Modifier) obj;
                String str = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ye3 ye3Var = (ye3) obj4;
                Function3 function3 = (Function3) obj5;
                ma5 ma5Var = (ma5) obj6;
                int iIntValue = num.intValue();
                int i2 = (iIntValue & 6) == 0 ? (qc5Var.g(modifier) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i2 |= qc5Var.g(str) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i2 |= qc5Var.h(zBooleanValue) ? 256 : 128;
                }
                if ((iIntValue & 3072) == 0) {
                    i2 |= qc5Var.g(ye3Var) ? 2048 : 1024;
                }
                if ((iIntValue & 24576) == 0) {
                    i2 |= qc5Var.i(function3) ? 16384 : 8192;
                }
                if ((iIntValue & 196608) == 0) {
                    i2 |= qc5Var.i(ma5Var) ? 131072 : 65536;
                }
                if (!qc5Var.V(i2 & 1, (599187 & i2) != 599186)) {
                    qc5Var.Y();
                } else {
                    bf3.c(str, zBooleanValue, ye3Var, modifier, function3, ma5Var, qc5Var, ((i2 >> 3) & 1022) | ((i2 << 9) & 7168) | (57344 & i2) | (i2 & 458752));
                }
                break;
            default:
                iz2 iz2Var = (iz2) obj;
                nr4 nr4Var = (nr4) obj2;
                rd6 rd6Var = (rd6) obj3;
                a90 a90Var = (a90) obj4;
                Modifier modifier2 = (Modifier) obj5;
                Modifier modifier3 = (Modifier) obj6;
                int iIntValue2 = num.intValue();
                iz2Var.getClass();
                nr4Var.getClass();
                rd6Var.getClass();
                a90Var.getClass();
                modifier2.getClass();
                modifier3.getClass();
                qi qiVar = rd6.C;
                y80.a.a(iz2Var, nr4Var, rd6Var, a90Var, modifier2, modifier3, qc5Var, (iIntValue2 & 14) | 1572864 | (iIntValue2 & 112) | 512 | (iIntValue2 & 896) | (iIntValue2 & 7168) | (57344 & iIntValue2) | (iIntValue2 & 458752));
                break;
        }
        return iicVar;
    }
}
