package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c89 {
    public final xh3 a;
    public final y68 b;
    public final y68 c;
    public long d;
    public ekb e;

    public c89(xh3 xh3Var) {
        xh3Var.getClass();
        this.a = xh3Var;
        Boolean bool = Boolean.FALSE;
        this.b = j.f(bool);
        this.c = j.f(bool);
    }

    public final void a() {
        ekb ekbVar = this.e;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.e = null;
        Boolean bool = Boolean.FALSE;
        ((tbb) this.b).setValue(bool);
        ((tbb) this.c).setValue(bool);
    }

    public final boolean b() {
        return ((Boolean) ((tbb) this.b).getValue()).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) ((tbb) this.c).getValue()).booleanValue();
    }

    public final void d() {
        ekb ekbVar = this.e;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.e = null;
        Boolean bool = Boolean.TRUE;
        ((tbb) this.b).setValue(bool);
        if (c()) {
            return;
        }
        ((tbb) this.c).setValue(bool);
        this.d = System.nanoTime();
    }

    public final void e(double d) {
        Boolean bool = Boolean.FALSE;
        ((tbb) this.b).setValue(bool);
        double dNanoTime = d - ((System.nanoTime() - this.d) / 1.0E9d);
        if (dNanoTime <= 0.0d) {
            ((tbb) this.c).setValue(bool);
            return;
        }
        ekb ekbVar = this.e;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.e = wye.e(this.a, null, null, new cw(dNanoTime, this, jf3Var, 4), 3);
    }
}
