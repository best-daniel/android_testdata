package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class am8 extends e88 {
    public static final am8 d = new am8(0, 1, 1);

    @Override // defpackage.e88
    public final void a(c62 c62Var, q30 q30Var, aab aabVar, bn1 bn1Var, mm8 mm8Var) {
        sm9 sm9Var = (sm9) c62Var.f(0);
        Set set = (Set) bn1Var.a;
        if (set == null) {
            return;
        }
        rv8 rv8Var = new rv8(set);
        q68 q68Var = (q68) bn1Var.i;
        if (q68Var == null) {
            long[] jArr = qaa.a;
            q68Var = new q68();
            bn1Var.i = q68Var;
        }
        q68Var.m(sm9Var, rv8Var);
        ((d78) bn1Var.e).b(new uc5(rv8Var, -1));
    }
}
