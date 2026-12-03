package androidx.compose.runtime;

import defpackage.bb5;
import defpackage.cf3;
import defpackage.ejf;
import defpackage.ekb;
import defpackage.i08;
import defpackage.jh3;
import defpackage.jkf;
import defpackage.jq9;
import defpackage.kh3;
import defpackage.lh3;
import defpackage.mqf;
import defpackage.ph3;
import defpackage.qkf;
import defpackage.wye;
import defpackage.y53;
import defpackage.z53;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements jq9, ph3 {
    public final lh3 a;
    public final bb5 b;
    public final cf3 c;
    public ekb d;

    public d(lh3 lh3Var, bb5 bb5Var) {
        this.a = lh3Var;
        this.b = bb5Var;
        this.c = qkf.a(lh3Var.plus(this));
    }

    @Override // defpackage.jq9
    public final void a() {
        ekb ekbVar = this.d;
        if (ekbVar != null) {
            ekbVar.y(new LeftCompositionCancellationException());
        }
        this.d = null;
    }

    @Override // defpackage.jq9
    public final void b() {
        ekb ekbVar = this.d;
        if (ekbVar != null) {
            ekbVar.y(new LeftCompositionCancellationException());
        }
        this.d = null;
    }

    @Override // defpackage.jq9
    public final void d() {
        ekb ekbVar = this.d;
        if (ekbVar != null) {
            ekbVar.cancel(mqf.a("Old job was still running!", null));
        }
        this.d = wye.e(this.c, null, null, this.b, 3);
    }

    @Override // defpackage.lh3
    public final Object fold(Object obj, bb5 bb5Var) {
        return bb5Var.invoke(obj, this);
    }

    @Override // defpackage.lh3
    public final jh3 get(kh3 kh3Var) {
        return jkf.j(this, kh3Var);
    }

    @Override // defpackage.jh3
    public final kh3 getKey() {
        return i08.c;
    }

    @Override // defpackage.ph3
    public final void i(lh3 lh3Var, Throwable th) throws Throwable {
        z53 z53Var = (z53) lh3Var.get(z53.b);
        if (z53Var != null) {
            ejf.c(th, new y53(0, z53Var, this));
        }
        ph3 ph3Var = (ph3) this.a.get(i08.c);
        if (ph3Var == null) {
            throw th;
        }
        ph3Var.i(lh3Var, th);
    }

    @Override // defpackage.lh3
    public final lh3 minusKey(kh3 kh3Var) {
        return jkf.q(this, kh3Var);
    }

    @Override // defpackage.lh3
    public final lh3 plus(lh3 lh3Var) {
        return jkf.u(this, lh3Var);
    }
}
