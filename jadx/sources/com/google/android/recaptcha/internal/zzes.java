package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.jf3;
import defpackage.kf3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzes extends kf3 {
    double zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzfa zzc;
    int zzd;
    zzfa zze;
    String zzf;
    RecaptchaAction zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzes(zzfa zzfaVar, jf3 jf3Var) {
        super(jf3Var);
        this.zzc = zzfaVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zza(null, null, 0L, this);
    }
}
