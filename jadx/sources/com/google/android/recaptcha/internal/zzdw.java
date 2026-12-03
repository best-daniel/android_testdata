package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.bb5;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzdw extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzdz zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    final /* synthetic */ String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdw(zzdz zzdzVar, long j, RecaptchaAction recaptchaAction, String str, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzdzVar;
        this.zzc = j;
        this.zzd = recaptchaAction;
        this.zze = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzdw(this.zzb, this.zzc, this.zzd, this.zze, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdw) create((zzfi) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            zzdz.zze(this.zzb, this.zzc, this.zzd);
            zzdz zzdzVar = this.zzb;
            String str = this.zze;
            RecaptchaAction recaptchaAction = this.zzd;
            long j = this.zzc;
            zzdf zzdfVar = zzdzVar.zzb;
            this.zza = 1;
            obj = zzdfVar.zza(str, recaptchaAction, j, this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        }
        String str2 = (String) obj;
        if (str2.length() != 0) {
            return new gv9(str2);
        }
        throw new zzbr(zzbp.zzb, zzbo.zzaW, null);
    }
}
