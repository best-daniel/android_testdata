package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eo2 extends kf3 {
    public final /* synthetic */ lo2 X;
    public int Y;
    public ro2 a;
    public Iterator b;
    public q92 c;
    public String d;
    public int e;
    public double f;
    public /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo2(lo2 lo2Var, kf3 kf3Var) {
        super(kf3Var);
        this.X = lo2Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.c(this);
    }
}
