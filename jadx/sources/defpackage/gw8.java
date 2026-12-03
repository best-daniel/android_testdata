package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gw8 extends utb implements bb5 {
    public final /* synthetic */ sw8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw8(sw8 sw8Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = sw8Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new gw8(this.a, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((gw8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        return this.a.e.n();
    }
}
