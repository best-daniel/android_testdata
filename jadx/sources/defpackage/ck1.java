package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ck1 extends kf3 {
    public hj1 X;
    public AutoCloseable Y;
    public /* synthetic */ Object Z;
    public int a;
    public int b;
    public int c;
    public long d;
    public boolean e;
    public hk1 f;
    public List g;
    public final /* synthetic */ hk1 y1;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck1(hk1 hk1Var, kf3 kf3Var) {
        super(kf3Var);
        this.y1 = hk1Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.Z = obj;
        this.z1 |= Integer.MIN_VALUE;
        return this.y1.o(null, 0, 0L, null, false, this);
    }
}
