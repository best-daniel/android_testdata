package defpackage;

import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ga1 extends kf3 {
    public ge1 a;
    public gh b;
    public SessionConfiguration c;
    public /* synthetic */ Object d;
    public final /* synthetic */ ha1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(ha1 ha1Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = ha1Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
