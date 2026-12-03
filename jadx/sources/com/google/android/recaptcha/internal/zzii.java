package com.google.android.recaptcha.internal;

import defpackage.omc;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzii implements zzib {
    public static final zzii zza = new zzii();

    private zzii() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        if (zzvtVarArr.length != 1) {
            omc.f(4, 3, null);
            return;
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != (objZza instanceof Field)) {
            objZza = null;
        }
        Field field = (Field) objZza;
        if (field == null) {
            omc.f(4, 5, null);
            return;
        }
        try {
            zzhhVar.zzc().zze(i, field.get(null));
        } catch (Exception e) {
            omc.f(6, 16, e);
        }
    }
}
