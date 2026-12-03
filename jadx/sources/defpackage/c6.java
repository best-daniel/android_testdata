package defpackage;

import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c6 extends kf3 {
    public String a;
    public HttpUrl b;
    public byte[] c;
    public int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ e6 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(e6 e6Var, kf3 kf3Var) {
        super(kf3Var);
        this.f = e6Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.g(null, null, null, this);
    }
}
