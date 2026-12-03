package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class il0 implements gi1 {
    public final hl0[] a;

    public il0(hl0[] hl0VarArr) {
        this.a = hl0VarArr;
    }

    public final void a() {
        for (hl0 hl0Var : this.a) {
            d94 d94Var = hl0Var.f;
            if (d94Var == null) {
                rg6.l("handle");
                throw null;
            }
            d94Var.a();
        }
    }

    @Override // defpackage.gi1
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
