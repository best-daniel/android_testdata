package com.google.android.recaptcha.internal;

import defpackage.jf3;
import defpackage.kf3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzep extends kf3 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzer zzb;
    int zzc;
    zzer zzd;
    zzfm zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzep(zzer zzerVar, jf3 jf3Var) {
        super(jf3Var);
        this.zzb = zzerVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzp(0L, this);
    }
}
