package com.google.android.recaptcha.internal;

import android.os.Build;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kv2;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzal implements zzai {
    @Override // com.google.android.recaptcha.internal.zzai
    public final int zza() {
        return 10;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final /* synthetic */ zzfi zzb() {
        return zzag.zza(this);
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzc(String str, jf3 jf3Var) {
        zzfm zzfmVarZzc = zzaj.zzc(this, str);
        int i = Build.VERSION.SDK_INT;
        zzfmVarZzc.zza();
        zzuu zzuuVarZzf = zzux.zzf();
        zzuv zzuvVarZzf = zzuw.zzf();
        zzuvVarZzf.zzw(String.valueOf(i));
        zzuuVarZzf.zze(kv2.m(zzuvVarZzf.zzk()));
        return zzaj.zzb(this, (zzux) zzuuVarZzf.zzk());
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
