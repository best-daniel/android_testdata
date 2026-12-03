package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c43 extends a5 {
    public final xh3 c;
    public bb5 d;
    public l21 e;
    public ekb f;
    public boolean g;

    public c43(xh3 xh3Var, s69 s69Var) {
        super(s69Var);
        this.c = xh3Var;
        this.d = new qq(2, null, 3);
    }

    @Override // defpackage.a5
    public final void A() {
        x();
        if (super.u()) {
            this.g = true;
            this.e = a4f.a(-2, d21.a, null, 4);
            this.f = wye.e(this.c, null, null, new gk1(this, null, 24), 3);
        }
    }

    public final void F(boolean z) {
        ekb ekbVar;
        if (!z && super.u() && (ekbVar = this.f) != null && !ekbVar.isActive()) {
            x();
        }
        ((eo0) this.a).f(z);
        ((do0) this.b).f(z);
    }

    @Override // defpackage.a5
    public final void x() {
        l21 l21Var = this.e;
        if (l21Var != null) {
            l21Var.e(new CancellationException("onBack cancelled"), true);
        }
        ekb ekbVar = this.f;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.e = null;
        this.f = null;
        this.g = false;
    }

    @Override // defpackage.a5
    public final void y() {
        if (this.e != null && !this.g) {
            x();
        }
        jf3 jf3Var = null;
        if (this.e == null) {
            this.g = false;
            this.e = a4f.a(-2, d21.a, null, 4);
            this.f = wye.e(this.c, null, null, new gk1(this, jf3Var, 24), 3);
        }
        l21 l21Var = this.e;
        if (l21Var != null) {
            l21Var.j(null);
        }
        this.g = false;
    }

    @Override // defpackage.a5
    public final void z(co0 co0Var) {
        l21 l21Var = this.e;
        if (l21Var != null) {
            l21Var.m(co0Var);
        }
    }
}
