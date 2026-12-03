package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class d3d extends i0 implements k3d {
    public static final BigInteger f = BigInteger.valueOf(1);
    public i3d a;
    public b3d b;
    public g3d c;
    public BigInteger d;
    public BigInteger e;

    public d3d(pg4 pg4Var, g3d g3dVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        i3d i3dVar;
        b3d b3dVar = new b3d();
        b3dVar.c = null;
        b3dVar.a = pg4Var;
        b3dVar.b = hrd.e(bArr);
        h05 h05Var = pg4Var.a;
        int iA = h05Var.a();
        m0 m0Var = k3d.T0;
        if (iA == 1) {
            b3dVar.c = m0Var;
        } else {
            if (h05Var.a() <= 1 || !h05Var.b().equals(fg4.v) || !(h05Var instanceof td5)) {
                oq3.n("This type of ECCurve is not implemented");
                throw null;
            }
            b3dVar.c = k3d.U0;
        }
        this.b = b3dVar;
        this.c = g3dVar;
        this.d = bigInteger;
        this.e = bigInteger2;
        if (h05Var.a() == 1) {
            BigInteger bigIntegerB = h05Var.b();
            i3dVar = new i3d();
            i3dVar.a = m0Var;
            i3dVar.b = new g0(bigIntegerB);
        } else {
            if (h05Var.a() <= 1 || !h05Var.b().equals(fg4.v) || !(h05Var instanceof td5)) {
                oq3.n("'curve' is of an unsupported type");
                throw null;
            }
            int[] iArr = ((td5) h05Var).b.a;
            int[] iArr2 = iArr == null ? null : (int[]) iArr.clone();
            if (iArr2.length == 3) {
                i3dVar = new i3d(iArr2[2], iArr2[1], 0, 0);
            } else {
                if (iArr2.length != 5) {
                    oq3.n("Only trinomial and pentomial curves are supported");
                    throw null;
                }
                i3dVar = new i3d(iArr2[4], iArr2[1], iArr2[2], iArr2[3]);
            }
        }
        this.a = i3dVar;
    }

    public static d3d l(q0 q0Var) {
        i3d i3dVar;
        int iB;
        int iB2;
        int i;
        pg4 mg4Var;
        if (q0Var != null) {
            t0 t0VarX = t0.x(q0Var);
            d3d d3dVar = new d3d();
            if ((t0VarX.y(0) instanceof g0) && ((g0) t0VarX.y(0)).y(1)) {
                BigInteger bigIntegerX = ((g0) t0VarX.y(4)).x();
                d3dVar.d = bigIntegerX;
                if (t0VarX.size() == 6) {
                    d3dVar.e = ((g0) t0VarX.y(5)).x();
                }
                a0 a0VarY = t0VarX.y(1);
                if (a0VarY instanceof i3d) {
                    i3dVar = (i3d) a0VarY;
                } else if (a0VarY != null) {
                    t0 t0VarX2 = t0.x(a0VarY);
                    i3d i3dVar2 = new i3d();
                    i3dVar2.a = m0.y(t0VarX2.y(0));
                    i3dVar2.b = t0VarX2.y(1).c();
                    i3dVar = i3dVar2;
                } else {
                    i3dVar = null;
                }
                d3dVar.a = i3dVar;
                BigInteger bigInteger = d3dVar.e;
                t0 t0VarX3 = t0.x(t0VarX.y(2));
                b3d b3dVar = new b3d();
                b3dVar.c = null;
                m0 m0Var = i3dVar.a;
                q0 q0Var2 = i3dVar.b;
                b3dVar.c = m0Var;
                if (m0Var.r(k3d.T0)) {
                    mg4Var = new og4(((g0) q0Var2).x(), new BigInteger(1, n0.v(t0VarX3.y(0)).a), new BigInteger(1, n0.v(t0VarX3.y(1)).a), bigIntegerX, bigInteger, false);
                    b3dVar.a = mg4Var;
                } else {
                    if (!b3dVar.c.r(k3d.U0)) {
                        oq3.n("This type of ECCurve is not implemented");
                        return null;
                    }
                    t0 t0VarX4 = t0.x(q0Var2);
                    int iB3 = ((g0) t0VarX4.y(0)).B();
                    m0 m0Var2 = (m0) t0VarX4.y(1);
                    if (m0Var2.r(k3d.V0)) {
                        iB2 = g0.v(t0VarX4.y(2)).B();
                        iB = 0;
                        i = 0;
                    } else {
                        if (!m0Var2.r(k3d.W0)) {
                            oq3.n("This type of EC basis is not implemented");
                            return null;
                        }
                        t0 t0VarX5 = t0.x(t0VarX4.y(2));
                        int iB4 = g0.v(t0VarX5.y(0)).B();
                        int iB5 = g0.v(t0VarX5.y(1)).B();
                        iB = g0.v(t0VarX5.y(2)).B();
                        iB2 = iB4;
                        i = iB5;
                    }
                    mg4Var = new mg4(iB3, iB2, i, iB, new BigInteger(1, n0.v(t0VarX3.y(0)).a), new BigInteger(1, n0.v(t0VarX3.y(1)).a), bigIntegerX, bigInteger);
                    b3dVar.a = mg4Var;
                }
                if (t0VarX3.size() == 3) {
                    b3dVar.b = ((mm3) t0VarX3.y(2)).w();
                }
                d3dVar.b = b3dVar;
                a0 a0VarY2 = t0VarX.y(3);
                if (a0VarY2 instanceof g3d) {
                    d3dVar.c = (g3d) a0VarY2;
                    return d3dVar;
                }
                d3dVar.c = new g3d(mg4Var, ((n0) a0VarY2).a);
                return d3dVar;
            }
            oq3.n("bad version in X9ECParameters");
        }
        return null;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(6);
        b0Var.d(new g0(f));
        b0Var.d(this.a);
        b0Var.d(this.b);
        b0Var.d(this.c);
        b0Var.d(new g0(this.d));
        BigInteger bigInteger = this.e;
        if (bigInteger != null) {
            b0Var.d(new g0(bigInteger));
        }
        an3 an3Var = new an3(b0Var, 0);
        an3Var.d = -1;
        return an3Var;
    }
}
