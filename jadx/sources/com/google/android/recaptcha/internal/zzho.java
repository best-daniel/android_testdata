package com.google.android.recaptcha.internal;

import defpackage.omc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzho implements zzib {
    public static final zzho zza = new zzho();

    private zzho() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        if (zzvtVarArr.length == 0) {
            omc.f(4, 3, null);
            return;
        }
        zzuu zzuuVarZzf = zzux.zzf();
        for (zzvt zzvtVar : zzvtVarArr) {
            Object objZza = zzhhVar.zzc().zza(zzvtVar);
            if (objZza == null) {
                throw new zzcv(4, 4, null);
            }
            zzuv zzuvVarZzf = zzuw.zzf();
            if (objZza instanceof Integer) {
                zzuvVarZzf.zzu(((Number) objZza).intValue());
            } else if (objZza instanceof Short) {
                zzuvVarZzf.zzt(((Number) objZza).shortValue());
            } else if (objZza instanceof Byte) {
                zzuvVarZzf.zzf(zzmn.zzl(new byte[]{((Number) objZza).byteValue()}, 0, 1));
            } else if (objZza instanceof Long) {
                zzuvVarZzf.zzv(((Number) objZza).longValue());
            } else if (objZza instanceof Double) {
                zzuvVarZzf.zzr(((Number) objZza).doubleValue());
            } else if (objZza instanceof Float) {
                zzuvVarZzf.zzs(((Number) objZza).floatValue());
            } else if (objZza instanceof Boolean) {
                zzuvVarZzf.zze(((Boolean) objZza).booleanValue());
            } else if (objZza instanceof Character) {
                zzuvVarZzf.zzq(String.valueOf(((Character) objZza).charValue()));
            } else if (objZza instanceof String) {
                zzuvVarZzf.zzw((String) objZza);
            } else {
                zzuvVarZzf.zzw(objZza.toString());
            }
            zzuuVarZzf.zzf((zzuw) zzuvVarZzf.zzk());
        }
        zzhi zzhiVarZzc = zzhhVar.zzc();
        byte[] bArrZzd = ((zzux) zzuuVarZzf.zzk()).zzd();
        zzhiVarZzc.zze(i, zzlq.zzh().zzi(bArrZzd, 0, bArrZzd.length));
    }
}
