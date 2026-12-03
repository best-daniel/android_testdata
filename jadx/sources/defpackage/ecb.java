package defpackage;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class ecb extends zp0 {
    public static final HashSet c;

    static {
        HashSet hashSet = new HashSet();
        c = hashSet;
        hashSet.add(nm0.c1);
        hashSet.add(nm0.d1);
        hashSet.add(nm0.e1);
        hashSet.add(nm0.f1);
        hashSet.add(nm0.g1);
        hashSet.add(nm0.h1);
        hashSet.add(nm0.i1);
        hashSet.add(nm0.j1);
        hashSet.add(nm0.k1);
        hashSet.add(nm0.l1);
        hashSet.add(nm0.m1);
        hashSet.add(nm0.n1);
        hashSet.add(nm0.o1);
        hashSet.add(nm0.p1);
        hashSet.add(nm0.q1);
        hashSet.add(nm0.r1);
        hashSet.add(nm0.s1);
        hashSet.add(nm0.t1);
        hashSet.add(nm0.u1);
        hashSet.add(nm0.v1);
        hashSet.add(nm0.w1);
        hashSet.add(nm0.x1);
        hashSet.add(nm0.y1);
        hashSet.add(nm0.z1);
        hashSet.add(nm0.A1);
        hashSet.add(nm0.B1);
        hashSet.add(nm0.C1);
        hashSet.add(nm0.D1);
        hashSet.add(nm0.E1);
        hashSet.add(nm0.F1);
        hashSet.add(nm0.G1);
        hashSet.add(nm0.H1);
        hashSet.add(nm0.I1);
        hashSet.add(nm0.J1);
        hashSet.add(nm0.K1);
        hashSet.add(nm0.L1);
        hashSet.add(nm0.M1);
        hashSet.add(nm0.N1);
        hashSet.add(nm0.O1);
        hashSet.add(nm0.P1);
        hashSet.add(nm0.Q1);
        hashSet.add(nm0.R1);
        hashSet.add(nm0.S1);
        hashSet.add(nm0.T1);
    }

    @Override // defpackage.l70
    public final PublicKey a(vqb vqbVar) {
        xm0 xm0Var = new xm0();
        xm0Var.a = (hcb) gg9.a(vqbVar);
        return xm0Var;
    }

    @Override // defpackage.l70
    public final PrivateKey b(ia9 ia9Var) {
        wm0 wm0Var = new wm0();
        wm0Var.b = ia9Var.d;
        wm0Var.a = (gcb) krf.b(ia9Var);
        return wm0Var;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof wm0) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((wm0) key).getEncoded());
            }
        } else {
            if (!(key instanceof xm0)) {
                throw new InvalidKeySpecException(hh3.n(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((xm0) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(oe9.l(cls, "Unknown key specification: ", "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof wm0) || (key instanceof xm0)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
