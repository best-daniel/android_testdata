package com.google.android.recaptcha.internal;

import defpackage.jv2;
import defpackage.omc;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjd implements zzjb {
    private final zzjc zza;

    public zzjd(zzjc zzjcVar, zzja zzjaVar) {
        this.zza = zzjcVar;
    }

    private final zzvo zzb(String str, List list) throws zzcv {
        if (str.length() == 0) {
            omc.f(3, 17, null);
            return null;
        }
        try {
            zziz zzizVar = new zziz(this.zza.zza(jv2.w0(list)), 255L, zziz.zza);
            StringBuilder sb = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                sb.append((char) (str.charAt(i) ^ ((int) zzizVar.zza())));
            }
            return zzvo.zzg(zzlq.zzh().zzj(sb.toString()));
        } catch (Exception e) {
            omc.f(3, 18, e);
            return null;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzjb
    public final zzvo zza(zzvq zzvqVar) throws zzcv {
        zzkn zzknVarZzb = zzkn.zzb();
        zzvo zzvoVarZzb = zzb(zzvqVar.zzj(), zzvqVar.zzk());
        zzknVarZzb.zzf();
        long jZza = zzknVarZzb.zza(TimeUnit.MICROSECONDS);
        int i = zzbz.zza;
        zzbz.zza(zzca.zzh.zza(), jZza);
        return zzvoVarZzb;
    }
}
