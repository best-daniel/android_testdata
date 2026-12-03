package com.google.android.gms.internal.play_billing;

import defpackage.ake;
import defpackage.bke;
import defpackage.hne;
import defpackage.ole;
import defpackage.pke;
import defpackage.tme;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {
    public hne a;

    @Override // java.lang.Runnable
    public final void run() {
        tme tmeVar;
        a aVar;
        hne hneVar = this.a;
        if (hneVar == null || (tmeVar = hneVar.X) == null) {
            return;
        }
        this.a = null;
        if (tmeVar.isDone()) {
            Object obj = hneVar.a;
            if (obj == null) {
                if (tmeVar.isDone()) {
                    if (pke.g.l(hneVar, null, hne.h(tmeVar))) {
                        hne.j(hneVar);
                        return;
                    }
                    return;
                }
                bke bkeVar = new bke(hneVar, tmeVar);
                if (pke.g.l(hneVar, null, bkeVar)) {
                    try {
                        tmeVar.b(bkeVar, ole.a);
                        return;
                    } catch (Throwable th) {
                        try {
                            aVar = new a(th);
                        } catch (Error | Exception unused) {
                            aVar = a.b;
                        }
                        pke.g.l(hneVar, bkeVar, aVar);
                        return;
                    }
                }
                obj = hneVar.a;
            }
            if (obj instanceof ake) {
                tmeVar.cancel(((ake) obj).a);
                return;
            }
            return;
        }
        try {
            ScheduledFuture scheduledFuture = hneVar.Y;
            hneVar.Y = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th2) {
                    if (pke.g.l(hneVar, null, new a(new zzdn(str)))) {
                        hne.j(hneVar);
                    }
                    throw th2;
                }
            }
            if (pke.g.l(hneVar, null, new a(new zzdn(str + ": " + tmeVar.toString())))) {
                hne.j(hneVar);
            }
            tmeVar.cancel(true);
        } catch (Throwable th3) {
            tmeVar.cancel(true);
            throw th3;
        }
    }
}
