package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzqx extends zzqv {
    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzon zzonVar = (zzon) obj;
        zzqw zzqwVar = zzonVar.zzc;
        if (zzqwVar != zzqw.zzc()) {
            return zzqwVar;
        }
        zzqw zzqwVarZzf = zzqw.zzf();
        zzonVar.zzc = zzqwVarZzf;
        return zzqwVarZzf;
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* synthetic */ Object zzb() {
        return zzqw.zzf();
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* synthetic */ Object zzc(Object obj) {
        zzqw zzqwVar = (zzqw) obj;
        zzqwVar.zzh();
        return zzqwVar;
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i, int i2) {
        ((zzqw) obj).zzj((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i, long j) {
        ((zzqw) obj).zzj((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* bridge */ /* synthetic */ void zzf(Object obj, int i, Object obj2) {
        ((zzqw) obj).zzj((i << 3) | 3, (zzqw) obj2);
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* bridge */ /* synthetic */ void zzg(Object obj, int i, zzmn zzmnVar) {
        ((zzqw) obj).zzj((i << 3) | 2, zzmnVar);
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i, long j) {
        ((zzqw) obj).zzj(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final void zzi(Object obj) {
        ((zzon) obj).zzc.zzh();
    }

    @Override // com.google.android.recaptcha.internal.zzqv
    public final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzon) obj).zzc = (zzqw) obj2;
    }
}
