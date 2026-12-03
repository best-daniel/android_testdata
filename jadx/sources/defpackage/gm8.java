package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gm8 extends e88 {
    public static final gm8 d = new gm8(0, 1, 1);

    @Override // defpackage.e88
    public final void a(c62 c62Var, q30 q30Var, aab aabVar, bn1 bn1Var, mm8 mm8Var) {
        sm9 sm9Var = (sm9) c62Var.f(0);
        q68 q68Var = (q68) bn1Var.i;
        rv8 rv8Var = q68Var != null ? (rv8) q68Var.g(sm9Var) : null;
        if (rv8Var != null) {
            ArrayList arrayList = (ArrayList) bn1Var.j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                bn1Var.j = arrayList;
            }
            arrayList.add((d78) bn1Var.e);
            bn1Var.e = rv8Var.b;
        }
    }
}
