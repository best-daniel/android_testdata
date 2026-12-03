package com.google.android.recaptcha.internal;

import defpackage.g8a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzpj implements zzpq {
    private final zzpq[] zza;

    public zzpj(zzpq... zzpqVarArr) {
        this.zza = zzpqVarArr;
    }

    @Override // com.google.android.recaptcha.internal.zzpq
    public final zzpp zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzpq zzpqVar = this.zza[i];
            if (zzpqVar.zzc(cls)) {
                return zzpqVar.zzb(cls);
            }
        }
        g8a.r("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.recaptcha.internal.zzpq
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
