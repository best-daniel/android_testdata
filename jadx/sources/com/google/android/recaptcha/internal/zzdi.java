package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import defpackage.jf3;
import defpackage.wye;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdi {
    private static zzds zza;

    public static final zzds zza(Application application) {
        zzds zzdsVar = zza;
        if (zzdsVar == null) {
            zzdsVar = new zzds(application);
        }
        if (zza == null) {
            zza = zzdsVar;
        }
        return zzdsVar;
    }

    public static final Object zzb(Application application, String str, long j, jf3 jf3Var) {
        return zzds.zzf(zza(application), str, j, null, null, null, jf3Var, 28, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbg.zza(wye.a(zza(application).zza().zza(), null, null, new zzdg(application, str, j, null), 3));
    }

    public static final Object zzd(Application application, String str, jf3 jf3Var) {
        zzds zzdsVarZza = zza(application);
        return zzds.zzf(zzdsVarZza, str, 0L, null, zzdsVarZza.zza(), zzcz.zzb, jf3Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbg.zza(wye.a(zza(application).zza().zza(), null, null, new zzdh(application, str, null), 3));
    }
}
