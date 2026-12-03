package defpackage;

import com.pickle.client.app.auth.LoginSessionRequestError;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bj7 extends kf3 {
    public final /* synthetic */ hj7 A1;
    public int B1;
    public d20 X;
    public d20 Y;
    public int Z;
    public qi7 a;
    public ew b;
    public oo9 c;
    public jo9 d;
    public LoginSessionRequestError e;
    public c20 f;
    public Object g;
    public boolean y1;
    public /* synthetic */ Object z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj7(hj7 hj7Var, kf3 kf3Var) {
        super(kf3Var);
        this.A1 = hj7Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.z1 = obj;
        this.B1 |= Integer.MIN_VALUE;
        return this.A1.m(null, this);
    }
}
