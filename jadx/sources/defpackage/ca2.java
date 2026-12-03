package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ca2 extends kf3 {
    public int X;
    public tb2 a;
    public qn2 b;
    public List c;
    public boolean d;
    public double e;
    public /* synthetic */ Object f;
    public final /* synthetic */ fa2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca2(fa2 fa2Var, kf3 kf3Var) {
        super(kf3Var);
        this.g = fa2Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.X |= Integer.MIN_VALUE;
        return this.g.r(this);
    }
}
