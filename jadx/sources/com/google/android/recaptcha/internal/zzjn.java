package com.google.android.recaptcha.internal;

import android.webkit.JavascriptInterface;
import defpackage.h13;
import defpackage.i13;
import defpackage.iic;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjn {
    final /* synthetic */ zzkg zza;
    private Long zzb;
    private final zzkn zzc = zzkn.zzb();

    public zzjn(zzkg zzkgVar) {
        this.zza = zzkgVar;
    }

    private final void zzb() {
        if (this.zzb == null) {
            this.zzc.zzf();
            this.zzb = Long.valueOf(this.zzc.zza(TimeUnit.MILLISECONDS));
        }
    }

    public final Long zza() {
        return this.zzb;
    }

    @JavascriptInterface
    public final void zzlce(String str) {
        zzkg zzkgVar = this.zza;
        if (zzkgVar.zzq().zzb == null) {
            zzfm zzfmVar = zzkgVar.zzp;
            if (zzfmVar != null) {
                zzfmVar.zza();
            }
            this.zza.zzp = null;
        }
        zzb();
        zzsn zzsnVarZzl = zzsn.zzl(zzck.zza(str));
        zzvl zzvlVarZzi = zzvm.zzi();
        zzvlVarZzi.zzf(zzsnVarZzl);
        this.zza.zzF().zze((zzvm) zzvlVarZzi.zzk());
    }

    @JavascriptInterface
    public final void zzlsm(String str) {
        zzb();
        zzvl zzvlVarZzi = zzvm.zzi();
        zzvlVarZzi.zzq(zztc.zzi(zzck.zza(str)));
        this.zza.zzF().zze((zzvm) zzvlVarZzi.zzk());
    }

    @JavascriptInterface
    public final void zzoid(String str) {
        zzb();
        zzvh zzvhVarZzg = zzvh.zzg(zzck.zza(str));
        zzvhVarZzg.zzi().name();
        if (zzvhVarZzg.zzi() != zzvk.JS_CODE_SUCCESS) {
            zzvhVarZzg.zzi().name();
            int i = zzbr.zza;
            zzbr zzbrVarZza = zzbq.zza(zzvhVarZzg.zzi());
            this.zza.zzA().hashCode();
            ((i13) this.zza.zzA()).g0(zzbrVarZza);
            return;
        }
        this.zza.zzA().hashCode();
        if (((i13) this.zza.zzA()).S(iic.a)) {
            return;
        }
        this.zza.zzA().hashCode();
    }

    @JavascriptInterface
    public final void zzrp(String str) {
        zzb();
        zzgs zzgsVar = this.zza.zzb;
        if (zzgsVar == null) {
            zzgsVar = null;
        }
        zzgsVar.zza(str);
    }

    @JavascriptInterface
    public final void zzscd(String str) {
        zzb();
        zztx zztxVarZzi = zztx.zzi(zzck.zza(str));
        zztxVarZzi.toString();
        h13 h13Var = (h13) this.zza.zzd.remove(zztxVarZzi.zzk());
        if (h13Var != null) {
            ((i13) h13Var).S(zztxVarZzi);
        }
    }
}
