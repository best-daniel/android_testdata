package com.google.android.recaptcha.internal;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzk extends kf3 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzp zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzp zzpVar, jf3 jf3Var) {
        super(jf3Var);
        this.zzb = zzpVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzc = this.zzb.zzc(0L, null, this);
        return objZzc == zh3.a ? objZzc : new gv9(objZzc);
    }
}
