package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f2c extends u14 implements c63, r1c {
    public u5c E1;
    public Function1 F1;
    public Function1 G1;
    public Function1 H1;
    public ekb I1;
    public final c34 J1 = vbb.b(new eda(this, 20));
    public fn9 K1 = fn9.e;

    public f2c(u5c u5cVar, Function1 function1, Function1 function2, Function1 function3) {
        this.E1 = u5cVar;
        this.F1 = function1;
        this.G1 = function2;
        this.H1 = function3;
    }

    @Override // defpackage.t08
    public final void S0() {
        u5c u5cVar = this.E1;
        u5cVar.c = m9c.c;
        u5cVar.b = this;
    }

    @Override // defpackage.r1c
    public final q1c T() {
        return (q1c) this.J1.getValue();
    }

    @Override // defpackage.t08
    public final void T0() {
        u5c u5cVar = this.E1;
        u5cVar.c = m9c.b;
        u5cVar.b = null;
    }

    @Override // defpackage.r1c
    public final long j(uv6 uv6Var) {
        return m(uv6Var).f();
    }

    @Override // defpackage.r1c
    public final fn9 m(uv6 uv6Var) {
        if (!this.B1) {
            return this.K1;
        }
        fn9 fn9Var = (fn9) this.H1.invoke(uv6Var);
        if (fn9Var == null) {
            return this.K1;
        }
        this.K1 = fn9Var;
        return fn9Var;
    }
}
