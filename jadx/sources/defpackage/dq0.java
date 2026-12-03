package defpackage;

import androidx.media3.common.b;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dq0 implements i49 {
    public boolean B1;
    public boolean C1;
    public mu7 E1;
    public tw3 G1;
    public int X;
    public y8a Y;
    public b[] Z;
    public final int b;
    public tr9 d;
    public int e;
    public h49 f;
    public dxb g;
    public long y1;
    public long z1;
    public final Object a = new Object();
    public final hs3 c = new hs3(29, false);
    public long A1 = Long.MIN_VALUE;
    public b8c D1 = b8c.a;
    public long F1 = -9223372036854775807L;

    public dq0(int i) {
        this.b = i;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean k(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public final void A(b[] bVarArr, y8a y8aVar, long j, long j2, mu7 mu7Var) {
        crf.q(!this.B1);
        this.Y = y8aVar;
        this.E1 = mu7Var;
        G();
        if (this.A1 == Long.MIN_VALUE) {
            this.A1 = j;
        }
        this.Z = bVarArr;
        this.y1 = j2;
        v(bVarArr, j, j2, mu7Var);
    }

    public final void B(long j, boolean z, boolean z2) {
        this.B1 = false;
        this.z1 = j;
        this.A1 = j;
        if (!z2) {
            y8a y8aVar = this.Y;
            y8aVar.getClass();
            z2 = y8aVar.j(j - this.y1) != 0;
        }
        q(j, z, z2);
    }

    public abstract int D(b bVar);

    public int E() {
        return 0;
    }

    public boolean F(long j) {
        return false;
    }

    public final void G() {
        mu7 mu7Var;
        if (this.D1.p() || (mu7Var = this.E1) == null) {
            this.F1 = -9223372036854775807L;
            return;
        }
        int iB = this.D1.b(mu7Var.a);
        if (iB == -1) {
            this.F1 = -9223372036854775807L;
            return;
        }
        this.F1 = this.D1.f(iB, new z7c(), false).d;
        int i = mu7Var.b;
        if (i != -1) {
            this.F1 = kc.c.a(i).e[mu7Var.c];
            return;
        }
        int i2 = mu7Var.e;
        if (i2 != -1) {
            kc.c.a(i2).getClass();
            this.F1 = 0L;
        }
    }

    public final ExoPlaybackException b(Throwable th, b bVar, boolean z, int i) {
        int iD;
        if (bVar == null || this.C1) {
            iD = 4;
        } else {
            this.C1 = true;
            try {
                iD = D(bVar) & 7;
                this.C1 = false;
            } catch (ExoPlaybackException unused) {
                this.C1 = false;
                iD = 4;
            } catch (Throwable th2) {
                this.C1 = false;
                throw th2;
            }
        }
        return new ExoPlaybackException(1, th, i, h(), this.e, bVar, bVar == null ? 4 : iD, this.E1, z);
    }

    public long e(long j, long j2) {
        if (this.X == 1) {
            return (m() || j()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public us7 f() {
        return null;
    }

    public abstract String h();

    public final boolean i() {
        return this.A1 == Long.MIN_VALUE;
    }

    public abstract boolean j();

    public abstract boolean m();

    public final int y(hs3 hs3Var, gr3 gr3Var, int i) {
        boolean z = (i & 1) != 0;
        y8a y8aVar = this.Y;
        y8aVar.getClass();
        int iM = y8aVar.m(hs3Var, gr3Var, i);
        if (iM == -4) {
            if (gr3Var.g(4)) {
                if (!z) {
                    this.A1 = Long.MIN_VALUE;
                }
                return this.B1 ? -4 : -3;
            }
            long j = gr3Var.g + this.y1;
            gr3Var.g = j;
            if (!z) {
                this.A1 = Math.max(this.A1, j);
                return iM;
            }
        } else if (iM == -5) {
            b bVar = (b) hs3Var.c;
            bVar.getClass();
            long j2 = bVar.u;
            if (j2 != Long.MAX_VALUE) {
                e75 e75VarA = bVar.a();
                e75VarA.t = j2 + this.y1;
                hs3Var.c = new b(e75VarA);
            }
        }
        return iM;
    }

    public abstract void z(long j, long j2);

    public void c() {
    }

    public void n() {
    }

    public void r() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void x() {
    }

    public void C(float f, float f2) {
    }

    @Override // defpackage.i49
    public void d(int i, Object obj) {
    }

    public void o(boolean z, boolean z2) {
    }

    public void q(long j, boolean z, boolean z2) {
    }

    public void v(b[] bVarArr, long j, long j2, mu7 mu7Var) {
    }
}
