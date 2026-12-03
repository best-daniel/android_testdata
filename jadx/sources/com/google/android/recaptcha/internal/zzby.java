package com.google.android.recaptcha.internal;

import defpackage.ch0;
import defpackage.hh3;
import defpackage.sob;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzby implements Comparable {
    private int zza;
    private long zzb;
    private long zzc;

    public final String toString() {
        String strP = sob.P(10, String.valueOf(this.zzb / ((long) this.zza)));
        String strP2 = sob.P(10, String.valueOf(this.zzc));
        return hh3.k(ch0.o("avgExecutionTime: ", strP, " us| maxExecutionTime: ", strP2, " us| totalTime: "), sob.P(10, String.valueOf(this.zzb)), " us| #Usages: ", sob.P(5, String.valueOf(this.zza)));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzby zzbyVar) {
        return Long.valueOf(this.zzb).compareTo(Long.valueOf(zzbyVar.zzb));
    }

    public final int zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzb;
    }

    public final void zze(long j) {
        this.zzc = j;
    }

    public final void zzf(long j) {
        this.zzb = j;
    }

    public final void zzg(int i) {
        this.zza = i;
    }
}
