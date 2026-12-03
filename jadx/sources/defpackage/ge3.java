package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ge3 extends utb implements bb5 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ he3 c;
    public final /* synthetic */ njc d;
    public final /* synthetic */ mz0 e;
    public final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge3(he3 he3Var, njc njcVar, mz0 mz0Var, long j, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = he3Var;
        this.d = njcVar;
        this.e = mz0Var;
        this.f = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        ge3 ge3Var = new ge3(this.c, this.d, this.e, this.f, jf3Var);
        ge3Var.b = obj;
        return ge3Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((ge3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        he3 he3Var = this.c;
        vz9 vz9Var = he3Var.H1;
        int i = this.a;
        try {
            try {
                if (i == 0) {
                    mwc.g(obj);
                    dm6 dm6VarQ = xze.q(((xh3) this.b).t());
                    he3Var.K1 = true;
                    yja yjaVar = he3Var.D1;
                    f78 f78Var = f78.a;
                    fe3 fe3Var = new fe3(this.d, he3Var, this.e, this.f, dm6VarQ, null);
                    this.a = 1;
                    Object objF = yjaVar.f(f78Var, fe3Var, this);
                    zh3 zh3Var = zh3.a;
                    if (objF == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                vz9Var.G();
                he3Var.K1 = false;
                vz9Var.n(null);
                he3Var.I1 = false;
                return iic.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            he3Var.K1 = false;
            vz9Var.n(null);
            he3Var.I1 = false;
            throw th;
        }
    }
}
