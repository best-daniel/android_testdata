package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcv extends Exception {
    private final Throwable zza;
    private final zzus zzb;
    private final int zzc;
    private final int zzd;

    public zzcv(int i, int i2, Throwable th) {
        this.zzc = i;
        this.zzd = i2;
        this.zza = th;
        zzus zzusVarZzf = zzut.zzf();
        zzusVarZzf.zzq(i2);
        zzusVarZzf.zzr(i);
        this.zzb = zzusVarZzf;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.zza;
    }

    public final zzus zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzd;
    }
}
