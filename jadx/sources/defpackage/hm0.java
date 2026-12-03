package defpackage;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes2.dex */
public final class hm0 implements PrivateKey, Key {
    public transient cs7 a;
    public transient v0 b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hm0) {
            return hrd.k(hrd.e(this.a.c), hrd.e(((hm0) obj).a.c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return pob.d(((bs7) this.a.b).a);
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
        return getAlgorithm().hashCode();
    }
}
