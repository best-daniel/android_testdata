package com.google.android.recaptcha.internal;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zziz {
    private static final zziy zza;
    private final zziy zzb;
    private long zzc;

    static {
        long jPow = (long) Math.pow(2.0d, 32.0d);
        zza = new zziy(11L, 20919936621L ^ jPow, (long) Math.pow(2.0d, 48.0d));
    }

    public zziz(long j, long j2, zziy zziyVar) {
        this.zzb = zziyVar;
        this.zzc = Math.abs(j);
    }

    public final long zza() {
        zziy zziyVar = this.zzb;
        long jLongValue = (BigInteger.valueOf(zziyVar.zzb()).multiply(BigInteger.valueOf(this.zzc)).mod(BigInteger.valueOf(zziyVar.zza())).longValue() + 11) % this.zzb.zza();
        this.zzc = jLongValue;
        return jLongValue % 255;
    }
}
