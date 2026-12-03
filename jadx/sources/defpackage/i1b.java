package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ v1b b;

    public /* synthetic */ i1b(v1b v1bVar, int i) {
        this.a = i;
        this.b = v1bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        boolean z = true;
        iic iicVar = iic.a;
        jf3 jf3Var = null;
        v1b v1bVar = this.b;
        switch (i) {
            case 0:
                obj.getClass();
                eg egVar = obj instanceof eg ? (eg) obj : null;
                if (egVar == null) {
                    return iicVar;
                }
                p73 p73Var = v1bVar.d;
                Set set = eb3.a;
                p73Var.getClass();
                if (egVar instanceof dg) {
                    eb3.r(p73Var, ((dg) egVar).a);
                    return iicVar;
                }
                if (egVar instanceof bg) {
                    eb3.q(p73Var, ((bg) egVar).a, "user");
                    return iicVar;
                }
                if (egVar instanceof ag) {
                    kd9 kd9Var = ((ag) egVar).a;
                    String str = kd9Var.a;
                    String str2 = kd9Var.b;
                    eb3.O(p73Var, str, str2 != null ? str2 : "", null, kd9Var.c);
                    return iicVar;
                }
                if (egVar instanceof cg) {
                    r93.Q(p73Var, ((cg) egVar).a, null);
                    return iicVar;
                }
                x21.d();
                return null;
            case 1:
                String str3 = (String) obj;
                str3.getClass();
                p73 p73Var2 = v1bVar.d;
                p73Var2.getClass();
                d2b d2bVar = p73Var2.r;
                Set set2 = ((h73) p73Var2.e.a.getValue()).o;
                d2bVar.getClass();
                set2.getClass();
                Iterable iterable = (Set) e2b.a.get(str3);
                if (iterable == null) {
                    iterable = fn4.a;
                }
                Iterable<a2b> iterable2 = iterable;
                if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                    z = false;
                } else {
                    for (a2b a2bVar : iterable2) {
                        if (set2.contains(a2bVar) || d2bVar.c(a2bVar) != null) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                String str4 = (String) obj;
                str4.getClass();
                if (w1b.a.contains(str4)) {
                    wye.e(v1bVar.a.c, null, null, new wx9(v1bVar, jf3Var, 4), 3);
                }
                return iicVar;
            case 3:
                List list = (List) obj;
                list.getClass();
                p73 p73Var3 = v1bVar.d;
                Map map = r93.a;
                p73Var3.getClass();
                p73Var3.n.addAll(list);
                r93.u(p73Var3, "", null, 30);
                r93.m(p73Var3);
                return iicVar;
            default:
                String str5 = (String) obj;
                str5.getClass();
                return v1bVar.c(new uz5(str5), true);
        }
    }
}
