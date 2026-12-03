package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class hn3 extends y0f {
    public final k70 c;
    public final ol9 d;
    public final short e;
    public final hk5 f;
    public final int g;
    public final int h;
    public final int i;
    public final qg4 j;

    public hn3(short s) {
        this.e = s;
        if (s == 32) {
            this.f = new hk5((short) 1);
            this.d = new w4c(7);
            this.h = 32;
            this.g = 32;
            this.i = 32;
            wtc wtcVar = new wtc(3);
            this.c = wtcVar;
            SecureRandom secureRandomB = tk3.b();
            wtcVar.b = secureRandomB == null ? tk3.b() : secureRandomB;
            ((rk3) tk3.d.get()).getClass();
            return;
        }
        if (s == 33) {
            this.f = new hk5((short) 3);
            this.d = new lpc(4);
            this.h = 64;
            this.g = 56;
            this.i = 56;
            jcc jccVar = new jcc(7, false);
            this.c = jccVar;
            SecureRandom secureRandomB2 = tk3.b();
            jccVar.b = secureRandomB2 == null ? tk3.b() : secureRandomB2;
            ((rk3) tk3.d.get()).getClass();
            return;
        }
        switch (s) {
            case 16:
                this.f = new hk5((short) 1);
                qg4 qg4Var = new qg4(xl3.e("P-256"));
                this.j = qg4Var;
                this.d = new pm7();
                this.g = 32;
                this.h = 32;
                this.i = 65;
                hs3 hs3Var = new hs3(16, false);
                this.c = hs3Var;
                SecureRandom secureRandomB3 = tk3.b();
                qg4Var.d.bitLength();
                hs3Var.c = secureRandomB3 == null ? tk3.b() : secureRandomB3;
                hs3Var.b = qg4Var;
                njf.a(qg4Var.a);
                ((rk3) tk3.d.get()).getClass();
                return;
            case 17:
                this.f = new hk5((short) 2);
                qg4 qg4Var2 = new qg4(xl3.e("P-384"));
                this.j = qg4Var2;
                this.d = new pm7();
                this.g = 48;
                this.h = 48;
                this.i = 97;
                hs3 hs3Var2 = new hs3(16, false);
                this.c = hs3Var2;
                SecureRandom secureRandomB4 = tk3.b();
                qg4Var2.d.bitLength();
                hs3Var2.c = secureRandomB4 == null ? tk3.b() : secureRandomB4;
                hs3Var2.b = qg4Var2;
                njf.a(qg4Var2.a);
                ((rk3) tk3.d.get()).getClass();
                return;
            case 18:
                this.f = new hk5((short) 3);
                qg4 qg4Var3 = new qg4(xl3.e("P-521"));
                this.j = qg4Var3;
                this.d = new pm7();
                this.g = 66;
                this.h = 64;
                this.i = 133;
                hs3 hs3Var3 = new hs3(16, false);
                this.c = hs3Var3;
                SecureRandom secureRandomB5 = tk3.b();
                qg4Var3.d.bitLength();
                hs3Var3.c = secureRandomB5 == null ? tk3.b() : secureRandomB5;
                hs3Var3.b = qg4Var3;
                njf.a(qg4Var3.a);
                ((rk3) tk3.d.get()).getClass();
                return;
            default:
                oq3.n("invalid kem id");
                throw null;
        }
    }

    @Override // defpackage.y0f
    public final byte[] a(byte[] bArr, c96 c96Var) {
        gv gvVarC = c(bArr);
        gv gvVar = (gv) c96Var.c;
        ol9 ol9Var = this.d;
        ol9Var.G(gvVar);
        byte[] bArr2 = new byte[ol9Var.E()];
        ol9Var.k(gvVarC, bArr2, 0);
        return f(bArr2, hrd.f(bArr, g((gv) c96Var.b)));
    }

    @Override // defpackage.y0f
    public final c96 b(byte[] bArr) {
        if (bArr.length != this.g) {
            oq3.n("'skEncoded' has invalid length");
            return null;
        }
        short s = this.e;
        if (s == 32) {
            q2d q2dVar = new q2d(bArr);
            return new c96(19, q2dVar.b(), q2dVar);
        }
        if (s == 33) {
            s2d s2dVar = new s2d(bArr);
            return new c96(19, s2dVar.b(), s2dVar);
        }
        switch (s) {
            case 16:
            case 17:
            case 18:
                BigInteger bigInteger = new BigInteger(1, bArr);
                qg4 qg4Var = this.j;
                jh4 jh4Var = new jh4(bigInteger, qg4Var);
                return new c96(19, new kh4(new h15(0).c(qg4Var.c, jh4Var.b()), qg4Var), jh4Var);
            default:
                oq3.j("invalid kem id");
                return null;
        }
    }

    @Override // defpackage.y0f
    public final gv c(byte[] bArr) {
        if (bArr.length != this.i) {
            oq3.n("'pkEncoded' has invalid length");
            return null;
        }
        short s = this.e;
        if (s == 32) {
            return new r2d(bArr);
        }
        if (s == 33) {
            return new t2d(bArr);
        }
        switch (s) {
            case 16:
            case 17:
            case 18:
                if (bArr[0] == 4) {
                    qg4 qg4Var = this.j;
                    return new kh4(qg4Var.a.g(bArr), qg4Var);
                }
                oq3.n("'pkEncoded' has invalid format");
                return null;
            default:
                oq3.j("invalid kem id");
                return null;
        }
    }

    @Override // defpackage.y0f
    public final byte[][] d(gv gvVar) {
        c96 c96VarK = this.c.k();
        gv gvVar2 = (gv) c96VarK.c;
        ol9 ol9Var = this.d;
        ol9Var.G(gvVar2);
        byte[] bArr = new byte[ol9Var.E()];
        ol9Var.k(gvVar, bArr, 0);
        byte[] bArrG = g((gv) c96VarK.b);
        return new byte[][]{f(bArr, hrd.f(bArrG, g(gvVar))), bArrG};
    }

    public final byte[] f(byte[] bArr, byte[] bArr2) {
        byte[] bArrB = pob.b("KEM");
        byte[] bArr3 = new byte[2];
        eof.k(this.e, bArr3, 0);
        byte[] bArrF = hrd.f(bArrB, bArr3);
        return this.f.a(this.f.b("eae_prk", null, bArrF, bArr), bArrF, "shared_secret", bArr2, this.h);
    }

    public final byte[] g(gv gvVar) {
        short s = this.e;
        if (s == 32) {
            return hrd.e(((r2d) gvVar).b);
        }
        if (s == 33) {
            return hrd.e(((t2d) gvVar).b);
        }
        switch (s) {
            case 16:
            case 17:
            case 18:
                return ((kh4) gvVar).c.e();
            default:
                oq3.j("invalid kem id");
                return null;
        }
    }
}
