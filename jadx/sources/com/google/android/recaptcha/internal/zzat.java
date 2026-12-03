package com.google.android.recaptcha.internal;

import defpackage.wye;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzat extends TimerTask {
    final /* synthetic */ zzbb zza;

    public zzat(zzbb zzbbVar) {
        this.zza = zzbbVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        wye.e(this.zza.zzi().zzc(), null, null, new zzau(this.zza, null), 3);
    }
}
