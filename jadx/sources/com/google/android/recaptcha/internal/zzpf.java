package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzpf {
    public static final List zza(Object obj, long j) {
        zzou zzouVar = (zzou) zzrc.zzf(obj, j);
        if (zzouVar.zzc()) {
            return zzouVar;
        }
        int size = zzouVar.size();
        zzou zzouVarZzd = zzouVar.zzd(size == 0 ? 10 : size + size);
        zzrc.zzs(obj, j, zzouVarZzd);
        return zzouVarZzd;
    }
}
