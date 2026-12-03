package com.google.android.recaptcha.internal;

import defpackage.omc;
import defpackage.x40;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzij implements zzib {
    public static final zzij zza = new zzij();

    private zzij() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        int length = zzvtVarArr.length;
        if (length < 2) {
            omc.f(4, 3, null);
            return;
        }
        Object objZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != (objZza instanceof Method)) {
            objZza = null;
        }
        Method method = (Method) objZza;
        if (method == null) {
            omc.f(4, 5, null);
            return;
        }
        Object objZza2 = zzhhVar.zzc().zza(zzvtVarArr[1]);
        Object[] objArrZzg = zzhhVar.zzc().zzg(x40.M(zzvtVarArr).subList(2, length));
        try {
            zzhhVar.zzc().zze(i, method.invoke(objZza2, Arrays.copyOf(objArrZzg, objArrZzg.length)));
        } catch (Exception e) {
            omc.f(6, 15, e);
        }
    }
}
