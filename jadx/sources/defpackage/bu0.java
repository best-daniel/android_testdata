package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bu0 extends u75 {
    public final /* synthetic */ int b = 1;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu0(ai8 ai8Var, q21 q21Var) {
        super(q21Var);
        this.c = ai8Var;
    }

    @Override // defpackage.u75, defpackage.ygb
    public final long H(z11 z11Var, long j) throws Exception {
        switch (this.b) {
            case 0:
                try {
                    return super.H(z11Var, j);
                } catch (Exception e) {
                    this.c = e;
                    throw e;
                }
            default:
                try {
                    return super.H(z11Var, j);
                } catch (IOException e2) {
                    ((ai8) this.c).d = e2;
                    throw e2;
                }
        }
    }

    public /* synthetic */ bu0(ygb ygbVar) {
        super(ygbVar);
    }
}
