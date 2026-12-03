package defpackage;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes2.dex */
public final class bm0 implements PrivateKey, Key {
    public transient ek5 a;
    public transient v0 b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bm0) {
            return hrd.k(hrd.e(this.a.c), hrd.e(((bm0) obj).a.c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return pob.d(((dk5) this.a.b).a);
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
        byte[] bArrL = hrd.l(hrd.e(this.a.c), 0, ((dk5) this.a.b).e);
        if (bArrL.length == ((dk5) this.a.b).e) {
            return hrd.n(hrd.e(hrd.e(bArrL)));
        }
        oq3.n("'p' has invalid length");
        return 0;
    }
}
