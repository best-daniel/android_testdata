package com.google.android.recaptcha.internal;

import defpackage.ex6;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.qkf;
import defpackage.tob;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgn {
    private final ex6 zza;

    public zzgn() {
        int i = zzbj.zza;
        this.zza = tob.d(zzgm.zza);
    }

    public static final /* synthetic */ zzfz zza(zzgn zzgnVar) {
        return (zzfz) zzgnVar.zza.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzc(zzgn zzgnVar, zzch zzchVar, zzue zzueVar, jf3 jf3Var) {
        zzgk zzgkVar;
        if (jf3Var instanceof zzgk) {
            zzgkVar = (zzgk) jf3Var;
            int i = zzgkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgkVar = new zzgk(zzgnVar, jf3Var);
            }
        } else {
            zzgkVar = new zzgk(zzgnVar, jf3Var);
        }
        Object obj = zzgkVar.zza;
        int i2 = zzgkVar.zzc;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        zzgl zzglVar = new zzgl(zzgnVar, zzchVar, zzueVar, null);
        zzgkVar.zzc = 1;
        Object objD = qkf.d(zzglVar, zzgkVar);
        zh3 zh3Var = zh3.a;
        return objD == zh3Var ? zh3Var : objD;
    }

    public final Object zzb(zzch zzchVar, zzue zzueVar, jf3 jf3Var) {
        return zzc(this, zzchVar, zzueVar, jf3Var);
    }
}
