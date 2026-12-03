package com.google.android.recaptcha.internal;

import defpackage.ex6;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.qkf;
import defpackage.tob;
import defpackage.zh3;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzp {
    private final ex6 zza;
    private final ex6 zzb;

    public zzp() {
        int i = zzbj.zza;
        this.zza = tob.d(zzn.zza);
        this.zzb = tob.d(zzo.zza);
    }

    public static final /* synthetic */ zzfj zza(zzp zzpVar) {
        return (zzfj) zzpVar.zza.getValue();
    }

    private final zzh zzf() {
        return (zzh) this.zzb.getValue();
    }

    public final Object zzb(String str, long j, jf3 jf3Var) {
        return qkf.d(new zzj(this, str, j, null), jf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzc(long j, zztn zztnVar, jf3 jf3Var) {
        zzk zzkVar;
        if (jf3Var instanceof zzk) {
            zzkVar = (zzk) jf3Var;
            int i = zzkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzkVar = new zzk(this, jf3Var);
            }
        } else {
            zzkVar = new zzk(this, jf3Var);
        }
        Object objD = zzkVar.zza;
        int i2 = zzkVar.zzc;
        if (i2 == 0) {
            mwc.g(objD);
            zzm zzmVar = new zzm(this, j, zztnVar, null);
            zzkVar.zzc = 1;
            objD = qkf.d(zzmVar, zzkVar);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        return ((gv9) objD).a;
    }

    public final List zzd() {
        return zzf().zza();
    }

    public final void zze(zzug zzugVar) {
        Iterator it = zzf().zza().iterator();
        while (it.hasNext()) {
            ((zzf) it.next()).zzi(zzugVar);
        }
    }
}
