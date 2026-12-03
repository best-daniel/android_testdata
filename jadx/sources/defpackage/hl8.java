package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hl8 extends e88 {
    public static final hl8 d = new hl8(0, 2, 1);

    @Override // defpackage.e88
    public final void a(c62 c62Var, q30 q30Var, aab aabVar, bn1 bn1Var, mm8 mm8Var) {
        mc5 mc5Var = (mc5) c62Var.f(0);
        Object objF = c62Var.f(1);
        if (objF instanceof uc5) {
            uc5 uc5Var = (uc5) objF;
            ((d78) bn1Var.e).b(uc5Var);
            ((r68) bn1Var.d).a(uc5Var);
        }
        if (aabVar.n != 0) {
            a53.a("Can only append a slot if not current inserting");
        }
        int i = aabVar.i;
        int i2 = aabVar.j;
        int iC = aabVar.c(mc5Var);
        int iF = aabVar.f(aabVar.b, aabVar.q(iC + 1));
        aabVar.i = iF;
        aabVar.j = iF;
        aabVar.w(1, iC);
        if (i >= iF) {
            i++;
            i2++;
        }
        aabVar.c[iF] = objF;
        aabVar.i = i;
        aabVar.j = i2;
    }
}
