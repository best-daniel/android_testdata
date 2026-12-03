package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.h13;
import defpackage.i13;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.wye;
import defpackage.zh3;
import defpackage.zif;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfa implements zzdf {
    private final zzer zza;
    private final zzcc zzb;
    private final zzfi zzc;
    private zzbr zze;
    private zztn zzf;
    private h13 zzd = zif.b();
    private zzde zzg = zzde.zza;

    public zzfa(zzer zzerVar, zzcc zzccVar, zzfi zzfiVar, zzce zzceVar) {
        this.zza = zzerVar;
        this.zzb = zzccVar;
        this.zzc = zzfiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzl(Function1 function1, jf3 jf3Var) {
        zzet zzetVar;
        zzcd zzcdVar;
        if (jf3Var instanceof zzet) {
            zzetVar = (zzet) jf3Var;
            int i = zzetVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzetVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzetVar = new zzet(this, jf3Var);
            }
        } else {
            zzetVar = new zzet(this, jf3Var);
        }
        Object obj = zzetVar.zza;
        int i2 = zzetVar.zzc;
        if (i2 == 0) {
            mwc.g(obj);
            zzcd zzcdVar2 = new zzcd();
            zzetVar.zzd = zzcdVar2;
            zzetVar.zzc = 1;
            Object objInvoke = function1.invoke(zzetVar);
            Object obj2 = zh3.a;
            if (objInvoke == obj2) {
                return obj2;
            }
            zzcdVar = zzcdVar2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzcdVar = zzetVar.zzd;
            mwc.g(obj);
        }
        zzcdVar.zzc();
        return new Long(zzcdVar.zza(TimeUnit.MILLISECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[Catch: Exception -> 0x002f, TRY_ENTER, TryCatch #1 {Exception -> 0x002f, blocks: (B:13:0x002b, B:25:0x0062, B:30:0x0075, B:31:0x007e), top: B:52:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzm(long j, jf3 jf3Var) throws zzbr {
        zzeu zzeuVar;
        zzfa zzfaVar;
        Exception e;
        long j2;
        zzbr zzbrVar;
        zzbr zzbrVar2;
        long jLongValue;
        if (jf3Var instanceof zzeu) {
            zzeuVar = (zzeu) jf3Var;
            int i = zzeuVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeuVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzeuVar = new zzeu(this, jf3Var);
            }
        } else {
            zzeuVar = new zzeu(this, jf3Var);
        }
        Object objZzl = zzeuVar.zzb;
        int i2 = zzeuVar.zzd;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objZzl);
                zzeuVar.zze = this;
                zzeuVar.zza = j;
                zzeuVar.zzd = 1;
                if (zzn(j, zzeuVar) != zh3Var) {
                }
                return zh3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = zzeuVar.zza;
                zzfaVar = zzeuVar.zze;
                try {
                    mwc.g(objZzl);
                    jLongValue = j2 - ((Number) objZzl).longValue();
                    if (jLongValue >= 500) {
                        return new Long(jLongValue);
                    }
                    throw new zzbr(zzbp.zzc, zzbo.zzas, null);
                } catch (Exception e2) {
                    e = e2;
                    zzbrVar = e instanceof zzbr ? (zzbr) e : null;
                    if (zzbrVar == null) {
                        zzbrVar = new zzbr(zzbp.zzc, zzbo.zzas, e.getMessage());
                    }
                    if (rg6.d(zzfaVar.zzg, zzde.zzd)) {
                    }
                    throw zzbrVar2;
                }
            }
            j = zzeuVar.zza;
            this = zzeuVar.zze;
            mwc.g(objZzl);
            zzew zzewVar = new zzew(j, this, null);
            zzeuVar.zze = this;
            zzeuVar.zza = j;
            zzeuVar.zzd = 2;
            objZzl = this.zzl(zzewVar, zzeuVar);
            if (objZzl != zh3Var) {
                zzfaVar = this;
                j2 = j;
                jLongValue = j2 - ((Number) objZzl).longValue();
                if (jLongValue >= 500) {
                    return new Long(jLongValue);
                }
                throw new zzbr(zzbp.zzc, zzbo.zzas, null);
            }
            return zh3Var;
        } catch (Exception e3) {
            zzfaVar = this;
            e = e3;
            if (e instanceof zzbr) {
            }
            if (zzbrVar == null) {
                zzbrVar = new zzbr(zzbp.zzc, zzbo.zzas, e.getMessage());
            }
            if ((!rg6.d(zzfaVar.zzg, zzde.zzd) || rg6.d(zzfaVar.zzg, zzde.zzc)) && (zzbrVar2 = zzfaVar.zze) != null) {
                throw zzbrVar2;
            }
            throw zzbrVar;
        }
    }

    private final Object zzn(long j, jf3 jf3Var) {
        boolean zD = rg6.d(this.zzg, zzde.zzb);
        iic iicVar = iic.a;
        if (!zD && !rg6.d(this.zzg, zzde.zzc) && (!rg6.d(this.zzg, zzde.zzd) || zzo(this.zze))) {
            this.zzg = zzde.zzc;
            i13 i13VarB = zif.b();
            this.zzd = i13VarB;
            wye.e(this.zzb.zza(), null, null, new zzez(this, i13VarB, j, null), 3);
        }
        return iicVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzo(Exception exc) {
        if (!(exc instanceof zzbr)) {
            return true;
        }
        zzbr zzbrVar = (zzbr) exc;
        return (rg6.d(zzbrVar.zzb(), zzbp.zzd) || rg6.d(zzbrVar.zzb(), zzbp.zze) || rg6.d(zzbrVar.zzb(), zzbp.zzf)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.google.android.recaptcha.internal.zzdf
    public final Object zza(String str, RecaptchaAction recaptchaAction, long j, jf3 jf3Var) throws zzbr {
        zzes zzesVar;
        String str2;
        RecaptchaAction recaptchaAction2;
        Object objZzm;
        zzfa zzfaVar;
        RecaptchaAction recaptchaAction3;
        String str3;
        double d;
        zztn zztnVar;
        String str4;
        zzfa zzfaVar2;
        zzfa zzfaVar3 = this;
        if (jf3Var instanceof zzes) {
            zzesVar = (zzes) jf3Var;
            int i = zzesVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzesVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzesVar = new zzes(zzfaVar3, jf3Var);
            }
        } else {
            zzesVar = new zzes(zzfaVar3, jf3Var);
        }
        Object objZzn = zzesVar.zzb;
        int i2 = zzesVar.zzd;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objZzn);
                zzesVar.zze = zzfaVar3;
                str2 = str;
                zzesVar.zzf = str2;
                recaptchaAction2 = recaptchaAction;
                zzesVar.zzg = recaptchaAction2;
                zzesVar.zzd = 1;
                objZzm = zzfaVar3.zzm(j, zzesVar);
                if (objZzm == zh3Var) {
                }
                return zh3Var;
            }
            if (i2 == 1) {
                RecaptchaAction recaptchaAction4 = zzesVar.zzg;
                String str5 = zzesVar.zzf;
                zzfa zzfaVar4 = zzesVar.zze;
                mwc.g(objZzn);
                recaptchaAction2 = recaptchaAction4;
                zzfaVar3 = zzfaVar4;
                objZzm = objZzn;
                str2 = str5;
            } else {
                if (i2 == 2) {
                    d = zzesVar.zza;
                    recaptchaAction3 = zzesVar.zzg;
                    str3 = zzesVar.zzf;
                    zzfaVar = zzesVar.zze;
                    mwc.g(objZzn);
                    zztx zztxVar = (zztx) objZzn;
                    zzer zzerVar = zzfaVar.zza;
                    zztnVar = zzfaVar.zzf;
                    if (zztnVar == null) {
                        zztnVar = null;
                    }
                    zzue zzueVarZzj = zzerVar.zzj(recaptchaAction3, zztxVar, zztnVar);
                    zzesVar.zze = zzfaVar;
                    zzesVar.zzf = str3;
                    zzesVar.zzg = null;
                    zzesVar.zzd = 3;
                    String str6 = str3;
                    objZzn = zzfaVar.zza.zzn(zzueVarZzj, str6, (long) d, zzesVar);
                    str4 = str6;
                    if (objZzn != zh3Var) {
                        zzfaVar2 = zzfaVar;
                    }
                    return zh3Var;
                }
                if (i2 != 3) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str4 = zzesVar.zzf;
                zzfaVar2 = zzesVar.zze;
                mwc.g(objZzn);
            }
            zzug zzugVar = (zzug) objZzn;
            zzfaVar2.zza.zzr(str4, zzugVar);
            String strZzj = zzugVar.zzj();
            strZzj.getClass();
            return strZzj;
            double dLongValue = ((Number) objZzm).longValue();
            zzer zzerVar2 = zzfaVar3.zza;
            double d2 = 0.45d * dLongValue;
            zzesVar.zze = zzfaVar3;
            zzesVar.zzf = str2;
            zzesVar.zzg = recaptchaAction2;
            double d3 = dLongValue * 0.55d;
            zzesVar.zza = d3;
            zzesVar.zzd = 2;
            Object objZzm2 = zzerVar2.zzm(str2, (long) d2, zzesVar);
            if (objZzm2 != zh3Var) {
                zzfaVar = zzfaVar3;
                recaptchaAction3 = recaptchaAction2;
                str3 = str2;
                objZzn = objZzm2;
                d = d3;
                zztx zztxVar2 = (zztx) objZzn;
                zzer zzerVar3 = zzfaVar.zza;
                zztnVar = zzfaVar.zzf;
                if (zztnVar == null) {
                    zztnVar = null;
                }
                zzue zzueVarZzj2 = zzerVar3.zzj(recaptchaAction3, zztxVar2, zztnVar);
                zzesVar.zze = zzfaVar;
                zzesVar.zzf = str3;
                zzesVar.zzg = null;
                zzesVar.zzd = 3;
                String str7 = str3;
                objZzn = zzfaVar.zza.zzn(zzueVarZzj2, str7, (long) d, zzesVar);
                str4 = str7;
                if (objZzn != zh3Var) {
                    zzfaVar2 = zzfaVar;
                    zzug zzugVar2 = (zzug) objZzn;
                    zzfaVar2.zza.zzr(str4, zzugVar2);
                    String strZzj2 = zzugVar2.zzj();
                    strZzj2.getClass();
                    return strZzj2;
                }
            }
            return zh3Var;
        } catch (zzbr e) {
            throw e;
        } catch (Exception e2) {
            throw new zzbr(zzbp.zzb, zzbo.zzaB, e2.getMessage());
        }
    }

    @Override // com.google.android.recaptcha.internal.zzdf
    public final Object zzb(long j, jf3 jf3Var) {
        Object objZzn = zzn(j, jf3Var);
        return objZzn == zh3.a ? objZzn : iic.a;
    }
}
