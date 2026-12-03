package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.omc;
import java.lang.reflect.Proxy;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhw implements zzib {
    public static final zzhw zza = new zzhw();

    private zzhw() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, final zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        final int iIntValue;
        int length = zzvtVarArr.length;
        if (length != 4 && length != 5) {
            omc.f(4, 3, null);
            return;
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != (objZza instanceof String)) {
            objZza = null;
        }
        final String str = (String) objZza;
        if (str == null) {
            omc.f(4, 5, null);
            return;
        }
        Object objZza2 = zzhhVar.zzc().zza(zzvtVarArr[1]);
        if (true != Objects.nonNull(objZza2)) {
            objZza2 = null;
        }
        if (objZza2 == null) {
            omc.f(4, 5, null);
            return;
        }
        Object objZza3 = zzhhVar.zzc().zza(zzvtVarArr[2]);
        if (true != (objZza3 instanceof String)) {
            objZza3 = null;
        }
        String str2 = (String) objZza3;
        if (str2 == null) {
            omc.f(4, 5, null);
            return;
        }
        String strZza = zzhhVar.zzh().zza(str2);
        Object objZza4 = zzhhVar.zzc().zza(zzvtVarArr[3]);
        if (length == 5) {
            Object objZza5 = zzhhVar.zzc().zza(zzvtVarArr[4]);
            if (true != (objZza5 instanceof Integer)) {
                objZza5 = null;
            }
            Integer num = (Integer) objZza5;
            if (num == null) {
                omc.f(4, 5, null);
                return;
            }
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        try {
            if (objZza2 instanceof String) {
                objZza2 = zzhhVar.zzh().zza((String) objZza2);
            }
            Class clsZza = zzhg.zza(objZza2);
            zzhhVar.zzc().zze(i, Proxy.newProxyInstance(clsZza.getClassLoader(), new Class[]{clsZza}, new zzhc(new bb5() { // from class: com.google.android.recaptcha.internal.zzhv
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    zzhh zzhhVar2 = zzhhVar;
                    Object[] objArr = (Object[]) obj;
                    zzhhVar2.zzi().zzb(str, (String) obj2);
                    int i2 = iIntValue;
                    if (i2 != -1) {
                        zzhhVar2.zzc().zze(i2, objArr);
                    }
                    return iic.a;
                }
            }, strZza, objZza4)));
        } catch (Exception e) {
            omc.f(6, 20, e);
        }
    }
}
