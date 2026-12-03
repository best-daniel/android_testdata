package com.google.android.recaptcha.internal;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhj {
    private final zzhi zza;
    private final HashMap zzb;
    private final zzha zzc;
    private final zzcx zzd;

    public zzhj(zzha zzhaVar, zzcx zzcxVar, zzce zzceVar) {
        this.zzc = zzhaVar;
        this.zzd = zzcxVar;
        zzhi zzhiVar = new zzhi();
        this.zza = zzhiVar;
        HashMap map = new HashMap();
        this.zzb = map;
        zzhiVar.zzd(173, map);
    }

    public final zzhi zza() {
        return this.zza;
    }

    public final void zzb() {
        this.zza.zzc();
        this.zza.zzd(173, this.zzb);
    }

    public final zzcx zzc() {
        return this.zzd;
    }

    public final zzha zzd() {
        return this.zzc;
    }

    public final void zze(int i, Object obj) {
        this.zzb.put(Integer.valueOf(i - 2), obj);
    }
}
