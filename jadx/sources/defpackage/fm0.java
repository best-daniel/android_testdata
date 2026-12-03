package defpackage;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes2.dex */
public final class fm0 implements PrivateKey, Key {
    public transient sm7 a;
    public transient v0 b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fm0) {
            return hrd.k(hrd.e(this.a.c), hrd.e(((fm0) obj).a.c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return pob.d(((rm7) this.a.b).a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return mrf.b(this.a, this.b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        sm7 sm7Var = this.a;
        rm7 rm7Var = (rm7) sm7Var.b;
        byte[] bArrL = hrd.l(sm7Var.c, 0, rm7Var.a());
        if (bArrL.length == rm7Var.a()) {
            return hrd.n(hrd.e(hrd.e(bArrL)));
        }
        s16.g(rm7Var.a(), bArrL.length, rm7Var.a, "public key length wrong for ");
        return 0;
    }
}
