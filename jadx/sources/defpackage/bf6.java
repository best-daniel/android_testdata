package defpackage;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bf6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ bf6(boolean z, boolean z2, w4b w4bVar, z23 z23Var) {
        this.a = 2;
        this.c = z;
        this.e = z2;
        this.b = w4bVar;
        this.d = z23Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i = this.a;
        iic iicVar = iic.a;
        Object obj4 = this.d;
        Object obj5 = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                pf6.e((rda) obj5, this.c, (rd6) obj4, this.e, (Composer) obj, bc3.h(513));
                break;
            case 1:
                ((Integer) obj2).getClass();
                pf6.e((rda) obj5, this.c, (rd6) obj4, this.e, (Composer) obj, bc3.h(513));
                break;
            default:
                w4b w4bVar = (w4b) obj5;
                z23 z23Var = (z23) obj4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = 2;
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
                    boolean zI = qc5Var.i(view);
                    Object objS = qc5Var.S();
                    j48 j48Var = s43.a;
                    if (zI || objS == j48Var) {
                        objS = new cl1(view, 0);
                        qc5Var.o0(objS);
                    }
                    xze.c(view, (Function1) objS, qc5Var);
                    boolean z = this.c;
                    if (z || !this.e) {
                        qc5Var.e0(1858530608);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(1858143325);
                        WeakHashMap weakHashMap = s0d.x;
                        Boolean bool = (Boolean) ((tbb) xlf.c(qc5Var).c.d).getValue();
                        boolean zBooleanValue = bool.booleanValue();
                        Object objS2 = qc5Var.S();
                        if (objS2 == j48Var) {
                            obj3 = objS2;
                            boolean[] zArr = {zBooleanValue};
                            qc5Var.o0(zArr);
                            obj3 = zArr;
                        }
                        obj3 = objS2;
                        boolean[] zArr2 = (boolean[]) obj3;
                        boolean zH = qc5Var.h(zBooleanValue) | qc5Var.i(zArr2) | qc5Var.g(w4bVar);
                        Object objS3 = qc5Var.S();
                        if (zH || objS3 == j48Var) {
                            objS3 = new lj1(zBooleanValue, zArr2, w4bVar, (jf3) null, 1);
                            qc5Var.o0(objS3);
                        }
                        xze.f((bb5) objS3, qc5Var, bool);
                        qc5Var.q(false);
                    }
                    mzc mzcVar = ((pc6) qc5Var.k(sd6.a)).v;
                    WeakHashMap weakHashMap2 = s0d.x;
                    fic ficVar = xlf.c(qc5Var).l;
                    boolean zG = qc5Var.g(mzcVar) | qc5Var.g(ficVar);
                    Object objS4 = qc5Var.S();
                    if (zG || objS4 == j48Var) {
                        if (mzcVar == null) {
                            mzcVar = ficVar;
                        }
                        objS4 = new n37(mzcVar, 15 | 32);
                        qc5Var.o0(objS4);
                    }
                    mzc mzcVar2 = (mzc) objS4;
                    boolean zH2 = qc5Var.h(z) | qc5Var.g(mzcVar2);
                    Object objS5 = qc5Var.S();
                    if (zH2 || objS5 == j48Var) {
                        objS5 = new ho0(z, mzcVar2, 2);
                        qc5Var.o0(objS5);
                    }
                    sd6.a((Function1) objS5, xse.k(-422568896, new kf6(z23Var, i2), qc5Var), qc5Var, 48);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ bf6(rda rdaVar, boolean z, rd6 rd6Var, boolean z2, int i, int i2) {
        this.a = i2;
        this.b = rdaVar;
        this.c = z;
        this.d = rd6Var;
        this.e = z2;
    }
}
