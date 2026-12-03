package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.ex6;
import defpackage.jv2;
import defpackage.tob;
import defpackage.wye;
import defpackage.x21;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzft implements zzfn {
    private static Timer zza;
    private final Context zzb;
    private final zzfg zzc;
    private final ex6 zzd;
    private final ex6 zze;

    public zzft(Context context) {
        this.zzb = context;
        zzfg zzfgVar = null;
        try {
            zzfg zzfgVar2 = zzfg.zzd;
            zzfgVar2 = zzfgVar2 == null ? new zzfg(context, null) : zzfgVar2;
            zzfg.zzd = zzfgVar2;
            zzfgVar = zzfgVar2;
        } catch (Exception unused) {
        }
        this.zzc = zzfgVar;
        int i = zzbj.zza;
        this.zzd = tob.d(zzfq.zza);
        this.zze = tob.d(zzfr.zza);
        zzi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzcc zzg() {
        return (zzcc) this.zze.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh() {
        zzfg zzfgVar;
        zzfg zzfgVar2 = this.zzc;
        if (zzfgVar2 != null) {
            ArrayList arrayListB0 = jv2.B0(20, 20, zzfgVar2.zzd());
            int size = arrayListB0.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB0.get(i);
                i++;
                zzso zzsoVarZzi = zzsq.zzi();
                ArrayList arrayList = new ArrayList();
                for (zzfh zzfhVar : (List) obj) {
                    try {
                        zzvm zzvmVarZzk = zzvm.zzk(zzlq.zzg().zzj(zzfhVar.zzc()));
                        int iZzN = zzvmVarZzk.zzN();
                        int i2 = iZzN - 1;
                        if (iZzN == 0) {
                            throw null;
                        }
                        if (i2 == 0) {
                            zzsoVarZzi.zzq(zzvmVarZzk.zzf());
                        } else if (i2 == 1) {
                            zzsoVarZzi.zzr(zzvmVarZzk.zzg());
                        } else if (i2 != 2) {
                            x21.d();
                            return;
                        }
                        arrayList.add(zzfhVar);
                    } catch (Exception unused) {
                        zzfg zzfgVar3 = this.zzc;
                        if (zzfgVar3 != null) {
                            zzfgVar3.zzf(zzfhVar);
                        }
                    }
                }
                if (zzsoVarZzi.zzf() + zzsoVarZzi.zze() != 0) {
                    if (((zzfu) this.zzd.getValue()).zza(((zzsq) zzsoVarZzi.zzk()).zzd()) && (zzfgVar = this.zzc) != null) {
                        zzfgVar.zza(arrayList);
                    }
                }
            }
        }
    }

    private final void zzi() {
        if (zza == null) {
            Timer timer = new Timer();
            zza = timer;
            timer.schedule(new zzfo(this), 120000L, 120000L);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzfn
    public final void zza(zzvm zzvmVar) {
        wye.e(zzg().zza(), null, null, new zzfs(this, zzvmVar, null), 3);
        zzi();
    }
}
