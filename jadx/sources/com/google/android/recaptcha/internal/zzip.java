package com.google.android.recaptcha.internal;

import defpackage.omc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzip implements zzib {
    public static final zzip zza = new zzip();

    private zzip() {
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        if (zzvtVarArr.length != 1) {
            omc.f(4, 3, null);
        } else {
            zzhhVar.zzc().zze(i, zzhhVar.zzc().zza(zzvtVarArr[0]));
        }
    }
}
