package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dqd {
    public static final fpd a;

    static {
        fpd fpdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            fpdVar = new fpd(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            fpdVar = new fpd(1);
        }
        a = fpdVar;
    }
}
