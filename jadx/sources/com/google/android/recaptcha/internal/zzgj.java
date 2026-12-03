package com.google.android.recaptcha.internal;

import defpackage.ex6;
import defpackage.jf3;
import defpackage.tob;
import defpackage.zob;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgj {
    private final ex6 zza;
    private final ex6 zzb;

    public zzgj() {
        int i = zzbj.zza;
        this.zza = tob.d(zzgh.zza);
        this.zzb = tob.d(zzgi.zza);
    }

    public static /* synthetic */ Object zzb(zzgj zzgjVar, zztn zztnVar, zzfi zzfiVar, jf3 jf3Var) throws Exception {
        try {
            String strZzM = zztnVar.zzM();
            String strZzN = zztnVar.zzN();
            String strZzb = null;
            if (zzgjVar.zzc().zzd(strZzN)) {
                zzfm zzfmVarZzf = zzfiVar.zzf(25);
                try {
                    String strZza = zzgjVar.zzc().zza(strZzN);
                    if (strZza != null) {
                        zzfmVarZzf.zza();
                        strZzb = strZza;
                    } else {
                        zzfmVarZzf.zzb(new zzbr(zzbp.zzk, zzbo.zzS, null));
                    }
                } catch (Exception e) {
                    zzfmVarZzf.zzb(new zzbr(zzbp.zzk, zzbo.zzR, e.getMessage()));
                }
            }
            if (strZzb == null) {
                zzgjVar.zzc().zzb();
                zzfm zzfmVarZzf2 = zzfiVar.zzf(23);
                try {
                    strZzb = ((zzga) zzgjVar.zzb.getValue()).zzb(strZzM);
                    zzfmVarZzf2.zza();
                    zzfm zzfmVarZzf3 = zzfiVar.zzf(24);
                    try {
                        zzgjVar.zzc().zzc(strZzN, strZzb);
                        zzfmVarZzf3.zza();
                    } catch (Exception e2) {
                        zzfmVarZzf3.zzb(new zzbr(zzbp.zzk, zzbo.zzT, e2.getMessage()));
                    }
                } catch (zzbr e3) {
                    zzfmVarZzf2.zzb(e3);
                    throw e3;
                }
            }
            return zob.q(zztnVar.zzl(), "JAVASCRIPT_TAG", strZzb);
        } catch (Exception e4) {
            if (e4 instanceof zzbr) {
                throw e4;
            }
            throw new zzbr(zzbp.zzb, zzbo.zzL, e4.getMessage());
        }
    }

    private final zzbe zzc() {
        return (zzbe) this.zza.getValue();
    }

    public final Object zza(zztn zztnVar, zzfi zzfiVar, jf3 jf3Var) {
        return zzb(this, zztnVar, zzfiVar, jf3Var);
    }
}
