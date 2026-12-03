package com.google.android.recaptcha.internal;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zza extends kf3 {
    Object zza;
    long zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzf zzd;
    int zze;
    String zzf;
    zzfm zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zza(zzf zzfVar, jf3 jf3Var) {
        super(jf3Var);
        this.zzd = zzfVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        Object objZza = this.zzd.zza(null, 0L, this);
        return objZza == zh3.a ? objZza : new gv9(objZza);
    }
}
