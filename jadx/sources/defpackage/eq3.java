package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eq3 extends kf3 {
    public int X;
    public boolean a;
    public Object b;
    public oo9 c;
    public Serializable d;
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ gq3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq3(gq3 gq3Var, kf3 kf3Var) {
        super(kf3Var);
        this.g = gq3Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.X |= Integer.MIN_VALUE;
        return this.g.h(false, this);
    }
}
