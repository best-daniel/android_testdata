package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class d35 extends kf3 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ r60 c;
    public x25 d;
    public Serializable e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d35(r60 r60Var, jf3 jf3Var) {
        super(jf3Var);
        this.c = r60Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.collect(null, this);
    }
}
