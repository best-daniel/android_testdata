package com.google.android.recaptcha.internal;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzoa extends zznz {
    @Override // com.google.android.recaptcha.internal.zznz
    public final void zza(Object obj) {
        ((zzok) obj).zzb.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zznz
    public final void zzb(zzri zzriVar, Map.Entry entry) {
        zzol zzolVar = (zzol) entry.getKey();
        zzrg zzrgVar = zzrg.zza;
        switch (zzolVar.zzb.ordinal()) {
            case 0:
                zzriVar.zzf(zzolVar.zza, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                zzriVar.zzo(zzolVar.zza, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                zzriVar.zzt(zzolVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                zzriVar.zzK(zzolVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                zzriVar.zzr(zzolVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                zzriVar.zzm(zzolVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                zzriVar.zzk(zzolVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                zzriVar.zzb(zzolVar.zza, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                zzriVar.zzG(zzolVar.zza, (String) entry.getValue());
                break;
            case 9:
                zzriVar.zzq(zzolVar.zza, entry.getValue(), zzqc.zza().zzb(entry.getValue().getClass()));
                break;
            case 10:
                zzriVar.zzv(zzolVar.zza, entry.getValue(), zzqc.zza().zzb(entry.getValue().getClass()));
                break;
            case 11:
                zzriVar.zzd(zzolVar.zza, (zzmn) entry.getValue());
                break;
            case 12:
                zzriVar.zzI(zzolVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                zzriVar.zzr(zzolVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                zzriVar.zzx(zzolVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                zzriVar.zzz(zzolVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                zzriVar.zzB(zzolVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                zzriVar.zzD(zzolVar.zza, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
