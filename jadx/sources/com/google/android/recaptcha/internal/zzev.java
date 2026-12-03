package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.h13;
import defpackage.i13;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzev extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzfa zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzev(zzfa zzfaVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzfaVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzev(this.zzb, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzev) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            h13 h13Var = this.zzb.zzd;
            this.zza = 1;
            Object objW = ((i13) h13Var).w(this);
            zh3 zh3Var = zh3.a;
            if (objW == zh3Var) {
                return zh3Var;
            }
        }
        return iic.a;
    }
}
