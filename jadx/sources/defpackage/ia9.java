package defpackage;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes2.dex */
public final class ia9 extends i0 {
    public g0 a;
    public yh b;
    public n0 c;
    public v0 d;
    public x e;

    public ia9(yh yhVar, byte[] bArr, v0 v0Var, byte[] bArr2) {
        this.a = new g0(bArr2 != null ? is0.b : is0.a);
        this.b = yhVar;
        this.c = new vm3(bArr);
        this.d = v0Var;
        this.e = bArr2 == null ? null : new mm3(bArr2, 0);
    }

    public static ia9 l(Object obj) {
        if (obj instanceof ia9) {
            return (ia9) obj;
        }
        if (obj != null) {
            t0 t0VarX = t0.x(obj);
            ia9 ia9Var = new ia9();
            Enumeration enumerationZ = t0VarX.z();
            g0 g0VarV = g0.v(enumerationZ.nextElement());
            ia9Var.a = g0VarV;
            int iB = g0VarV.B();
            if (iB >= 0 && iB <= 1) {
                ia9Var.b = yh.l(enumerationZ.nextElement());
                ia9Var.c = n0.v(enumerationZ.nextElement());
                int i = -1;
                while (enumerationZ.hasMoreElements()) {
                    vn0 vn0Var = (vn0) enumerationZ.nextElement();
                    int i2 = vn0Var.c;
                    if (i2 <= i) {
                        oq3.n("invalid optional field in private key info");
                        return null;
                    }
                    if (i2 == 0) {
                        ia9Var.d = (v0) v0.c.e(vn0Var, false);
                    } else {
                        if (i2 != 1) {
                            oq3.n("unknown optional field in private key info");
                            return null;
                        }
                        if (iB < 1) {
                            oq3.n("'publicKey' requires version v2(1) or later");
                            return null;
                        }
                        ia9Var.e = (x) x.b.e(vn0Var, false);
                    }
                    i = i2;
                }
                return ia9Var;
            }
            oq3.n("invalid version for private key info");
        }
        return null;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(5);
        b0Var.d(this.a);
        b0Var.d(this.b);
        b0Var.d(this.c);
        v0 v0Var = this.d;
        int i = 2;
        int i2 = 128;
        if (v0Var != null) {
            b0Var.d(new vn0(i, i2, 0, v0Var, 1));
        }
        x xVar = this.e;
        if (xVar != null) {
            b0Var.d(new vn0(i, i2, 1, xVar, 1));
        }
        an3 an3Var = new an3(b0Var, 0);
        an3Var.d = -1;
        return an3Var;
    }

    public final n0 n() {
        return new vm3(this.c.a);
    }

    public final q0 o() {
        return q0.s(this.c.a);
    }

    public ia9(yh yhVar, i0 i0Var, v0 v0Var, byte[] bArr) {
        this(yhVar, i0Var.c().j(), v0Var, bArr);
    }
}
