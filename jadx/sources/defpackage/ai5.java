package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ai5 extends kf3 {
    public List a;
    public th5 b;
    public int c;
    public int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ bi5 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai5(bi5 bi5Var, jf3 jf3Var) {
        super(jf3Var);
        this.f = bi5Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.p(null, this);
    }
}
