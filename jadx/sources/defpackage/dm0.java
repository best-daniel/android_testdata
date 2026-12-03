package defpackage;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes2.dex */
public final class dm0 implements Key, PrivateKey, Destroyable {
    public transient pk5 a;
    public transient v0 b;

    @Override // javax.security.auth.Destroyable
    public final synchronized void destroy() {
        this.a.destroy();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dm0)) {
            return false;
        }
        dm0 dm0Var = (dm0) obj;
        if (this.a.X || dm0Var.a.X) {
            return false;
        }
        return this.a.equals(dm0Var.a);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.a.X) {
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
        return this.a.X;
    }
}
