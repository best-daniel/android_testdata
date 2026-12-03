package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ik4 implements as2 {
    public final BigInteger a;
    public final BigInteger b;

    public ik4(BigInteger bigInteger, BigInteger bigInteger2) {
        this.a = bigInteger2;
        this.b = bigInteger;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ik4)) {
            return false;
        }
        ik4 ik4Var = (ik4) obj;
        return ik4Var.b.equals(this.b) && ik4Var.a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }
}
