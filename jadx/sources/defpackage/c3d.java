package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c3d extends h0 implements j3d {
    public static final BigInteger g = BigInteger.valueOf(1);
    public final h3d a;
    public final hg4 b;
    public final a3d c;
    public final BigInteger d;
    public final BigInteger e;
    public final byte[] f;

    public c3d(hg4 hg4Var, a3d a3dVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        int[] iArr;
        this.b = hg4Var;
        this.c = a3dVar;
        this.d = bigInteger;
        this.e = bigInteger2;
        this.f = bArr;
        g05 g05Var = hg4Var.a;
        if (g05Var.a() == 1) {
            BigInteger bigIntegerB = g05Var.b();
            h3d h3dVar = new h3d();
            h3dVar.a = j3d.s0;
            h3dVar.b = new f0(bigIntegerB);
            this.a = h3dVar;
            return;
        }
        if (g05Var.a() <= 1 || !g05Var.b().equals(eg4.c) || !(g05Var instanceof sd5)) {
            oq3.n("'curve' is of an unsupported type");
            throw null;
        }
        int[] iArr2 = ((sd5) g05Var).b.a;
        if (iArr2 == null) {
            iArr = null;
        } else {
            iArr = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        }
        if (iArr.length == 3) {
            this.a = new h3d(iArr[2], iArr[1], 0, 0);
        } else if (iArr.length == 5) {
            this.a = new h3d(iArr[4], iArr[1], iArr[2], iArr[3]);
        } else {
            oq3.n("Only trinomial and pentomial curves are supported");
            throw null;
        }
    }

    @Override // defpackage.h0
    public final p0 a() {
        vz9 vz9Var = new vz9(3);
        vz9Var.m(new f0(g));
        vz9Var.m(this.a);
        a3d a3dVar = new a3d();
        a3dVar.d = null;
        hg4 hg4Var = this.b;
        a3dVar.b = hg4Var;
        a3dVar.c = this.f;
        if (hg4Var.a.a() == 1) {
            a3dVar.d = j3d.s0;
        } else {
            g05 g05Var = hg4Var.a;
            if (g05Var.a() <= 1 || !g05Var.b().equals(eg4.c) || !(g05Var instanceof sd5)) {
                oq3.n("This type of ECCurve is not implemented");
                return null;
            }
            a3dVar.d = j3d.t0;
        }
        vz9Var.m(a3dVar);
        vz9Var.m(this.c);
        vz9Var.m(new f0(this.d));
        BigInteger bigInteger = this.e;
        if (bigInteger != null) {
            vz9Var.m(new f0(bigInteger));
        }
        return new zm3(vz9Var);
    }
}
