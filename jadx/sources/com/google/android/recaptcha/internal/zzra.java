package com.google.android.recaptcha.internal;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzra extends zzrb {
    public zzra(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.recaptcha.internal.zzrb
    public final double zza(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.recaptcha.internal.zzrb
    public final float zzb(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    /* JADX WARN: Failed to inline method: com.google.android.recaptcha.internal.zzrc.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.recaptcha.internal.zzrc.zzj(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.recaptcha.internal.zzrc.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.recaptcha.internal.zzrc.zzj(java.lang.Object, long, boolean):void */
    @Override // com.google.android.recaptcha.internal.zzrb
    public final void zzc(Object obj, long j, boolean z) {
        if (zzrc.zzb) {
            zzrc.zzi(obj, j, z);
        } else {
            zzrc.zzj(obj, j, z);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzrb
    public final void zzd(Object obj, long j, byte b) {
        if (zzrc.zzb) {
            zzrc.zzD(obj, j, b);
        } else {
            zzrc.zzE(obj, j, b);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzrb
    public final void zze(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.recaptcha.internal.zzrb
    public final void zzf(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.recaptcha.internal.zzrb
    public final boolean zzg(Object obj, long j) {
        return zzrc.zzb ? zzrc.zzt(obj, j) : zzrc.zzu(obj, j);
    }
}
