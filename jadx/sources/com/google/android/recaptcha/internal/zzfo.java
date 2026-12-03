package com.google.android.recaptcha.internal;

import defpackage.wye;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfo extends TimerTask {
    final /* synthetic */ zzft zza;

    public zzfo(zzft zzftVar) {
        this.zza = zzftVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        wye.e(this.zza.zzg().zza(), null, null, new zzfp(this.zza, null), 3);
    }
}
