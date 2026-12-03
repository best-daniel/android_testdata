package defpackage;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f4c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f4c(dy4 dy4Var, ma5 ma5Var, by4 by4Var) {
        this.a = 1;
        this.c = dy4Var;
        this.d = ma5Var;
        this.b = by4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj2 = this.d;
        Object obj3 = this.b;
        Object obj4 = this.c;
        switch (i) {
            case 0:
                by4 by4Var = (by4) obj3;
                v45 v45Var = (v45) obj2;
                ((ns6) obj).getClass();
                if (((nt6) obj4).b) {
                    by4Var.u.invoke();
                }
                ((z45) v45Var).b(false);
                break;
            case 1:
                dy4 dy4Var = (dy4) obj4;
                ma5 ma5Var = (ma5) obj2;
                by4 by4Var2 = (by4) obj3;
                h55 h55Var = (h55) obj;
                h55Var.getClass();
                if (h55Var.b() != dy4Var.a()) {
                    if (h55Var.b() && ma5Var != null) {
                        ma5Var.invoke();
                    }
                    boolean zB = h55Var.b();
                    ((tbb) dy4Var.b).setValue(Boolean.valueOf(zB));
                    cg7 cg7Var = by4Var2.t;
                    if (cg7Var != null) {
                        Set set = bv4.a;
                        if (bv4.e(cg7Var.a()) != h55Var.b()) {
                            cg7Var.b(tn6.a(Boolean.valueOf(h55Var.b())));
                        }
                    }
                }
                break;
            default:
                p09 p09Var = (p09) obj4;
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                o09.l(o09Var, p09Var, c28.m(((mo9) obj3).a, ((mo9) obj2).a, p09Var));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ f4c(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
