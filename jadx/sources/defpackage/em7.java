package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class em7 extends s61 {
    public ep4 d;

    @Override // defpackage.s61
    public final int e(Object obj) {
        fu9 fu9Var = (fu9) obj;
        if (fu9Var == null) {
            return 1;
        }
        return fu9Var.a();
    }

    @Override // defpackage.s61
    public final void f(Object obj, Object obj2) {
        fu9 fu9Var = (fu9) obj2;
        ep4 ep4Var = this.d;
        if (ep4Var == null || fu9Var == null) {
            return;
        }
        ep4Var.e.s(fu9Var, true);
    }
}
