package com.google.android.recaptcha.internal;

import defpackage.omc;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhx implements zzib {
    public static final zzhx zza = new zzhx();

    private zzhx() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        int length = zzvtVarArr.length;
        if (length != 4 && length != 5) {
            omc.f(4, 3, null);
            return;
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != (objZza instanceof Integer)) {
            objZza = null;
        }
        Integer num = (Integer) objZza;
        if (num == null) {
            omc.f(4, 5, null);
            return;
        }
        int iIntValue = num.intValue();
        Object objZza2 = zzhhVar.zzc().zza(zzvtVarArr[1]);
        if (true != (objZza2 instanceof Integer)) {
            objZza2 = null;
        }
        Integer num2 = (Integer) objZza2;
        if (num2 == null) {
            omc.f(4, 5, null);
            return;
        }
        int iIntValue2 = num2.intValue();
        Object objZza3 = zzhhVar.zzc().zza(zzvtVarArr[2]);
        if (true != (objZza3 instanceof String)) {
            objZza3 = null;
        }
        String str = (String) objZza3;
        if (str == null) {
            omc.f(4, 5, null);
            return;
        }
        String strZza = zzhhVar.zzh().zza(str);
        Object objZza4 = zzhhVar.zzc().zza(zzvtVarArr[3]);
        if (true != (objZza4 instanceof String)) {
            objZza4 = null;
        }
        String str2 = (String) objZza4;
        if (str2 == null) {
            omc.f(4, 5, null);
            return;
        }
        String strZza2 = zzhhVar.zzh().zza(str2);
        Object objZza5 = length == 5 ? zzhhVar.zzc().zza(zzvtVarArr[4]) : null;
        zzhd zzhdVar = new zzhd(iIntValue2);
        try {
            Class clsZza = zzhg.zza(strZza);
            zzhhVar.zzc().zze(iIntValue, Proxy.newProxyInstance(clsZza.getClassLoader(), new Class[]{clsZza}, new zzhe(zzhdVar, strZza2, objZza5)));
            zzhhVar.zzc().zze(i, zzhdVar);
        } catch (Exception e) {
            omc.f(6, 20, e);
        }
    }
}
