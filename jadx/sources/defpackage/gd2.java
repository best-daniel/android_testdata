package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gd2 implements db5 {
    public final /* synthetic */ y28 X;
    public final /* synthetic */ yc0 Y;
    public final /* synthetic */ y68 Z;
    public final /* synthetic */ List a;
    public final /* synthetic */ hd2 b;
    public final /* synthetic */ f22 c;
    public final /* synthetic */ bb5 d;
    public final /* synthetic */ double e;
    public final /* synthetic */ double f;
    public final /* synthetic */ g9c g;

    public gd2(List list, hd2 hd2Var, f22 f22Var, bb5 bb5Var, double d, double d2, g9c g9cVar, y28 y28Var, yc0 yc0Var, y68 y68Var) {
        this.a = list;
        this.b = hd2Var;
        this.c = f22Var;
        this.d = bb5Var;
        this.e = d;
        this.f = d2;
        this.g = g9cVar;
        this.X = y28Var;
        this.Y = yc0Var;
        this.Z = y68Var;
    }

    @Override // defpackage.db5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        tx6 tx6Var = (tx6) obj;
        int iIntValue = ((Number) obj2).intValue();
        Composer composer = (Composer) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((qc5) composer).g(tx6Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((qc5) composer).e(iIntValue) ? 32 : 16;
        }
        boolean z = true;
        qc5 qc5Var = (qc5) composer;
        if (qc5Var.V(i & 1, (i & 147) != 146)) {
            uc2 uc2Var = (uc2) this.a.get(iIntValue);
            qc5Var.e0(-1748864804);
            hd2 hd2Var = this.b;
            boolean zI = qc5Var.i(hd2Var);
            if ((((i & 112) ^ 48) <= 32 || !qc5Var.e(iIntValue)) && (i & 48) != 32) {
                z = false;
            }
            boolean z2 = zI | z;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z2 || objS == j48Var) {
                objS = new hme(hd2Var, iIntValue, 5);
                qc5Var.o0(objS);
            }
            Modifier modifierA = rg6.a(saf.e(r08.b, (Function1) objS), rg6.d((String) ((tbb) hd2Var.a).getValue(), uc2Var.a) ? 0.0f : 1.0f);
            qn5 qn5Var = new qn5(18.0d, 18.0d, 18.0d, 18.0d);
            f22 f22Var = this.c;
            boolean zI2 = qc5Var.i(f22Var) | qc5Var.i(uc2Var);
            Object objS2 = qc5Var.S();
            if (zI2 || objS2 == j48Var) {
                objS2 = new ed2(f22Var, uc2Var, this.Z);
                qc5Var.o0(objS2);
            }
            sv1.d(uc2Var, this.d, this.e, this.f, 18.0d, id2.b, this.g, this.X, mx1.B(modifierA, null, qn5Var, false, null, null, (ma5) objS2, qc5Var, 28), false, this.Y, false, null, qc5Var, 221184, 0, 6656);
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        return iic.a;
    }
}
