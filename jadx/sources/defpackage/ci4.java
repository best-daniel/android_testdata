package defpackage;

import com.google.crypto.tink.shaded.protobuf.a;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ci4 extends g1 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ci4(Class cls, be[] beVarArr, int i) {
        super(cls, beVarArr);
        this.d = i;
    }

    public static ls6 I(zl5 zl5Var, pk4 pk4Var, di4 di4Var, int i) {
        th4 th4VarB = uh4.B();
        th4VarB.h();
        ((uh4) th4VarB.b).E(zl5Var);
        th4VarB.h();
        ((uh4) th4VarB.b).C(pk4Var);
        th4VarB.h();
        ((uh4) th4VarB.b).D(di4Var);
        uh4 uh4Var = (uh4) th4VarB.d();
        ph4 ph4VarY = qh4.y();
        ph4VarY.h();
        ((qh4) ph4VarY.b).A(uh4Var);
        return new ls6((qh4) ph4VarY.d(), i);
    }

    public static t2a J(zl5 zl5Var, int i) {
        BigInteger bigInteger = RSAKeyGenParameterSpec.F4;
        u2a u2aVarZ = v2a.z();
        u2aVarZ.h();
        ((v2a) u2aVarZ.b).A(zl5Var);
        v2a v2aVar = (v2a) u2aVarZ.d();
        s2a s2aVarA = t2a.A();
        s2aVarA.h();
        ((t2a) s2aVarA.b).D(v2aVar);
        s2aVarA.h();
        ((t2a) s2aVarA.b).C(i);
        byte[] byteArray = bigInteger.toByteArray();
        z41 z41VarF = c51.f(byteArray, 0, byteArray.length);
        s2aVarA.h();
        ((t2a) s2aVarA.b).E(z41VarF);
        return (t2a) s2aVarA.d();
    }

    public static b3a K(zl5 zl5Var, zl5 zl5Var2, int i, int i2) {
        BigInteger bigInteger = RSAKeyGenParameterSpec.F4;
        c3a c3aVarB = d3a.B();
        c3aVarB.h();
        ((d3a) c3aVarB.b).E(zl5Var);
        c3aVarB.h();
        ((d3a) c3aVarB.b).C(zl5Var2);
        c3aVarB.h();
        ((d3a) c3aVarB.b).D(i);
        d3a d3aVar = (d3a) c3aVarB.d();
        a3a a3aVarA = b3a.A();
        a3aVarA.h();
        ((b3a) a3aVarA.b).D(d3aVar);
        a3aVarA.h();
        ((b3a) a3aVarA.b).C(i2);
        byte[] byteArray = bigInteger.toByteArray();
        z41 z41VarF = c51.f(byteArray, 0, byteArray.length);
        a3aVarA.h();
        ((b3a) a3aVarA.b).E(z41VarF);
        return (b3a) a3aVarA.d();
    }

    @Override // defpackage.g1
    public final void H(a aVar) throws GeneralSecurityException {
        switch (this.d) {
            case 0:
                xh4 xh4Var = (xh4) aVar;
                mnc.f(xh4Var.z());
                qye.h(xh4Var.y().y());
                break;
            case 1:
                ni4 ni4Var = (ni4) aVar;
                mnc.f(ni4Var.z());
                be[] beVarArr = {new be(10, jg9.class)};
                HashMap map = new HashMap();
                be beVar = beVarArr[0];
                boolean zContainsKey = map.containsKey(beVar.a);
                Class cls = beVar.a;
                if (!zContainsKey) {
                    map.put(cls, beVar);
                    Class cls2 = beVarArr[0].a;
                    Collections.unmodifiableMap(map);
                    qi4 qi4VarY = ni4Var.y();
                    mnc.f(qi4VarY.z());
                    if (qi4VarY.y().size() != 32) {
                        s16.m("invalid Ed25519 public key: incorrect key length");
                        break;
                    } else if (ni4Var.x().size() != 32) {
                        s16.m("invalid Ed25519 private key: incorrect key length");
                        break;
                    }
                } else {
                    oq3.n(hh3.i(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    break;
                }
                break;
            case 2:
                x2a x2aVar = (x2a) aVar;
                mnc.f(x2aVar.E());
                mnc.c(new BigInteger(1, x2aVar.C().z().i()).bitLength());
                mnc.d(new BigInteger(1, x2aVar.C().y().i()));
                qye.g(x2aVar.C().A().y());
                break;
            default:
                f3a f3aVar = (f3a) aVar;
                mnc.f(f3aVar.E());
                mnc.c(new BigInteger(1, f3aVar.C().z().i()).bitLength());
                mnc.d(new BigInteger(1, f3aVar.C().y().i()));
                qye.i(f3aVar.C().A());
                break;
        }
    }

    @Override // defpackage.g1
    public int h() {
        switch (this.d) {
            case 0:
                return 2;
            case 1:
            default:
                return super.h();
            case 2:
                return 2;
        }
    }

    @Override // defpackage.g1
    public final String r() {
        switch (this.d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey";
            default:
                return "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey";
        }
    }

    @Override // defpackage.g1
    public final y0 u() {
        switch (this.d) {
            case 0:
                return new ce(this);
            case 1:
                return new ce(this, (byte) 0);
            case 2:
                return new ce(this, (char) 0);
            default:
                return new ce(this, 0);
        }
    }

    @Override // defpackage.g1
    public final vq6 v() {
        int i = this.d;
        return vq6.ASYMMETRIC_PRIVATE;
    }

    @Override // defpackage.g1
    public final a x(c51 c51Var) {
        switch (this.d) {
            case 0:
                return xh4.B(c51Var, jv4.a());
            case 1:
                return ni4.B(c51Var, jv4.a());
            case 2:
                return x2a.G(c51Var, jv4.a());
            default:
                return f3a.G(c51Var, jv4.a());
        }
    }
}
