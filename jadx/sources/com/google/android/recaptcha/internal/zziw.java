package com.google.android.recaptcha.internal;

import defpackage.omc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zziw implements zzib {
    public static final zziw zza = new zziw();

    private zziw() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        int length = zzvtVarArr.length;
        if (length != 2) {
            if (length == 0) {
                zzhhVar.zzc().zze(i, new zzcd());
                return;
            } else {
                omc.f(4, 3, null);
                return;
            }
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != (objZza instanceof String)) {
            objZza = null;
        }
        String str = (String) objZza;
        if (str == null) {
            omc.f(4, 5, null);
            return;
        }
        Object objZza2 = zzhhVar.zzc().zza(zzvtVarArr[1]);
        if (true != (objZza2 instanceof zzcd)) {
            objZza2 = null;
        }
        zzcd zzcdVar = (zzcd) objZza2;
        if (zzcdVar == null) {
            omc.f(4, 5, null);
            return;
        }
        byte[] bArrZzd = zzfx.zza(zzhhVar.zzb(), zzcdVar).zzd();
        zzhhVar.zzi().zzb(str, zzlq.zzh().zzi(bArrZzd, 0, bArrZzd.length));
    }
}
