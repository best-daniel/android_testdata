package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i4d extends i0 {
    public final byte[] X;
    public final int Y;
    public final int a;
    public final int b;
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;
    public final int g;

    public i4d(t0 t0Var) {
        int iB;
        g0 g0VarV = g0.v(t0Var.y(0));
        if (!g0VarV.y(0) && !g0VarV.y(1)) {
            oq3.n("unknown version of sequence");
            throw null;
        }
        this.a = g0VarV.B();
        if (t0Var.size() != 2 && t0Var.size() != 3) {
            oq3.n("key sequence wrong size");
            throw null;
        }
        t0 t0VarX = t0.x(t0Var.y(1));
        this.b = g0.v(t0VarX.y(0)).B();
        this.c = hrd.e(n0.v(t0VarX.y(1)).a);
        this.d = hrd.e(n0.v(t0VarX.y(2)).a);
        this.e = hrd.e(n0.v(t0VarX.y(3)).a);
        this.f = hrd.e(n0.v(t0VarX.y(4)).a);
        if (t0VarX.size() == 6) {
            vn0 vn0VarV = vn0.v(t0VarX.y(5));
            if (vn0VarV.c != 0) {
                oq3.n("unknown tag in XMSSPrivateKey");
                throw null;
            }
            iB = ((g0) g0.c.e(vn0VarV, false)).B();
        } else {
            if (t0VarX.size() != 5) {
                oq3.n("keySeq should be 5 or 6 in length");
                throw null;
            }
            iB = -1;
        }
        this.g = iB;
        if (t0Var.size() != 3) {
            this.Y = 0;
            this.X = null;
            return;
        }
        vn0 vn0VarV2 = vn0.v(t0Var.y(2));
        int i = vn0VarV2.c;
        if (i != 0 && i != 1) {
            oq3.n("unknown bdsState choice in XMSSPrivateKey");
            throw null;
        }
        this.Y = i;
        this.X = hrd.e(((n0) n0.b.e(vn0VarV2, true)).a);
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(3);
        int i = this.g;
        b0Var.d(i >= 0 ? g0.f : g0.e);
        b0 b0Var2 = new b0(0, false);
        b0Var2.d(g0.E(this.b));
        b0Var2.d(new vm3(this.c));
        b0Var2.d(new vm3(this.d));
        b0Var2.d(new vm3(this.e));
        b0Var2.d(new vm3(this.f));
        if (i >= 0) {
            b0Var2.d(new vn0(2, 128, 0, g0.E(i), 1));
        }
        an3 an3Var = new an3(b0Var2, 0);
        an3Var.d = -1;
        b0Var.d(an3Var);
        byte[] bArr = this.X;
        if (bArr != null) {
            b0Var.d(new vn0(true, this.Y, (a0) new vm3(bArr), 1));
        }
        an3 an3Var2 = new an3(b0Var, 0);
        an3Var2.d = -1;
        return an3Var2;
    }

    public i4d(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i2) {
        this.a = 1;
        this.Y = 1;
        this.b = i;
        this.c = hrd.e(bArr);
        this.d = hrd.e(bArr2);
        this.e = hrd.e(bArr3);
        this.f = hrd.e(bArr4);
        this.X = hrd.e(bArr5);
        this.g = i2;
    }

    public i4d(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.a = 0;
        this.Y = 1;
        this.b = i;
        this.c = hrd.e(bArr);
        this.d = hrd.e(bArr2);
        this.e = hrd.e(bArr3);
        this.f = hrd.e(bArr4);
        this.X = hrd.e(bArr5);
        this.g = -1;
    }
}
