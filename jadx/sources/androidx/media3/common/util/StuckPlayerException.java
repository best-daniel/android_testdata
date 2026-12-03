package androidx.media3.common.util;

import defpackage.g8a;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class StuckPlayerException extends IllegalStateException {
    public final int a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    public StuckPlayerException(int i, int i2) {
        String strF;
        if (i == 0) {
            strF = qq6.f(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            strF = qq6.f(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            strF = qq6.f(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            strF = qq6.f(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                g8a.p();
                throw null;
            }
            strF = qq6.f(i2, "Player stuck suppressed for ", " ms");
        }
        super(strF);
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StuckPlayerException.class != obj.getClass()) {
            return false;
        }
        StuckPlayerException stuckPlayerException = (StuckPlayerException) obj;
        return this.a == stuckPlayerException.a && this.b == stuckPlayerException.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
