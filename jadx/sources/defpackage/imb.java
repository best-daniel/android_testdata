package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class imb extends t08 implements dw6, gg5 {
    public jmb C1;
    public lia D1;
    public String E1;
    public boolean F1;
    public ot2 G1;
    public ekb I1;
    public final q58 H1 = j.c(0);
    public final b9a J1 = new b9a(this, 20);

    public imb(jmb jmbVar, lia liaVar, String str, boolean z, ot2 ot2Var) {
        this.C1 = jmbVar;
        this.D1 = liaVar;
        this.E1 = str;
        this.F1 = z;
        this.G1 = ot2Var;
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.t08
    public final void S0() {
        a1();
    }

    @Override // defpackage.t08
    public final void T0() {
        this.I1 = null;
    }

    public final void a1() {
        ekb ekbVar = this.I1;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        ot2 ot2Var = this.G1;
        if (ot2Var != null) {
            if (!ot2Var.b()) {
                ot2Var = null;
            }
            if (ot2Var == null) {
                return;
            }
            this.I1 = wye.e(O0(), null, null, new s6b(ot2Var, this, jf3Var, 2), 3);
        }
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        fs7Var.getClass();
        p09 p09VarZ = fs7Var.z(j);
        return ls7Var.w(p09VarZ.Y(), p09VarZ.U(), cn4.a, new lta(14, this, p09VarZ));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    @Override // defpackage.gg5
    public final void i0(we8 we8Var) {
        uv6 uv6VarD;
        int i;
        jmb jmbVar = this.C1;
        lia liaVar = this.D1;
        nf4 nf4Var = c28.a;
        is isVar = (is) kv2.f(this, j48.b);
        uv6 uv6Var = liaVar.b;
        if (uv6Var != null) {
            if (!uv6Var.r()) {
                uv6Var = null;
            }
            if (uv6Var == null || (uv6VarD = we8Var.D()) == null) {
                return;
            }
            uv6 uv6VarD2 = ((we8) uv6VarD).D();
            while (true) {
                uv6 uv6VarG = uv6VarD.g();
                if (uv6VarG == null || uv6VarG == uv6VarD2) {
                    break;
                } else {
                    uv6VarD = uv6VarG;
                }
            }
            if (isVar == null) {
                i = 0;
            } else {
                if (anf.i(isVar).D() != uv6VarD2) {
                    isVar = null;
                }
                if (isVar != null) {
                    i = isVar.I1;
                } else {
                    i = 0;
                }
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (uv6Var.I(we8Var, 0L) & 4294967295L));
            float fMax = Math.max((Float.intBitsToFloat((int) (uv6Var.I(uv6VarD, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(((int) (uv6VarD.m() & 4294967295L)) - i)) & 4294967295L)) & 4294967295L)) - ((int) (we8Var.c & 4294967295L))) - fIntBitsToFloat, 0.0f);
            if (fIntBitsToFloat == jmbVar.e && fMax == jmbVar.f) {
                return;
            }
            jmbVar.e = fIntBitsToFloat;
            jmbVar.f = fMax;
            oe9.q((obb) jmbVar.g, 1);
        }
    }
}
