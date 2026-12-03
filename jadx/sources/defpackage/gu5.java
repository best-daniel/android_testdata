package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gu5 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l21 b;

    public /* synthetic */ gu5(l21 l21Var, int i) {
        this.a = i;
        this.b = l21Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        l21 l21Var = this.b;
        switch (i) {
            case 0:
                l21Var.m(iu5.a);
                return iic.a;
            case 1:
                return (d38) np1.a(l21Var.a());
            default:
                return (sbc) np1.a(l21Var.a());
        }
    }
}
