package com.google.android.recaptcha;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class Recaptcha$getClient$1 extends kf3 {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recaptcha$getClient$1(Recaptcha recaptcha, jf3 jf3Var) {
        super(jf3Var);
        this.zzb = recaptcha;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objM6getClientBWLJW6A = this.zzb.m6getClientBWLJW6A(null, null, 0L, this);
        return objM6getClientBWLJW6A == zh3.a ? objM6getClientBWLJW6A : new gv9(objM6getClientBWLJW6A);
    }
}
