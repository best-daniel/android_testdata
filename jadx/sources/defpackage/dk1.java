package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dk1 extends kf3 {
    public hj1 a;
    public List b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ hk1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk1(hk1 hk1Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = hk1Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.p(null, 0, 0, null, this);
    }
}
