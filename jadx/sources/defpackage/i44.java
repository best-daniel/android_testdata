package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i44 extends mv6 implements Function1 {
    public final /* synthetic */ n98 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ List c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i44(n98 n98Var, List list, boolean z) {
        super(1);
        this.a = n98Var;
        this.b = z;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final n98 n98Var = this.a;
        final List list = this.c;
        final boolean z = this.b;
        v27 v27Var = new v27() { // from class: h44
            @Override // defpackage.v27
            public final void onStateChanged(a37 a37Var, g27 g27Var) {
                boolean z2 = z;
                List list2 = list;
                n98 n98Var2 = n98Var;
                if (z2 && !list2.contains(n98Var2)) {
                    list2.add(n98Var2);
                }
                if (g27Var == g27.ON_START && !list2.contains(n98Var2)) {
                    list2.add(n98Var2);
                }
                if (g27Var == g27.ON_STOP) {
                    list2.remove(n98Var2);
                }
            }
        };
        n98Var.X.a(v27Var);
        return new ip(8, n98Var, v27Var);
    }
}
