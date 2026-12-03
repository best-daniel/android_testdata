package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ak {
    public final wt2 a;
    public final long b;
    public final ae1 c;
    public final Throwable d;

    public ak(wt2 wt2Var, ae1 ae1Var, Exception exc, int i) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        ae1Var = (i & 4) != 0 ? null : ae1Var;
        exc = (i & 8) != 0 ? null : exc;
        this.a = wt2Var;
        this.b = jElapsedRealtimeNanos;
        this.c = ae1Var;
        this.d = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak)) {
            return false;
        }
        ak akVar = (ak) obj;
        return this.a == akVar.a && this.b == akVar.b && rg6.d(this.c, akVar.c) && rg6.d(this.d, akVar.d);
    }

    public final int hashCode() {
        int iE = hh3.e(this.a.hashCode() * 31, this.b, 31);
        ae1 ae1Var = this.c;
        int iHashCode = (iE + (ae1Var == null ? 0 : Integer.hashCode(ae1Var.a))) * 31;
        Throwable th = this.d;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ClosingInfo(reason=" + this.a + ", closingTimestamp=" + ((Object) m8c.a(this.b)) + ", errorCode=" + this.c + ", exception=" + this.d + ')';
    }
}
