package com.google.android.recaptcha.internal;

import defpackage.omc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzid implements zzib {
    public static final zzid zza = new zzid();

    private zzid() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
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
            if (objZza instanceof String) {
                objZza = zzhhVar.zzh().zza((String) objZza);
            }
            zzhhVar.zzc().zze(i, zzhg.zza(objZza));
        } catch (zzcv e) {
            throw e;
        } catch (Exception e2) {
            omc.f(6, 8, e2);
        }
    }
}
