package defpackage;

import android.app.RemoteAction;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bw3 implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bw3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        int i2 = 3;
        iic iicVar = iic.a;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                long j = ((qv2) obj).a;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((qc5) composer).f(j) ? 4 : 2;
                }
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                    cw3.b(j, ((x1c) obj4).c, qc5Var, (iIntValue << 3) & 112);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 1:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ((bb5) obj4).invoke(qc5Var2, 0);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 2:
                w9c w9cVar = (w9c) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((qc5) composer3).g(w9cVar) : ((qc5) composer3).i(w9cVar) ? 4 : 2;
                }
                qc5 qc5Var3 = (qc5) composer3;
                if (qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    u9c.a(w9cVar, null, 0.0f, null, 0L, 0L, xse.k(-999924215, new es3((String) obj4, i2), qc5Var3), qc5Var3, (iIntValue3 & 14) | 805306368);
                } else {
                    qc5Var3.Y();
                }
                return iicVar;
            case 3:
                ((Number) obj3).intValue();
                qc5 qc5Var4 = (qc5) ((Composer) obj2);
                qc5Var4.e0(-1541271084);
                yxb yxbVar = (yxb) obj4;
                float f = yxbVar.b;
                o28 o28Var = o28.a;
                ykb ykbVarA = as.a(f, gjf.m(o28Var, qc5Var4), qc5Var4);
                ykb ykbVarA2 = as.a(yxbVar.a, gjf.m(o28Var, qc5Var4), qc5Var4);
                Modifier modifierT = m8b.t(m8b.d((Modifier) obj, 1.0f), mm5.g, false);
                boolean zG = qc5Var4.g(ykbVarA2);
                Object objS = qc5Var4.S();
                if (zG || objS == s43.a) {
                    objS = new cv0(ykbVarA2, 19);
                    qc5Var4.o0(objS);
                }
                Modifier modifierP = m8b.p(naf.g(modifierT, (Function1) objS), ((ja4) ykbVarA.getValue()).a);
                qc5Var4.q(false);
                return modifierP;
            case 4:
                long j2 = ((qv2) obj).a;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                qc5 qc5Var5 = (qc5) composer4;
                if (qc5Var5.V(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    i08.Y.n((Drawable) obj4, qc5Var5, 48);
                } else {
                    qc5Var5.Y();
                }
                return iicVar;
            case 5:
                long j3 = ((qv2) obj).a;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                qc5 qc5Var6 = (qc5) composer5;
                if (qc5Var6.V(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    i08.Y.o(((RemoteAction) obj4).getIcon(), qc5Var6, 48);
                } else {
                    qc5Var6.Y();
                }
                return iicVar;
            default:
                Modifier modifier = (Modifier) obj;
                ((Number) obj3).intValue();
                qc5 qc5Var7 = (qc5) ((Composer) obj2);
                qc5Var7.e0(-1498516085);
                rib ribVarM = gjf.m(o28.b, qc5Var7);
                rib ribVarM2 = gjf.m(o28.d, qc5Var7);
                fdc fdcVar = (fdc) obj4;
                aq0 aq0Var = fdcVar.a;
                y68 y68Var = fdcVar.d;
                boolean zBooleanValue = ((Boolean) aq0Var.u()).booleanValue();
                qc5Var7.e0(-1553362193);
                float f2 = zBooleanValue ? 1.0f : 0.8f;
                qc5Var7.q(false);
                Float fValueOf = Float.valueOf(f2);
                tbb tbbVar = (tbb) y68Var;
                boolean zBooleanValue2 = ((Boolean) tbbVar.getValue()).booleanValue();
                qc5Var7.e0(-1553362193);
                float f3 = zBooleanValue2 ? 1.0f : 0.8f;
                qc5Var7.q(false);
                Float fValueOf2 = Float.valueOf(f3);
                fdcVar.f();
                qc5Var7.e0(386845748);
                qc5Var7.q(false);
                xec xecVar = mof.a;
                edc edcVarD = iof.d(fdcVar, fValueOf, fValueOf2, ribVarM, xecVar, qc5Var7, 196608);
                boolean zBooleanValue3 = ((Boolean) fdcVar.a.u()).booleanValue();
                qc5Var7.e0(2073045083);
                float f4 = zBooleanValue3 ? 1.0f : 0.0f;
                qc5Var7.q(false);
                Float fValueOf3 = Float.valueOf(f4);
                boolean zBooleanValue4 = ((Boolean) tbbVar.getValue()).booleanValue();
                qc5Var7.e0(2073045083);
                float f5 = zBooleanValue4 ? 1.0f : 0.0f;
                qc5Var7.q(false);
                Float fValueOf4 = Float.valueOf(f5);
                fdcVar.f();
                qc5Var7.e0(-281714272);
                qc5Var7.q(false);
                Modifier modifierF = w2f.f(modifier, ((Number) edcVarD.getValue()).floatValue(), ((Number) edcVarD.getValue()).floatValue(), ((Number) iof.d(fdcVar, fValueOf3, fValueOf4, ribVarM2, xecVar, qc5Var7, 196608).getValue()).floatValue(), 0.0f, null, 131064);
                qc5Var7.q(false);
                return modifierF;
        }
    }
}
