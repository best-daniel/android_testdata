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
public final class as7 extends zp0 {
    public static final HashSet c;

    static {
        HashSet hashSet = new HashSet();
        c = hashSet;
        hashSet.add(nm0.Y0);
        hashSet.add(nm0.Z0);
        hashSet.add(nm0.a1);
        hashSet.add(nm0.b1);
    }

    public as7() {
        super(c);
    }

    @Override // defpackage.l70
    public final PublicKey a(vqb vqbVar) {
        im0 im0Var = new im0();
        im0Var.a = (ds7) gg9.a(vqbVar);
        return im0Var;
    }

    @Override // defpackage.l70
    public final PrivateKey b(ia9 ia9Var) {
        hm0 hm0Var = new hm0();
        hm0Var.b = ia9Var.d;
        hm0Var.a = (cs7) krf.b(ia9Var);
        return hm0Var;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof hm0) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((hm0) key).getEncoded());
            }
        } else {
            if (!(key instanceof im0)) {
                throw new InvalidKeySpecException(hh3.n(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((im0) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(oe9.l(cls, "Unknown key specification: ", "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof hm0) || (key instanceof im0)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
