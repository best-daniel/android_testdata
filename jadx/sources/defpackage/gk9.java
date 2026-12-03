package defpackage;

import io.livekit.android.room.a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gk9 extends kf3 {
    public a a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ a d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk9(a aVar, kf3 kf3Var) {
        super(kf3Var);
        this.d = aVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Exception {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        Object objM = this.d.m(0, this);
        return objM == zh3.a ? objM : new gv9(objM);
    }
}
