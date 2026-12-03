package com.google.android.recaptcha.internal;

import defpackage.omc;
import defpackage.rg6;
import defpackage.x40;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzig implements zzib {
    public static final zzig zza = new zzig();

    private zzig() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        int length = zzvtVarArr.length;
        if (length < 2) {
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
        String strZza = zzhhVar.zzh().zza(str);
        if (rg6.d(strZza, "forName")) {
            omc.f(6, 48, null);
            return;
        }
        Class[] clsArrZzf = zzhhVar.zzc().zzf(x40.M(zzvtVarArr).subList(2, length));
        try {
            zzhhVar.zzc().zze(i, cls.getMethod(strZza, (Class[]) Arrays.copyOf(clsArrZzf, clsArrZzf.length)));
        } catch (Exception e) {
            omc.f(6, 13, e);
        }
    }
}
