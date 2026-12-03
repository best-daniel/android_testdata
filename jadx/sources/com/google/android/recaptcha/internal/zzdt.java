package com.google.android.recaptcha.internal;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzdt extends kf3 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdz zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdt(zzdz zzdzVar, jf3 jf3Var) {
        super(jf3Var);
        this.zzb = zzdzVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo7execute0E7RQCE = this.zzb.mo7execute0E7RQCE(null, 0L, this);
        return objMo7execute0E7RQCE == zh3.a ? objMo7execute0E7RQCE : new gv9(objMo7execute0E7RQCE);
    }
}
