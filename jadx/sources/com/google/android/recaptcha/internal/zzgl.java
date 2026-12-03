package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzgl extends utb implements bb5 {
    final /* synthetic */ zzgn zza;
    final /* synthetic */ zzch zzb;
    final /* synthetic */ zzue zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgl(zzgn zzgnVar, zzch zzchVar, zzue zzueVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zza = zzgnVar;
        this.zzb = zzchVar;
        this.zzc = zzueVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzgl(this.zza, this.zzb, this.zzc, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgl) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        zzfy zzfyVarZza = null;
        try {
            try {
                zzfyVarZza = zzgn.zza(this.zza).zza(this.zzb.zzd());
                zzfyVarZza.zzc();
                zzfyVarZza.zze(this.zzc.zzd());
                zzug zzugVar = (zzug) zzfyVarZza.zza(zzug.zzi());
                zzfyVarZza.zzd();
                return zzugVar;
            } catch (zzbr e) {
                throw e;
            } catch (Exception e2) {
                throw new zzbr(zzbp.zzc, zzbo.zzF, e2.getMessage());
            }
        } catch (Throwable th) {
            if (zzfyVarZza != null) {
                zzfyVarZza.zzd();
            }
            throw th;
        }
    }
}
