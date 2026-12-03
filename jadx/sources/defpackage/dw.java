package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dw extends kf3 {
    public String a;
    public String b;
    public String c;
    public fb6 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ew f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw(ew ewVar, kf3 kf3Var) {
        super(kf3Var);
        this.f = ewVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.l(this);
    }
}
