package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzpn {
    public static final boolean zza(Object obj) {
        return !((zzpm) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzpm zzpmVarZzb = (zzpm) obj;
        zzpm zzpmVar = (zzpm) obj2;
        if (!zzpmVar.isEmpty()) {
            if (!zzpmVarZzb.zze()) {
                zzpmVarZzb = zzpmVarZzb.zzb();
            }
            zzpmVarZzb.zzd(zzpmVar);
        }
        return zzpmVarZzb;
    }
}
