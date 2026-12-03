package com.google.android.recaptcha.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfx {
    public static final zzsw zza(zzcd zzcdVar, zzcd zzcdVar2) {
        zzsu zzsuVarZzf = zzsw.zzf();
        zzsuVarZzf.zzq(zzrl.zzb(zzcdVar.zzb()));
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        zzsuVarZzf.zzr(zzrj.zza(zzcdVar.zza(timeUnit)));
        zzsuVarZzf.zze(zzrl.zzb(zzcdVar2.zzb()));
        zzsuVarZzf.zzf(zzrj.zza(zzcdVar2.zza(timeUnit)));
        return (zzsw) zzsuVarZzf.zzk();
    }
}
