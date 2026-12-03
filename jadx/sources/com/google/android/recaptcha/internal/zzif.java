package com.google.android.recaptcha.internal;

import defpackage.omc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzif implements zzib {
    public static final zzif zza = new zzif();

    private zzif() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        if (zzvtVarArr.length != 2) {
            omc.f(4, 3, null);
            return;
        }
        Class<?> clsZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != Objects.nonNull(clsZza)) {
            clsZza = null;
        }
        if (clsZza == null) {
            omc.f(4, 5, null);
            return;
        }
        Class<?> cls = clsZza instanceof Class ? clsZza : clsZza.getClass();
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[1]);
        if (true != (objZza instanceof String)) {
            objZza = null;
        }
        String str = (String) objZza;
        if (str == null) {
            omc.f(4, 5, null);
            return;
        }
        try {
            zzhhVar.zzc().zze(i, cls.getField(zzhhVar.zzh().zza(str)));
        } catch (Exception e) {
            omc.f(6, 10, e);
        }
    }
}
