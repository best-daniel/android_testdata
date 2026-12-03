package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea2 extends kf3 {
    public String a;
    public Iterator b;
    public /* synthetic */ Object c;
    public final /* synthetic */ fa2 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea2(fa2 fa2Var, kf3 kf3Var) {
        super(kf3Var);
        this.d = fa2Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.x(null, this);
    }
}
