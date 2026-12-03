package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f02 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f02(boolean z, lz2 lz2Var, ek8 ek8Var) {
        this.a = 5;
        this.b = z;
        this.d = lz2Var;
        this.c = ek8Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj3 = this.c;
        Object obj4 = this.d;
        boolean z = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                w6f.a((c54) obj4, z, (Modifier) obj3, (Composer) obj, bc3.h(385));
                break;
            case 1:
                ((Integer) obj2).getClass();
                dxd.a(z, (Modifier) obj3, (z23) obj4, (Composer) obj, bc3.h(385));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((uue) obj4).s(z, (Modifier) obj3, (Composer) obj, bc3.h(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                pf6.m(z, (r28) obj4, (z23) obj3, (Composer) obj, bc3.h(385));
                break;
            case 4:
                ((Integer) obj2).getClass();
                c28.d(z, (List) obj4, (ma5) obj3, (Composer) obj, bc3.h(1));
                break;
            case 5:
                lz2 lz2Var = (lz2) obj4;
                ek8 ek8Var = (ek8) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    boolean zH = qc5Var.h(z);
                    Object objS = qc5Var.S();
                    if (zH || objS == s43.a) {
                        objS = new it1(z, 22);
                        qc5Var.o0(objS);
                    }
                    sd6.a((Function1) objS, xse.k(961049286, new zv3(24, lz2Var, ek8Var), qc5Var), qc5Var, 48);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                i1a.p(z, (f05) obj4, (z23) obj3, (Composer) obj, bc3.h(385));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ f02(Object obj, boolean z, Modifier modifier, int i, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = z;
        this.c = modifier;
    }

    public /* synthetic */ f02(boolean z, Modifier modifier, z23 z23Var, int i) {
        this.a = 1;
        this.b = z;
        this.c = modifier;
        this.d = z23Var;
    }

    public /* synthetic */ f02(boolean z, Object obj, cb5 cb5Var, int i, int i2) {
        this.a = i2;
        this.b = z;
        this.d = obj;
        this.c = cb5Var;
    }
}
