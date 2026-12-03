package defpackage;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g4c implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yuc c;
    public final /* synthetic */ t3c d;
    public final /* synthetic */ by4 e;

    public /* synthetic */ g4c(boolean z, yuc yucVar, t3c t3cVar, by4 by4Var, int i) {
        this.a = i;
        this.b = z;
        this.c = yucVar;
        this.d = t3cVar;
        this.e = by4Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        t3c t3cVar = this.d;
        yuc yucVar = this.c;
        boolean z = this.b;
        switch (i) {
            case 0:
                bb5 bb5Var = (bb5) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                bb5Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((qc5) composer).i(bb5Var) ? 4 : 2;
                }
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                    qc5Var.Y();
                } else {
                    p9f.a(this.e, t3cVar.a.b.length() == 0, z ? yucVar.filter(new su(t3cVar.a.b)).a.b : null, bb5Var, qc5Var, (iIntValue << 9) & 7168);
                }
                break;
            default:
                bb5 bb5Var2 = (bb5) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                bb5Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((qc5) composer2).i(bb5Var2) ? 4 : 2;
                }
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    qc5Var2.Y();
                } else {
                    p9f.a(this.e, t3cVar.a.b.length() == 0, z ? yucVar.filter(new su(t3cVar.a.b)).a.b : null, bb5Var2, qc5Var2, (iIntValue2 << 9) & 7168);
                }
                break;
        }
        return iicVar;
    }
}
