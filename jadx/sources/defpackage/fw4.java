package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fw4 implements cqc {
    public final /* synthetic */ int a;
    public final /* synthetic */ hw4 b;

    public /* synthetic */ fw4(hw4 hw4Var, int i) {
        this.a = i;
        this.b = hw4Var;
    }

    @Override // defpackage.cqc
    public final void run() {
        int i = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int i2 = 17;
        hw4 hw4Var = this.b;
        switch (i) {
            case 0:
                try {
                    hw4Var.K();
                } catch (RuntimeException e) {
                    hw4Var.J1 = e;
                    q8f.q("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = hw4Var.H1;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
                break;
            case 1:
                hw4Var.D1 = null;
                if (hw4Var.C1 && hw4Var.Z.isEmpty()) {
                    hw4Var.C1 = false;
                    lv3 lv3Var = hw4Var.e;
                    lv3Var.getClass();
                    lv3Var.a();
                    mq3.a();
                    ScheduledFuture scheduledFuture = hw4Var.G1;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    hw4Var.G1 = null;
                } else {
                    hw4Var.J();
                }
                break;
            case 2:
                mq3.a();
                if (hw4Var.F1) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = hw4Var.Z;
                    n95 n95Var = hw4Var.E1;
                    n95Var.getClass();
                    concurrentLinkedQueue.add(n95Var);
                }
                if (!hw4Var.I1) {
                    if (hw4Var.C1) {
                        ScheduledFuture scheduledFuture2 = hw4Var.G1;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                        }
                        hw4Var.G1 = null;
                        hw4Var.G1 = hw4Var.y1.schedule(new hw3(hw4Var, i2), hw4.M1, timeUnit);
                    }
                    hw4Var.B1++;
                    hw4Var.J();
                    break;
                } else {
                    hw4Var.X.updateTexImage();
                    hw4Var.Z.poll();
                    if (hw4Var.H1 != null && hw4Var.Z.isEmpty()) {
                        hw4Var.H1.countDown();
                        break;
                    }
                }
                break;
            case 3:
                if (hw4Var.B1 != hw4Var.Z.size()) {
                    int size = hw4Var.Z.size();
                    long j = hw4.M1;
                    int i3 = hw4Var.B1;
                    Locale locale = Locale.US;
                    q8f.B("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i3);
                    hw4Var.C1 = false;
                    hw4Var.D1 = null;
                    hw4Var.I1 = true;
                    hw4Var.K();
                    hw4Var.Z.clear();
                    hw4Var.G();
                    break;
                }
                break;
            case 4:
                if (hw4Var.F1) {
                    hw4Var.I1 = true;
                }
                if (hw4Var.Z.isEmpty() && hw4Var.D1 == null) {
                    lv3 lv3Var2 = hw4Var.e;
                    lv3Var2.getClass();
                    lv3Var2.a();
                    mq3.a();
                    ScheduledFuture scheduledFuture3 = hw4Var.G1;
                    if (scheduledFuture3 != null) {
                        scheduledFuture3.cancel(false);
                    }
                    hw4Var.G1 = null;
                } else {
                    hw4Var.C1 = true;
                    ScheduledFuture scheduledFuture4 = hw4Var.G1;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    hw4Var.G1 = null;
                    hw4Var.G1 = hw4Var.y1.schedule(new hw3(hw4Var, i2), hw4.M1, timeUnit);
                }
                break;
            default:
                hw4Var.I1 = false;
                break;
        }
    }
}
