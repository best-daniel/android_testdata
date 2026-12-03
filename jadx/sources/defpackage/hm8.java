package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hm8 extends e88 {
    public static final hm8 d = new hm8(1, 0, 2);

    @Override // defpackage.e88
    public final void a(c62 c62Var, q30 q30Var, aab aabVar, bn1 bn1Var, mm8 mm8Var) {
        int iE = c62Var.e(0);
        int i = aabVar.v;
        int iM = aabVar.M(aabVar.b, aabVar.q(i));
        int iF = aabVar.f(aabVar.b, aabVar.q(i + 1));
        for (int iMax = Math.max(iM, iF - iE); iMax < iF; iMax++) {
            Object obj = aabVar.c[aabVar.g(iMax)];
            if (obj instanceof uc5) {
                bn1Var.f((uc5) obj);
            } else if (obj instanceof sm9) {
                ((sm9) obj).c();
            }
        }
        if (iE <= 0) {
            a53.a("Check failed");
        }
        int i2 = aabVar.v;
        int iM2 = aabVar.M(aabVar.b, aabVar.q(i2));
        int iF2 = aabVar.f(aabVar.b, aabVar.q(i2 + 1)) - iE;
        if (iF2 < iM2) {
            a53.a("Check failed");
        }
        aabVar.I(iF2, iE, i2);
        int i3 = aabVar.i;
        if (i3 >= iM2) {
            aabVar.i = i3 - iE;
        }
    }
}
