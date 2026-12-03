package com.google.android.recaptcha.internal;

import defpackage.omc;
import defpackage.x40;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzie implements zzib {
    public static final zzie zza = new zzie();

    private zzie() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        int length = zzvtVarArr.length;
        if (length == 0) {
            omc.f(4, 3, null);
            return;
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != (objZza instanceof Class)) {
            objZza = null;
        }
        Class cls = (Class) objZza;
        if (cls == null) {
            omc.f(4, 5, null);
            return;
        }
        Class[] clsArrZzf = zzhhVar.zzc().zzf(x40.M(zzvtVarArr).subList(1, length));
        try {
            zzhhVar.zzc().zze(i, cls.getConstructor((Class[]) Arrays.copyOf(clsArrZzf, clsArrZzf.length)));
        } catch (Exception e) {
            omc.f(6, 9, e);
        }
    }
}
