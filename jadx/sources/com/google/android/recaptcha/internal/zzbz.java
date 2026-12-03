package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbz {
    public static final /* synthetic */ int zza = 0;
    private static final ConcurrentHashMap zzb = new ConcurrentHashMap();

    public static final void zza(int i, long j) {
        ConcurrentHashMap concurrentHashMap = zzb;
        Integer numValueOf = Integer.valueOf(i);
        Object zzbyVar = concurrentHashMap.get(numValueOf);
        if (zzbyVar == null) {
            zzbyVar = new zzby();
        }
        zzby zzbyVar2 = (zzby) zzbyVar;
        zzbyVar2.zzg(zzbyVar2.zzb() + 1);
        zzbyVar2.zzf(zzbyVar2.zzd() + j);
        zzbyVar2.zze(Math.max(j, zzbyVar2.zzc()));
        concurrentHashMap.put(numValueOf, zzbyVar2);
    }
}
