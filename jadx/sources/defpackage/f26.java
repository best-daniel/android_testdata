package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f26 implements rxa {
    public final /* synthetic */ int a;
    public final /* synthetic */ gkc b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f26(gkc gkcVar, Object obj, int i) {
        this.a = i;
        this.b = gkcVar;
        this.c = obj;
    }

    @Override // defpackage.rxa
    public final void a(txa txaVar) {
        int i = this.a;
        Object obj = this.c;
        gkc gkcVar = this.b;
        switch (i) {
            case 0:
                l26 l26Var = (l26) gkcVar;
                n26 n26Var = (n26) obj;
                if (l26Var.d() != null) {
                    abf.b();
                    qxa qxaVar = l26Var.z;
                    if (qxaVar != null) {
                        qxaVar.b();
                        l26Var.z = null;
                    }
                    q56 q56Var = l26Var.y;
                    if (q56Var != null) {
                        q56Var.a();
                        l26Var.y = null;
                    }
                    n26Var.c();
                    l26Var.f();
                    q26 q26Var = (q26) l26Var.i;
                    wj0 wj0Var = l26Var.j;
                    wj0Var.getClass();
                    pxa pxaVarF = l26Var.F(q26Var, wj0Var);
                    l26Var.x = pxaVarF;
                    Object[] objArr = {pxaVarF.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList.add(obj2);
                    l26Var.D(Collections.unmodifiableList(arrayList));
                    l26Var.q();
                    break;
                }
                break;
            default:
                sy7 sy7Var = (sy7) gkcVar;
                txaVar.getClass();
                sy7Var.D(kv2.m(sy7Var.G((Size) obj).c()));
                sy7Var.q();
                break;
        }
    }
}
