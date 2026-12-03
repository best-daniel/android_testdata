package defpackage;

import java.io.IOException;
import java.security.PrivateKey;
import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes2.dex */
public final class cn0 implements PrivateKey, Destroyable {
    public transient a4d a;
    public transient v0 b;

    @Override // javax.security.auth.Destroyable
    public final synchronized void destroy() {
        this.a.destroy();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cn0)) {
            return false;
        }
        cn0 cn0Var = (cn0) obj;
        if (this.a.Z || cn0Var.a.Z) {
            return false;
        }
        return this.a.equals(cn0Var.a);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.a.Z) {
            oq3.j("key destroyed");
            return null;
        }
        try {
            return ja9.a(this.a, this.b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.a.Z;
    }
}
