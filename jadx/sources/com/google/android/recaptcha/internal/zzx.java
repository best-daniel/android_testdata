package com.google.android.recaptcha.internal;

import defpackage.ex6;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kv2;
import defpackage.tob;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzx implements zzai {
    private final ex6 zza;
    private boolean zzb;

    public zzx() {
        int i = zzbj.zza;
        this.zza = tob.d(zzw.zza);
        this.zzb = true;
    }

    private final zzbt zzg() {
        return (zzbt) this.zza.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final /* synthetic */ zzfi zzb() {
        return zzag.zza(this);
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzc(String str, jf3 jf3Var) {
        zzfm zzfmVarZzc = zzaj.zzc(this, str);
        String strZza = zzg().zza();
        zzfmVarZzc.zza();
        zzuu zzuuVarZzf = zzux.zzf();
        zzuv zzuvVarZzf = zzuw.zzf();
        zzuvVarZzf.zzw(strZza);
        zzuuVarZzf.zze(kv2.m(zzuvVarZzf.zzk()));
        return zzaj.zzb(this, (zzux) zzuuVarZzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzd(zztp zztpVar, jf3 jf3Var) {
        zzfm zzfmVarZzd = zzaj.zzd(this);
        int length = zztpVar.zzl().length();
        iic iicVar = iic.a;
        if (length == 0) {
            this.zzb = false;
            zzfmVarZzd.zzb(new zzbr(zzbp.zzb, zzbo.zzab, null));
            return iicVar;
        }
        zzbt zzbtVarZzg = zzg();
        Map mapSingletonMap = Collections.singletonMap("_GRECAPTCHA_KC", zztpVar.zzl());
        mapSingletonMap.getClass();
        zzbtVarZzg.zzb(mapSingletonMap);
        zzfmVarZzd.zza();
        return iicVar;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final boolean zzf() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final void zze(zzug zzugVar) {
    }
}
