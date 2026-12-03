package com.google.android.recaptcha.internal;

import defpackage.omc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhq implements zzib {
    public static final zzhq zza = new zzhq();

    private zzhq() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        boolean z = true;
        if (zzvtVarArr.length != 1) {
            omc.f(4, 3, null);
            return;
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != Objects.nonNull(objZza)) {
            objZza = null;
        }
        if (objZza == null) {
            omc.f(4, 5, null);
            return;
        }
        try {
            try {
                if (objZza instanceof String) {
                    objZza = zzhhVar.zzh().zza((String) objZza);
                }
                zzhi zzhiVarZzc = zzhhVar.zzc();
                try {
                    zzhg.zza(objZza);
                } catch (zzcv e) {
                    if (e.zzb() == 8 || e.zzb() == 6) {
                        z = false;
                    } else if (e.zzb() != 47) {
                        throw e;
                    }
                }
                zzhiVarZzc.zze(i, Boolean.valueOf(z));
            } catch (Exception e2) {
                omc.f(6, 8, e2);
            }
        } catch (zzcv e3) {
            throw e3;
        }
    }
}
