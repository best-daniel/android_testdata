package com.google.android.recaptcha.internal;

import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzg {
    public static final zzbr zza(Exception exc, zzbr zzbrVar) {
        if (exc instanceof TimeoutCancellationException) {
            return new zzbr(zzbp.zzb, zzbo.zzb, exc.getMessage());
        }
        return exc instanceof zzbr ? (zzbr) exc : zzbrVar;
    }
}
