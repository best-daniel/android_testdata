package defpackage;

import androidx.compose.foundation.lazy.layout.c;
import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g07 implements iz6 {
    public final p07 a;
    public final f07 b;
    public final oy6 c;
    public final c d;

    public g07(p07 p07Var, f07 f07Var, oy6 oy6Var, c cVar) {
        this.a = p07Var;
        this.b = f07Var;
        this.c = oy6Var;
        this.d = cVar;
    }

    @Override // defpackage.iz6
    public final int a() {
        return this.b.b().b;
    }

    @Override // defpackage.iz6
    public final Object b(int i) {
        Object objB = this.d.b(i);
        return objB == null ? this.b.c(i) : objB;
    }

    @Override // defpackage.iz6
    public final Object c(int i) {
        return this.b.a(i);
    }

    @Override // defpackage.iz6
    public final int d(Object obj) {
        return this.d.a(obj);
    }

    @Override // defpackage.iz6
    public final void e(int i, Object obj, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-462424778);
        int i3 = (qc5Var.e(i) ? 4 : 2) | i2 | (qc5Var.i(obj) ? 32 : 16) | (qc5Var.g(this) ? 256 : 128);
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            i6f.a(obj, i, this.a.r, xse.k(-824725566, new g18(this, i, 11), qc5Var), qc5Var, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(this, i, obj, i2, 22);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g07)) {
            return false;
        }
        return rg6.d(this.b, ((g07) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
