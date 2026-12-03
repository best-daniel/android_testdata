package defpackage;

import androidx.compose.runtime.Composer;
import com.kakao.sdk.auth.model.OAuthToken;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g63 extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(List list, z23 z23Var, z23 z23Var2, int i) {
        super(2);
        this.a = 1;
        this.c = list;
        this.b = z23Var;
        this.d = z23Var2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        int i2 = 1;
        iic iicVar = iic.a;
        Object obj3 = this.b;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (i) {
            case 0:
                ((Number) obj2).intValue();
                h63.a((mp8) obj5, (vq) obj4, (z23) obj3, (Composer) obj, bc3.h(1));
                break;
            case 1:
                ((Number) obj2).intValue();
                pjf.b((List) obj5, (z23) obj3, (z23) obj4, (Composer) obj, 441);
                break;
            case 2:
                ((Number) obj2).intValue();
                wkf.a((n98) obj5, (a9a) obj4, (z23) obj3, (Composer) obj, bc3.h(385));
                break;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                wye.e((xh3) obj5, null, null, new hn1(fFloatValue, (tqa) obj4, (n98) obj3, (jf3) null, 4), 3);
                break;
            case 4:
                ((oo9) obj5).a = (OAuthToken) obj;
                ((oo9) obj4).a = (Throwable) obj2;
                ((CountDownLatch) obj3).countDown();
                break;
            default:
                Composer composer = (Composer) obj;
                int iIntValue = ((Number) obj2).intValue();
                i2d i2dVar = (i2d) obj5;
                int i3 = 0;
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    zk zkVar = i2dVar.a;
                    boolean zI = qc5Var.i(i2dVar);
                    Object objS = qc5Var.S();
                    jf3 jf3Var = null;
                    j48 j48Var = s43.a;
                    if (zI || objS == j48Var) {
                        objS = new h2d(i2dVar, jf3Var, i3);
                        qc5Var.o0(objS);
                    }
                    xze.f((bb5) objS, qc5Var, zkVar);
                    boolean zI2 = qc5Var.i(i2dVar);
                    Object objS2 = qc5Var.S();
                    if (zI2 || objS2 == j48Var) {
                        objS2 = new h2d(i2dVar, jf3Var, i2);
                        qc5Var.o0(objS2);
                    }
                    xze.f((bb5) objS2, qc5Var, zkVar);
                    ((q43) obj4).a(zkVar, (z23) obj3, qc5Var, 0);
                }
                break;
        }
        return iicVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g63(Object obj, Object obj2, z23 z23Var, int i, int i2) {
        super(2);
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = z23Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g63(int i, Object obj, Object obj2, Object obj3) {
        super(2);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
