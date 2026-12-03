package defpackage;

import android.net.Uri;
import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ud2 b;
    public final /* synthetic */ y28 c;

    public /* synthetic */ ev1(ud2 ud2Var, y28 y28Var, int i) {
        this.a = i;
        this.b = ud2Var;
        this.c = y28Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        final y28 y28Var = this.c;
        final ud2 ud2Var = this.b;
        final int i2 = 0;
        switch (i) {
            case 0:
                final Uri uri = (Uri) obj;
                Composer composer = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (uri == null) {
                    qc5 qc5Var = (qc5) composer;
                    qc5Var.e0(-1205537216);
                    qc5Var.q(false);
                } else {
                    qc5 qc5Var2 = (qc5) composer;
                    qc5Var2.e0(-731627841);
                    sv1.k(0.0d, 384, 3, xse.k(15139267, new bb5() { // from class: wu1
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj4, Object obj5) {
                            int i3 = i2;
                            iic iicVar2 = iic.a;
                            y28 y28Var2 = y28Var;
                            ud2 ud2Var2 = ud2Var;
                            switch (i3) {
                                case 0:
                                    Composer composer2 = (Composer) obj4;
                                    int iIntValue = ((Integer) obj5).intValue();
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (!qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        qc5Var3.Y();
                                    } else {
                                        sv1.j(uri, ud2Var2.b, (r28) y28Var2.a.get("press-scale"), null, false, qc5Var3, 0, 24);
                                    }
                                    break;
                                default:
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    qc5 qc5Var4 = (qc5) composer3;
                                    if (!qc5Var4.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        qc5Var4.Y();
                                    } else {
                                        sv1.j(uri, ud2Var2.b, y28Var2 != null ? (r28) y28Var2.a.get("press-scale") : null, null, false, qc5Var4, 0, 24);
                                    }
                                    break;
                            }
                            return iicVar2;
                        }
                    }, qc5Var2), qc5Var2, null);
                    qc5Var2.q(false);
                }
                break;
            case 1:
                Uri uri2 = (Uri) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (uri2 == null) {
                    qc5 qc5Var3 = (qc5) composer2;
                    qc5Var3.e0(-1873981092);
                    qc5Var3.q(false);
                } else {
                    qc5 qc5Var4 = (qc5) composer2;
                    qc5Var4.e0(-1874135813);
                    sv1.j(uri2, ud2Var.b, y28Var != null ? (r28) y28Var.a.get("press-scale") : null, xbf.l(r08.b, 0.0f, 0.0f, 6.0f, 0.0f, 11), false, qc5Var4, (iIntValue & 14) | 3072, 16);
                    qc5Var4.q(false);
                }
                break;
            default:
                final Uri uri3 = (Uri) obj;
                Composer composer3 = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (uri3 == null) {
                    qc5 qc5Var5 = (qc5) composer3;
                    qc5Var5.e0(742819917);
                    qc5Var5.q(false);
                } else {
                    qc5 qc5Var6 = (qc5) composer3;
                    qc5Var6.e0(742670962);
                    final int i3 = 1;
                    sv1.k(0.0d, 384, 3, xse.k(-394378380, new bb5() { // from class: wu1
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj4, Object obj5) {
                            int i4 = i3;
                            iic iicVar2 = iic.a;
                            y28 y28Var2 = y28Var;
                            ud2 ud2Var2 = ud2Var;
                            switch (i4) {
                                case 0:
                                    Composer composer4 = (Composer) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    qc5 qc5Var7 = (qc5) composer4;
                                    if (!qc5Var7.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        qc5Var7.Y();
                                    } else {
                                        sv1.j(uri3, ud2Var2.b, (r28) y28Var2.a.get("press-scale"), null, false, qc5Var7, 0, 24);
                                    }
                                    break;
                                default:
                                    Composer composer5 = (Composer) obj4;
                                    int iIntValue3 = ((Integer) obj5).intValue();
                                    qc5 qc5Var8 = (qc5) composer5;
                                    if (!qc5Var8.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        qc5Var8.Y();
                                    } else {
                                        sv1.j(uri3, ud2Var2.b, y28Var2 != null ? (r28) y28Var2.a.get("press-scale") : null, null, false, qc5Var8, 0, 24);
                                    }
                                    break;
                            }
                            return iicVar2;
                        }
                    }, qc5Var6), qc5Var6, null);
                    qc5Var6.q(false);
                }
                break;
        }
        return iicVar;
    }
}
