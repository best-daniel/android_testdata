package com.google.android.recaptcha.internal;

import android.content.ContentResolver;
import android.os.Build;
import defpackage.ex6;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kv2;
import defpackage.tob;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzu implements zzai {
    private final ex6 zza;

    public zzu() {
        int i = zzbj.zza;
        this.zza = tob.d(zzt.zza);
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final int zza() {
        return 17;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final /* synthetic */ zzfi zzb() {
        return zzag.zza(this);
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzc(String str, jf3 jf3Var) {
        zzfm zzfmVarZzc = zzaj.zzc(this, str);
        String strZza = zzbd.zza((ContentResolver) this.zza.getValue());
        if (strZza.length() != 0) {
            zzfmVarZzc.zza();
            zzuu zzuuVarZzf = zzux.zzf();
            zzuv zzuvVarZzf = zzuw.zzf();
            zzuvVarZzf.zzw(strZza);
            zzuuVarZzf.zze(kv2.m(zzuvVarZzf.zzk()));
            return zzaj.zzb(this, (zzux) zzuuVarZzf.zzk());
        }
        zzus zzusVarZzf = zzut.zzf();
        zzusVarZzf.zzr(16);
        if (Build.VERSION.SDK_INT > 34) {
            zzfmVarZzc.zzb(new zzbr(zzbp.zzb, zzbo.zzaE, null));
            zzusVarZzf.zzq(59);
        } else {
            zzfmVarZzc.zzb(new zzbr(zzbp.zzb, zzbo.zzaF, null));
            zzusVarZzf.zzq(58);
        }
        return zzaj.zza(this, (zzut) zzusVarZzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzd(zztp zztpVar, jf3 jf3Var) {
        zzaj.zzd(this).zza();
        return iic.a;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final void zze(zzug zzugVar) {
    }
}
