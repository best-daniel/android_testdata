package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dsa implements Function3 {
    public final /* synthetic */ n76 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ex9 d;
    public final /* synthetic */ ma5 e;

    public dsa(n76 n76Var, boolean z, boolean z2, ex9 ex9Var, ma5 ma5Var) {
        this.a = n76Var;
        this.b = z;
        this.c = z2;
        this.d = ex9Var;
        this.e = ma5Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        qc5 qc5Var = (qc5) ((Composer) obj2);
        qc5Var.e0(-1525724089);
        Object objS = qc5Var.S();
        if (objS == s43.a) {
            objS = new s58();
            qc5Var.o0(objS);
        }
        r58 r58Var = (r58) objS;
        Modifier modifierE = k76.a(r08.b, r58Var, this.a).e(new bsa(this.b, r58Var, null, this.c, this.d, this.e));
        qc5Var.q(false);
        return modifierE;
    }
}
