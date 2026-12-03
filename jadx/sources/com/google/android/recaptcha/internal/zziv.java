package com.google.android.recaptcha.internal;

import defpackage.omc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zziv implements zzib {
    public static final zziv zza = new zziv();

    private zziv() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        if (zzvtVarArr.length != 2) {
            omc.f(4, 3, null);
            return;
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != (objZza instanceof int[])) {
            objZza = null;
        }
        int[] iArr = (int[]) objZza;
        if (iArr == null) {
            omc.f(4, 5, null);
            return;
        }
        Object objZza2 = zzhhVar.zzc().zza(zzvtVarArr[1]);
        if (true != (objZza2 instanceof String)) {
            objZza2 = null;
        }
        String str = (String) objZza2;
        if (str == null) {
            omc.f(4, 5, null);
            return;
        }
        zzhi zzhiVarZzc = zzhhVar.zzc();
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 : iArr) {
                sb.append(str.charAt(i2));
            }
            zzhiVarZzc.zze(i, sb.toString());
        } catch (Exception e) {
            omc.f(4, 22, e);
        }
    }
}
