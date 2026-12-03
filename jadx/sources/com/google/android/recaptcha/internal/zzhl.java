package com.google.android.recaptcha.internal;

import defpackage.omc;
import java.lang.reflect.Array;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhl implements zzib {
    public static final zzhl zza = new zzhl();

    private zzhl() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        Object objValueOf;
        if (zzvtVarArr.length != 2) {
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
        Object objZza2 = zzhhVar.zzc().zza(zzvtVarArr[1]);
        if (true != (objZza2 instanceof Integer)) {
            objZza2 = null;
        }
        Integer num = (Integer) objZza2;
        if (num == null) {
            omc.f(4, 5, null);
            return;
        }
        int iIntValue = num.intValue();
        try {
            if (objZza instanceof String) {
                objValueOf = String.valueOf(((String) objZza).charAt(iIntValue));
            } else {
                objValueOf = objZza instanceof List ? ((List) objZza).get(iIntValue) : Array.get(objZza, iIntValue);
            }
            zzhhVar.zzc().zze(i, objValueOf);
        } catch (Exception e) {
            if (e instanceof ArrayIndexOutOfBoundsException) {
                omc.f(4, 22, e);
            } else {
                omc.f(4, 23, e);
            }
        }
    }
}
