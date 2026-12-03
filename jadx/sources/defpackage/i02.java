package defpackage;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i02 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y68 b;

    public /* synthetic */ i02(y68 y68Var, int i) {
        this.a = i;
        this.b = y68Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:6:0x0033  */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        float fMin;
        int i = this.a;
        j48 j48Var = s43.a;
        iic iicVar = iic.a;
        y68 y68Var = this.b;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(1 & iIntValue, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    uz4 uz4Var = m8b.c;
                    boolean zG = qc5Var.g(y68Var);
                    Object objS = qc5Var.S();
                    if (zG || objS == j48Var) {
                        objS = new gq(y68Var, 12);
                        qc5Var.o0(objS);
                    }
                    bc3.a((Function1) objS, uz4Var, null, qc5Var, 48, 4);
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    Object objS2 = qc5Var2.S();
                    if (objS2 == j48Var) {
                        objS2 = new iq(y68Var, 20);
                        qc5Var2.o0(objS2);
                    }
                    mze.b((ma5) objS2, null, false, null, null, null, mue.i, qc5Var2, 805306374, 510);
                }
                break;
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (!qc5Var3.V(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                } else {
                    Object objS3 = qc5Var3.S();
                    if (objS3 == j48Var) {
                        objS3 = new iq(y68Var, 24);
                        qc5Var3.o0(objS3);
                    }
                    mze.b((ma5) objS3, null, false, null, null, null, mue.l, qc5Var3, 805306374, 510);
                }
                break;
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer4;
                if (!qc5Var4.V(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    qc5Var4.Y();
                } else {
                    Object objS4 = qc5Var4.S();
                    if (objS4 == j48Var) {
                        objS4 = new iq(y68Var, 21);
                        qc5Var4.o0(objS4);
                    }
                    mze.b((ma5) objS4, null, false, null, null, null, mue.a, qc5Var4, 805306374, 510);
                }
                break;
            case 4:
                String str = (String) obj;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                str.getClass();
                ((bb5) y68Var.getValue()).invoke(str, bool);
                break;
            default:
                ta6 ta6Var = (ta6) obj;
                ta6 ta6Var2 = (ta6) obj2;
                ta6Var.getClass();
                ta6Var2.getClass();
                int i2 = ta6Var2.a;
                int i3 = ta6Var2.d;
                int i4 = ta6Var2.c;
                int i5 = ta6Var2.b;
                int i6 = ta6Var.c;
                int i7 = ta6Var.b;
                int i8 = ta6Var.d;
                int i9 = ta6Var.a;
                float fMin2 = 1.0f;
                if (i2 >= i6) {
                    fMin = 0.0f;
                } else if (i4 <= i9) {
                    fMin = 1.0f;
                } else if (ta6Var2.d() == 0) {
                    fMin = 0.0f;
                } else {
                    fMin = (((Math.min(i6, i4) + Math.max(i9, i2)) / 2) - i2) / ta6Var2.d();
                }
                if (i5 >= i8) {
                    fMin2 = 0.0f;
                } else if (i3 > i7) {
                    if (ta6Var2.b() == 0) {
                        fMin2 = 0.0f;
                    } else {
                        fMin2 = (((Math.min(i8, i3) + Math.max(i7, i5)) / 2) - i5) / ta6Var2.b();
                    }
                }
                y68Var.setValue(new icc(icf.a(fMin, fMin2)));
                break;
        }
        return iicVar;
    }
}
