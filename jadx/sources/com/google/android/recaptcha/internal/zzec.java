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
final class zzec extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzer zzb;
    final /* synthetic */ zzue zzc;
    final /* synthetic */ zzfm zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzec(zzer zzerVar, zzue zzueVar, zzfm zzfmVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzerVar;
        this.zzc = zzueVar;
        this.zzd = zzfmVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzec(this.zzb, this.zzc, this.zzd, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzec) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            zzer zzerVar = this.zzb;
            zzue zzueVar = this.zzc;
            zzgn zzgnVarZzi = zzer.zzi(zzerVar);
            zzch zzchVarZzd = zzer.zzd(zzerVar);
            this.zza = 1;
            obj = zzgnVarZzi.zzb(zzchVarZzd, zzueVar, this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        }
        zzug zzugVar = (zzug) obj;
        this.zzd.zza();
        return zzugVar;
    }
}
