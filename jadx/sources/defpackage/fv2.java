package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv2 extends cn6 {
    public static final g40 c = new g40(2);
    public final cn6 a;
    public final /* synthetic */ int b;

    public fv2(cn6 cn6Var, int i) {
        this.b = i;
        this.a = cn6Var;
    }

    public final Collection a() {
        switch (this.b) {
            case 0:
                return new ArrayList();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // defpackage.cn6
    public final Object fromJson(ro6 ro6Var) {
        int i = this.b;
        cn6 cn6Var = this.a;
        switch (i) {
            case 0:
                Collection collectionA = a();
                ro6Var.a();
                while (ro6Var.l()) {
                    ((ArrayList) collectionA).add(cn6Var.fromJson(ro6Var));
                }
                ro6Var.f();
                return collectionA;
            default:
                Collection collectionA2 = a();
                ro6Var.a();
                while (ro6Var.l()) {
                    collectionA2.add(cn6Var.fromJson(ro6Var));
                }
                ro6Var.f();
                return collectionA2;
        }
    }

    @Override // defpackage.cn6
    public final void toJson(pp6 pp6Var, Object obj) {
        int i = this.b;
        cn6 cn6Var = this.a;
        switch (i) {
            case 0:
                pp6Var.a();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    cn6Var.toJson(pp6Var, it.next());
                }
                pp6Var.h();
                break;
            default:
                pp6Var.a();
                Iterator it2 = ((Collection) obj).iterator();
                while (it2.hasNext()) {
                    cn6Var.toJson(pp6Var, it2.next());
                }
                pp6Var.h();
                break;
        }
    }

    public final String toString() {
        return this.a + ".collection()";
    }
}
