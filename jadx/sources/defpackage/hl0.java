package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hl0 extends gm6 {
    public static final /* synthetic */ long X = b50.a.objectFieldOffset(hl0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final ji1 e;
    public d94 f;
    public final /* synthetic */ jl0 g;

    public hl0(jl0 jl0Var, ji1 ji1Var) {
        this.g = jl0Var;
        this.e = ji1Var;
    }

    @Override // defpackage.gm6
    public final boolean l() {
        return false;
    }

    @Override // defpackage.gm6
    public final void m(Throwable th) throws DispatchException {
        ji1 ji1Var = this.e;
        if (th != null) {
            ee eeVarF = ji1Var.F(new o13(th, false), null);
            if (eeVarF != null) {
                ji1Var.r(eeVarF);
                il0 il0Var = (il0) b50.a.getObjectVolatile(this, X);
                if (il0Var != null) {
                    il0Var.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = jl0.b;
        jl0 jl0Var = this.g;
        if (atomicIntegerFieldUpdater.decrementAndGet(jl0Var) == 0) {
            wx3[] wx3VarArr = jl0Var.a;
            ArrayList arrayList = new ArrayList(wx3VarArr.length);
            for (wx3 wx3Var : wx3VarArr) {
                arrayList.add(wx3Var.getCompleted());
            }
            ji1Var.resumeWith(arrayList);
        }
    }
}
