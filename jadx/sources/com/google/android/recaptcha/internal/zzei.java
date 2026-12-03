package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzei extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzer zzb;
    final /* synthetic */ zztn zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzei(zzer zzerVar, zztn zztnVar, long j, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzerVar;
        this.zzc = zztnVar;
        this.zzd = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzei(this.zzb, this.zzc, this.zzd, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzei) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            zzer zzerVar = this.zzb;
            zztn zztnVar = this.zzc;
            long j = this.zzd;
            this.zza = 1;
            Object objZzw = zzerVar.zzw(zztnVar, j, this);
            zh3 zh3Var = zh3.a;
            if (objZzw == zh3Var) {
                return zh3Var;
            }
        }
        return iic.a;
    }
}
