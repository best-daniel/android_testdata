package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ay8 extends kf3 {
    public String a;
    public int b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ by8 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay8(by8 by8Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = by8Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(0, this, null);
    }
}
