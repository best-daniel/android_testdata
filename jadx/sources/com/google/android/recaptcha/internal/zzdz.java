package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import defpackage.bb5;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.kp9;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.wye;
import defpackage.zh3;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdz implements RecaptchaClient, RecaptchaTasksClient {
    private static final kp9 zza = new kp9("^[a-zA-Z0-9/_]{1,100}$");
    private final zzdf zzb;
    private final String zzc;
    private final zzcc zzd;
    private final zzfi zze;

    public zzdz(zzdf zzdfVar, String str, zzcc zzccVar, zzfi zzfiVar) {
        this.zzb = zzdfVar;
        this.zzc = str;
        this.zzd = zzccVar;
        this.zze = zzfiVar;
    }

    public static final /* synthetic */ void zze(zzdz zzdzVar, long j, RecaptchaAction recaptchaAction) throws zzbr {
        zzbr zzbrVar = !zza.e(recaptchaAction.getAction()) ? new zzbr(zzbp.zzg, zzbo.zzh, null) : null;
        if (j < 5000) {
            zzbrVar = new zzbr(zzbp.zzb, zzbo.zzI, null);
        }
        if (zzbrVar != null) {
            throw zzbrVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzf(RecaptchaAction recaptchaAction, long j, jf3 jf3Var) {
        zzdv zzdvVar;
        if (jf3Var instanceof zzdv) {
            zzdvVar = (zzdv) jf3Var;
            int i = zzdvVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdvVar = new zzdv(this, jf3Var);
            }
        } else {
            zzdvVar = new zzdv(this, jf3Var);
        }
        Object objZzg = zzdvVar.zza;
        int i2 = zzdvVar.zzc;
        try {
            if (i2 == 0) {
                mwc.g(objZzg);
                String string = UUID.randomUUID().toString();
                bb5 zzdwVar = new zzdw(this, j, recaptchaAction, string, null);
                zzdvVar.zzc = 1;
                objZzg = zzg(string, zzdwVar, zzdvVar);
                Object obj = zh3.a;
                if (objZzg == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objZzg);
            }
            return ((gv9) objZzg).a;
        } catch (zzbr e) {
            return mwc.e(e.zzc());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzg(String str, bb5 bb5Var, jf3 jf3Var) throws zzbr {
        zzdy zzdyVar;
        Exception e;
        zzfm zzfmVar;
        zzbr e2;
        if (jf3Var instanceof zzdy) {
            zzdyVar = (zzdy) jf3Var;
            int i = zzdyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdyVar = new zzdy(this, jf3Var);
            }
        } else {
            zzdyVar = new zzdy(this, jf3Var);
        }
        Object objInvoke = zzdyVar.zza;
        int i2 = zzdyVar.zzc;
        if (i2 == 0) {
            mwc.g(objInvoke);
            zzfi zzfiVarZza = this.zze.zza();
            zzfiVarZza.zzc(str);
            zzfm zzfmVarZzf = zzfiVarZza.zzf(9);
            try {
                zzdyVar.zzd = zzfmVarZzf;
                zzdyVar.zzc = 1;
                objInvoke = bb5Var.invoke(zzfiVarZza, zzdyVar);
                Object obj = zh3.a;
                if (objInvoke == obj) {
                    return obj;
                }
                zzfmVar = zzfmVarZzf;
            } catch (zzbr e3) {
                e2 = e3;
                zzfmVar = zzfmVarZzf;
                zzfmVar.zzb(e2);
                throw e2;
            } catch (Exception e4) {
                e = e4;
                zzfmVar = zzfmVarZzf;
                zzbr zzbrVar = new zzbr(zzbp.zzb, zzbo.zzX, e.getMessage());
                zzfmVar.zzb(zzbrVar);
                throw zzbrVar;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzfmVar = zzdyVar.zzd;
            try {
                mwc.g(objInvoke);
            } catch (zzbr e5) {
                e2 = e5;
                zzfmVar.zzb(e2);
                throw e2;
            } catch (Exception e6) {
                e = e6;
                zzbr zzbrVar2 = new zzbr(zzbp.zzb, zzbo.zzX, e.getMessage());
                zzfmVar.zzb(zzbrVar2);
                throw zzbrVar2;
            }
        }
        zzfmVar.zza();
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-0E7RQCE */
    public final Object mo7execute0E7RQCE(RecaptchaAction recaptchaAction, long j, jf3<? super gv9> jf3Var) {
        zzdt zzdtVar;
        if (jf3Var instanceof zzdt) {
            zzdtVar = (zzdt) jf3Var;
            int i = zzdtVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdtVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdtVar = new zzdt(this, jf3Var);
            }
        } else {
            zzdtVar = new zzdt(this, jf3Var);
        }
        Object obj = zzdtVar.zza;
        int i2 = zzdtVar.zzc;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return ((gv9) obj).a;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        zzdtVar.zzc = 1;
        Object objZzf = zzf(recaptchaAction, j, zzdtVar);
        Object obj2 = zh3.a;
        return objZzf == obj2 ? obj2 : objZzf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-gIAlu-s */
    public final Object mo8executegIAlus(RecaptchaAction recaptchaAction, jf3<? super gv9> jf3Var) {
        zzdu zzduVar;
        if (jf3Var instanceof zzdu) {
            zzduVar = (zzdu) jf3Var;
            int i = zzduVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzduVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzduVar = new zzdu(this, jf3Var);
            }
        } else {
            zzduVar = new zzdu(this, jf3Var);
        }
        Object obj = zzduVar.zza;
        int i2 = zzduVar.zzc;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return ((gv9) obj).a;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        zzduVar.zzc = 1;
        Object objMo7execute0E7RQCE = mo7execute0E7RQCE(recaptchaAction, 10000L, zzduVar);
        Object obj2 = zh3.a;
        return objMo7execute0E7RQCE == obj2 ? obj2 : objMo7execute0E7RQCE;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction) {
        return zzbg.zza(wye.a(this.zzd.zzb(), null, null, new zzdx(this, recaptchaAction, 10000L, null), 3));
    }

    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction, long j) {
        return zzbg.zza(wye.a(this.zzd.zzb(), null, null, new zzdx(this, recaptchaAction, j, null), 3));
    }
}
