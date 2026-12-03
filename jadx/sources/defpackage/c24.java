package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c24 extends g4 implements ScheduledFuture {
    public final ScheduledFuture X;

    public c24(b24 b24Var) {
        this.X = b24Var.a(new pm7(this));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.X.compareTo(delayed);
    }

    @Override // defpackage.g4
    public final void d() {
        ScheduledFuture scheduledFuture = this.X;
        Object obj = this.a;
        scheduledFuture.cancel((obj instanceof b4) && ((b4) obj).a);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.X.getDelay(timeUnit);
    }
}
