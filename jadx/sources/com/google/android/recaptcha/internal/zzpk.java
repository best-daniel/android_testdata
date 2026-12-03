package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzpk implements zzqh {
    private static final zzpq zza = new zzpi();
    private final zzpq zzb;

    public zzpk() {
        zzog zzogVarZza = zzog.zza();
        int i = zzqc.zza;
        zzpj zzpjVar = new zzpj(zzogVarZza, zza);
        byte[] bArr = zzov.zzb;
        this.zzb = zzpjVar;
    }

    @Override // com.google.android.recaptcha.internal.zzqh
    public final zzqg zza(Class cls) {
        int i = zzqi.zza;
        if (!zzon.class.isAssignableFrom(cls)) {
            int i2 = zzqc.zza;
        }
        zzpp zzppVarZzb = this.zzb.zzb(cls);
        if (zzppVarZzb.zzb()) {
            int i3 = zzqc.zza;
            return zzpw.zzc(zzqi.zzm(), zzob.zza(), zzppVarZzb.zza());
        }
        int i4 = zzqc.zza;
        return zzpv.zzm(cls, zzppVarZzb, zzpz.zza(), zzpg.zza(), zzqi.zzm(), zzppVarZzb.zzc() + (-1) != 1 ? zzob.zza() : null, zzpo.zza());
    }
}
