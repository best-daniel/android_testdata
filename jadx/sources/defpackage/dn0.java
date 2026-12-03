package defpackage;

import java.io.IOException;
import java.security.PublicKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class dn0 implements PublicKey {
    public transient m0 a;
    public transient d4d b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dn0) {
            dn0 dn0Var = (dn0) obj;
            try {
                if (this.a.r(dn0Var.a) && Arrays.equals(this.b.getEncoded(), dn0Var.b.getEncoded())) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return wqb.a(this.b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        try {
            return (hrd.n(this.b.getEncoded()) * 37) + hrd.n(this.a.a);
        } catch (IOException unused) {
            return hrd.n(this.a.a);
        }
    }
}
