package com.google.android.recaptcha.internal;

import defpackage.ex6;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.sbf;
import defpackage.tob;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzf {
    private boolean zza;
    private final ex6 zzb;

    public zzf() {
        int i = zzbj.zza;
        this.zzb = tob.d(zze.zza);
    }

    private final zzfj zzm() {
        return (zzfj) this.zzb.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(String str, long j, jf3 jf3Var) throws zzbr {
        zza zzaVar;
        String str2;
        long j2;
        Exception exc;
        zzf zzfVar;
        zzfm zzfmVar;
        zzf zzfVar2;
        zzf zzfVar3;
        String str3;
        Object objZzb;
        if (jf3Var instanceof zza) {
            zzaVar = (zza) jf3Var;
            int i = zzaVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzaVar = new zza(this, jf3Var);
            }
        } else {
            zzaVar = new zza(this, jf3Var);
        }
        zza zzaVar2 = zzaVar;
        Object obj = zzaVar2.zzc;
        int i2 = zzaVar2.zze;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            zzfi zzfiVarZza = zzm().zza();
            zzfiVarZza.zzc(str);
            zzfm zzfmVarZzf = zzfiVarZza.zzf(zzk());
            try {
                zzb zzbVar = new zzb(this, str, null);
                zzaVar2.zza = this;
                zzaVar2.zzf = str;
                zzaVar2.zzg = zzfmVarZzf;
                zzaVar2.zzb = j;
                zzaVar2.zze = 1;
                Object objF = sbf.f(j, zzbVar, zzaVar2);
                if (objF != zh3Var) {
                    zzfVar2 = this;
                    zzfmVar = zzfmVarZzf;
                    obj = objF;
                }
            } catch (Exception e) {
                str2 = str;
                j2 = j;
                exc = e;
                zzfVar = this;
                zzfmVar = zzfmVarZzf;
                zzfmVar.zzb(zzg.zza(exc, new zzbr(zzbp.zzb, zzbo.zzaa, exc.getMessage())));
                zzaVar2.zza = zzfVar;
                zzaVar2.zzf = str2;
                zzaVar2.zzg = null;
                zzaVar2.zze = 2;
                if (zzfVar.zzg(str2, j2, exc, zzaVar2) != zh3Var) {
                    zzfVar3 = zzfVar;
                    str3 = str2;
                    zzaVar2.zza = null;
                    zzaVar2.zzf = null;
                    zzaVar2.zze = 3;
                    objZzb = zzfVar3.zzb(str3, zzaVar2);
                    if (objZzb == zh3Var) {
                        return objZzb;
                    }
                }
            }
            return zh3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = zzaVar2.zzf;
            zzfVar3 = (zzf) zzaVar2.zza;
            mwc.g(obj);
            zzaVar2.zza = null;
            zzaVar2.zzf = null;
            zzaVar2.zze = 3;
            objZzb = zzfVar3.zzb(str3, zzaVar2);
            if (objZzb == zh3Var) {
                return zh3Var;
            }
            return objZzb;
        }
        j = zzaVar2.zzb;
        zzfmVar = zzaVar2.zzg;
        str = zzaVar2.zzf;
        zzfVar2 = (zzf) zzaVar2.zza;
        try {
            mwc.g(obj);
        } catch (Exception e2) {
            zzf zzfVar4 = zzfVar2;
            str2 = str;
            zzfVar = zzfVar4;
            j2 = j;
            exc = e2;
            zzfmVar.zzb(zzg.zza(exc, new zzbr(zzbp.zzb, zzbo.zzaa, exc.getMessage())));
            zzaVar2.zza = zzfVar;
            zzaVar2.zzf = str2;
            zzaVar2.zzg = null;
            zzaVar2.zze = 2;
            if (zzfVar.zzg(str2, j2, exc, zzaVar2) != zh3Var) {
                zzfVar3 = zzfVar;
                str3 = str2;
                zzaVar2.zza = null;
                zzaVar2.zzf = null;
                zzaVar2.zze = 3;
                objZzb = zzfVar3.zzb(str3, zzaVar2);
                if (objZzb == zh3Var) {
                    return objZzb;
                }
            }
            return zh3Var;
        }
        Object obj2 = ((gv9) obj).a;
        mwc.g(obj2);
        zztx zztxVar = (zztx) obj2;
        zzfmVar.zza();
        return zztxVar;
    }

    public abstract Object zzb(String str, jf3 jf3Var);

    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        if (r10 != r7) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzc(long r10, com.google.android.recaptcha.internal.zztn r12, defpackage.jf3 r13) throws com.google.android.recaptcha.internal.zzbr {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzf.zzc(long, com.google.android.recaptcha.internal.zztn, jf3):java.lang.Object");
    }

    public abstract Object zzd(String str, jf3 jf3Var);

    public Object zze(zzbr zzbrVar, jf3 jf3Var) {
        return iic.a;
    }

    public abstract Object zzf(zztn zztnVar, jf3 jf3Var);

    public Object zzg(String str, long j, Exception exc, jf3 jf3Var) {
        return iic.a;
    }

    public Object zzh(Exception exc, jf3 jf3Var) {
        return zzg.zza(exc, new zzbr(zzbp.zzb, zzbo.zzap, exc.getMessage()));
    }

    public final boolean zzj() {
        return this.zza;
    }

    public abstract int zzk();

    public abstract int zzl();

    public void zzi(zzug zzugVar) {
    }
}
