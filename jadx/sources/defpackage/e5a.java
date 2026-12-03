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
public final class e5a extends zp0 {
    public static final HashSet c;

    static {
        HashSet hashSet = new HashSet();
        c = hashSet;
        hashSet.add(nm0.c3);
        hashSet.add(nm0.d3);
        hashSet.add(nm0.e3);
    }

    public e5a() {
        super(c);
    }

    @Override // defpackage.l70
    public final PublicKey a(vqb vqbVar) {
        tm0 tm0Var = new tm0();
        tm0Var.a = (i5a) gg9.a(vqbVar);
        return tm0Var;
    }

    @Override // defpackage.l70
    public final PrivateKey b(ia9 ia9Var) {
        sm0 sm0Var = new sm0();
        sm0Var.b = ia9Var.d;
        sm0Var.a = (h5a) krf.b(ia9Var);
        return sm0Var;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof sm0) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((sm0) key).getEncoded());
            }
        } else {
            if (!(key instanceof tm0)) {
                throw new InvalidKeySpecException(hh3.n(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((tm0) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(oe9.l(cls, "Unknown key specification: ", "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof sm0) || (key instanceof tm0)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
