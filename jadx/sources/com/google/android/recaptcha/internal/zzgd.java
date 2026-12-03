package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzgd extends utb implements bb5 {
    final /* synthetic */ zzgg zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzvd zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgd(zzgg zzggVar, String str, zzvd zzvdVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zza = zzggVar;
        this.zzb = str;
        this.zzc = zzvdVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzgd(this.zza, this.zzb, this.zzc, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgd) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        mwc.g(obj);
        try {
            if (zzgg.zzb(this.zza).zzb(this.zzb)) {
                return zzgg.zza(this.zza).zza(this.zzb, this.zzc);
            }
            throw new zzbr(zzbp.zzc, zzbo.zzQ, null);
        } catch (zzbr e) {
            throw e;
        } catch (Exception e2) {
            throw new zzbr(zzbp.zzb, zzbo.zzaz, e2.getMessage());
        }
    }
}
