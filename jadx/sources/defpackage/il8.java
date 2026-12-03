package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class il8 extends e88 {
    public static final il8 d = new il8(0, 2, 1);

    @Override // defpackage.e88
    public final void a(c62 c62Var, q30 q30Var, aab aabVar, bn1 bn1Var, mm8 mm8Var) {
        ua6 ua6Var = (ua6) c62Var.f(1);
        int i = ua6Var != null ? ua6Var.a : 0;
        ro1 ro1Var = (ro1) c62Var.f(0);
        if (i > 0) {
            q30Var = new wh8(q30Var, i);
        }
        ro1Var.c(q30Var, aabVar, bn1Var, mm8Var != null ? new n08(10, mm8Var, aabVar) : null);
    }
}
