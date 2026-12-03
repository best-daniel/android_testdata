package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bp8 implements ye9 {
    public final /* synthetic */ int a;
    public final ap8 b;

    public /* synthetic */ bp8(ap8 ap8Var, int i) {
        this.a = i;
        this.b = ap8Var;
    }

    @Override // defpackage.ze9
    public final Object get() {
        int i = this.a;
        ap8 ap8Var = this.b;
        switch (i) {
            case 0:
                return (je8) ap8Var.a.a.c;
            default:
                return (pm7) ap8Var.a.a.b;
        }
    }
}
