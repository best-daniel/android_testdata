package com.google.android.recaptcha.internal;

import defpackage.omc;
import defpackage.x40;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzin implements zzib {
    public static final zzin zza = new zzin();

    private zzin() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        int length = zzvtVarArr.length;
        if (length == 0) {
            omc.f(4, 3, null);
            return;
        }
        Constructor<?> constructorZza = zzhhVar.zzc().zza(zzvtVarArr[0]);
        if (true != Objects.nonNull(constructorZza)) {
            constructorZza = null;
        }
        if (constructorZza == null) {
            omc.f(4, 5, null);
            return;
        }
        Constructor<?> constructor = constructorZza instanceof Constructor ? constructorZza : constructorZza.getClass().getConstructor(null);
        Object[] objArrZzg = zzhhVar.zzc().zzg(x40.M(zzvtVarArr).subList(1, length));
        try {
            zzhhVar.zzc().zze(i, constructor.newInstance(Arrays.copyOf(objArrZzg, objArrZzg.length)));
        } catch (Exception e) {
            omc.f(6, 14, e);
        }
    }
}
