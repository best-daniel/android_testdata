package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzol implements zzoc {
    final int zza;
    final zzrg zzb;

    public zzol(zzoq zzoqVar, int i, zzrg zzrgVar, boolean z, boolean z2) {
        this.zza = i;
        this.zzb = zzrgVar;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.zza - ((zzol) obj).zza;
    }

    @Override // com.google.android.recaptcha.internal.zzoc
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzoc
    public final zzpr zzb(zzpr zzprVar, zzps zzpsVar) {
        zzoh zzohVar = (zzoh) zzprVar;
        zzohVar.zzh((zzon) zzpsVar);
        return zzohVar;
    }

    @Override // com.google.android.recaptcha.internal.zzoc
    public final zzpx zzc(zzpx zzpxVar, zzpx zzpxVar2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.recaptcha.internal.zzoc
    public final zzrg zzd() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzoc
    public final zzrh zze() {
        return this.zzb.zza();
    }

    @Override // com.google.android.recaptcha.internal.zzoc
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzoc
    public final boolean zzg() {
        return false;
    }
}
