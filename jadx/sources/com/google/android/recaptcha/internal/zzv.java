package com.google.android.recaptcha.internal;

import android.os.Build;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kv2;
import defpackage.x40;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzv implements zzai {
    private static final zzuw zzg(String str) {
        zzuv zzuvVarZzf = zzuw.zzf();
        zzuvVarZzf.zzw(str);
        return (zzuw) zzuvVarZzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final int zza() {
        return 11;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final /* synthetic */ zzfi zzb() {
        return zzag.zza(this);
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzc(String str, jf3 jf3Var) {
        zzfm zzfmVarZzc = zzaj.zzc(this, str);
        zzuu zzuuVarZzf = zzux.zzf();
        zzuw zzuwVarZzg = zzg(Build.MANUFACTURER);
        zzuw zzuwVarZzg2 = zzg(Build.MODEL);
        zzuw zzuwVarZzg3 = zzg(Build.DEVICE);
        zzuw zzuwVarZzg4 = zzg(Build.HARDWARE);
        zzuw zzuwVarZzg5 = zzg(Build.FINGERPRINT);
        zzuw zzuwVarZzg6 = zzg(Build.PRODUCT);
        zzuw zzuwVarZzg7 = zzg(Build.BOARD);
        zzuw zzuwVarZzg8 = zzg(Build.BRAND);
        zzuw zzuwVarZzg9 = zzg(x40.D(Build.SUPPORTED_ABIS, "[", "]", null, 56));
        long j = Build.TIME;
        zzuv zzuvVarZzf = zzuw.zzf();
        zzuvVarZzf.zzv(j);
        zzuuVarZzf.zze(kv2.n(zzuwVarZzg, zzuwVarZzg2, zzuwVarZzg3, zzuwVarZzg4, zzuwVarZzg5, zzuwVarZzg6, zzuwVarZzg7, zzuwVarZzg8, zzuwVarZzg9, (zzuw) zzuvVarZzf.zzk(), zzg(Build.ID), zzg(Build.BOOTLOADER), zzg(Build.DISPLAY), zzg(Build.TYPE), zzg(Build.TAGS)));
        zzfmVarZzc.zza();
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
