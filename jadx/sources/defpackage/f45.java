package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f45 extends t2 {
    public final /* synthetic */ int d = 1;
    public final Iterable e;

    public f45(b66 b66Var, int i) {
        super(b66Var.size(), i);
        this.e = b66Var;
    }

    @Override // defpackage.t2
    public final Object a(int i) {
        int i2 = this.d;
        Iterable iterable = this.e;
        switch (i2) {
            case 0:
                return ((g45) iterable).a[i].iterator();
            default:
                return ((b66) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f45(g45 g45Var, int i) {
        super(i, 0);
        this.e = g45Var;
    }
}
