package defpackage;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes2.dex */
public final class an0 implements PrivateKey, Key {
    public transient vgc a;
    public transient String b;
    public transient byte[] c;
    public transient v0 d;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof an0) {
            return hrd.k(hrd.e(this.a.c), hrd.e(((an0) obj).a.c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        byte[] encoded = this.c;
        if (encoded == null) {
            try {
                encoded = mrf.b(this.a, this.d).getEncoded();
                this.c = encoded;
            } catch (IOException unused) {
                return null;
            }
        }
        return hrd.e(encoded);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
