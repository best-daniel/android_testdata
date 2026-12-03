package com.google.android.recaptcha.internal;

import android.app.Application;
import android.os.Build;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzee extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzer zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzee(zzer zzerVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzerVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzee(this.zzb, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzee) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        mwc.g(obj);
        if (i != 0) {
            return obj;
        }
        zzer zzerVar = this.zzb;
        String str = zzerVar.zza;
        String packageName = zzerVar.zzs().getPackageName();
        String strZzd = this.zzb.zzc.zzd();
        zzer zzerVar2 = this.zzb;
        zzbt zzbtVarZzu = zzerVar2.zzu();
        zzcj zzcjVarZze = zzer.zze(zzerVar2);
        Application applicationZzs = zzerVar2.zzs();
        int i2 = Build.VERSION.SDK_INT;
        String strZza = zzbtVarZzu.zza();
        zzvc zzvcVarZzf = zzvd.zzf();
        zzvcVarZzf.zzw(str);
        zzvcVarZzf.zzt(packageName);
        zzvcVarZzf.zzx(zzcjVarZze.zzd(applicationZzs));
        zzvcVarZzf.zzu("18.7.0");
        zzvcVarZzf.zzv(strZzd);
        zzvcVarZzf.zzs(String.valueOf(i2));
        zzvcVarZzf.zzr(strZza);
        zzvcVarZzf.zzf(zzcjVarZze.zzb(applicationZzs));
        zzvcVarZzf.zzq(zzcjVarZze.zzc(applicationZzs));
        zzvcVarZzf.zze(zzcjVarZze.zza(applicationZzs));
        zzvd zzvdVar = (zzvd) zzvcVarZzf.zzk();
        zzer zzerVar3 = this.zzb;
        zzgg zzggVarZzh = zzer.zzh(zzerVar3);
        String strZzb = zzer.zzd(zzerVar3).zzb();
        this.zza = 1;
        Object objZzc = zzggVarZzh.zzc(strZzb, zzvdVar, this);
        zh3 zh3Var = zh3.a;
        return objZzc == zh3Var ? zh3Var : objZzc;
    }
}
