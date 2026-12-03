package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.qkf;
import defpackage.utb;
import defpackage.xh3;
import defpackage.yo9;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzgv extends utb implements bb5 {
    final /* synthetic */ Exception zza;
    final /* synthetic */ zzhh zzb;
    final /* synthetic */ zzgx zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgv(Exception exc, zzhh zzhhVar, zzgx zzgxVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zza = exc;
        this.zzb = zzhhVar;
        this.zzc = zzgxVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        zzgv zzgvVar = new zzgv(this.zza, this.zzb, this.zzc, jf3Var);
        zzgvVar.zzd = obj;
        return zzgvVar;
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgv) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        zzus zzusVarZza;
        mwc.g(obj);
        xh3 xh3Var = (xh3) this.zzd;
        Exception exc = this.zza;
        if (exc instanceof zzcv) {
            zzusVarZza = ((zzcv) exc).zza();
            zzusVarZza.zze(this.zzb.zza());
        } else {
            zzhh zzhhVar = this.zzb;
            zzus zzusVarZzf = zzut.zzf();
            zzusVarZzf.zze(zzhhVar.zza());
            zzusVarZzf.zzr(2);
            zzusVarZzf.zzq(2);
            zzusVarZza = zzusVarZzf;
        }
        zzut zzutVar = (zzut) zzusVarZza.zzk();
        zzutVar.zzl();
        zzutVar.zzk();
        yo9.a(this.zza.getClass()).g();
        this.zza.getMessage();
        zzhh zzhhVar2 = this.zzb;
        zzcd zzcdVarZzb = zzhhVar2.zzb();
        zzcd zzcdVar = zzhhVar2.zza;
        if (zzcdVar == null) {
            zzcdVar = null;
        }
        zzsw zzswVarZza = zzfx.zza(zzcdVarZzb, zzcdVar);
        String strZzd = this.zzb.zzd();
        if (strZzd.length() == 0) {
            strZzd = "recaptcha.m.Main.rge";
        }
        if (qkf.g(xh3Var)) {
            zzgx zzgxVar = this.zzc;
            zzlq zzlqVarZzh = zzlq.zzh();
            byte[] bArrZzd = zzutVar.zzd();
            String strZzi = zzlqVarZzh.zzi(bArrZzd, 0, bArrZzd.length);
            zzlq zzlqVarZzh2 = zzlq.zzh();
            byte[] bArrZzd2 = zzswVarZza.zzd();
            zzgxVar.zzb.zzd().zzb(strZzd, (String[]) Arrays.copyOf(new String[]{strZzi, zzlqVarZzh2.zzi(bArrZzd2, 0, bArrZzd2.length)}, 2));
        }
        return iic.a;
    }
}
