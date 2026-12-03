package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.Feature;
import com.google.android.gms.recaptchabase.ExecuteRequest;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.InitRequest;
import com.google.android.gms.tasks.Task;
import defpackage.bqf;
import defpackage.ev9;
import defpackage.ex6;
import defpackage.iic;
import defpackage.j;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.pm9;
import defpackage.tob;
import defpackage.w4c;
import defpackage.wg5;
import defpackage.wtc;
import defpackage.wx3;
import defpackage.yu;
import defpackage.zg5;
import defpackage.zh3;
import defpackage.zx4;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzs extends zzf {
    private final zzci zza;
    private final pm9 zzb;
    private String zzc;
    private wx3 zzd;
    private final ex6 zze;

    public zzs(zzci zzciVar, pm9 pm9Var) {
        this.zza = zzciVar;
        this.zzb = null;
        int i = zzbj.zza;
        this.zze = tob.d(zzr.zza);
    }

    private final Application zzm() {
        return (Application) this.zze.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzb(String str, jf3 jf3Var) {
        zztw zztwVarZzf = zztx.zzf();
        zztwVarZzf.zze(str);
        return zztwVarZzf.zzk();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzd(String str, jf3 jf3Var) {
        zzq zzqVar;
        zzs zzsVar;
        String str2;
        String str3;
        if (jf3Var instanceof zzq) {
            zzqVar = (zzq) jf3Var;
            int i = zzqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzqVar = new zzq(this, jf3Var);
            }
        } else {
            zzqVar = new zzq(this, jf3Var);
        }
        Object objAwait = zzqVar.zza;
        int i2 = zzqVar.zzc;
        zh3 zh3Var = zh3.a;
        try {
            try {
                if (i2 == 0) {
                    mwc.g(objAwait);
                    wx3 wx3Var = this.zzd;
                    if (wx3Var == null) {
                        wx3Var = null;
                    }
                    zzqVar.zzd = this;
                    zzqVar.zze = str;
                    zzqVar.zzc = 1;
                    objAwait = wx3Var.await(zzqVar);
                    if (objAwait == zh3Var) {
                    }
                    return zh3Var;
                }
                if (i2 == 1) {
                    str = zzqVar.zze;
                    this = zzqVar.zzd;
                    mwc.g(objAwait);
                } else {
                    if (i2 != 2) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = zzqVar.zze;
                    zzsVar = zzqVar.zzd;
                    mwc.g(objAwait);
                }
                str3 = ((ExecuteResult) objAwait).a;
                if (str3 != null) {
                    oq3.j("Required value was null.");
                    return null;
                }
                String str4 = zzsVar.zzc;
                zztw zztwVarZzf = zztx.zzf();
                zztwVarZzf.zze(str2);
                zzti zztiVarZzf = zztj.zzf();
                zztiVarZzf.zze(str3);
                zztwVarZzf.zzf((zztj) zztiVarZzf.zzk());
                return (zztx) zztwVarZzf.zzk();
                ExecuteRequest executeRequest = new ExecuteRequest();
                String str5 = this.zzc;
                if (str5 == null) {
                    str5 = null;
                }
                executeRequest.a = str5;
                executeRequest.b = str;
                Application applicationZzm = this.zzm();
                applicationZzm.getClass();
                zx4 zx4Var = new zx4(applicationZzm, null, zx4.s, yu.h, wg5.c);
                j jVarB = j.b();
                jVarB.e = new Feature[]{bqf.a};
                jVarB.d = new w4c(executeRequest, 15);
                jVarB.b = 34002;
                Task taskC = zx4Var.c(0, jVarB.a());
                taskC.getClass();
                wx3 wx3VarZza = zzco.zza(taskC);
                zzqVar.zzd = this;
                zzqVar.zze = str;
                zzqVar.zzc = 2;
                objAwait = wx3VarZza.await(zzqVar);
                if (objAwait != zh3Var) {
                    String str6 = str;
                    zzsVar = this;
                    str2 = str6;
                    str3 = ((ExecuteResult) objAwait).a;
                    if (str3 != null) {
                        oq3.j("Required value was null.");
                        return null;
                    }
                    String str7 = zzsVar.zzc;
                    zztw zztwVarZzf2 = zztx.zzf();
                    zztwVarZzf2.zze(str2);
                    zzti zztiVarZzf2 = zztj.zzf();
                    zztiVarZzf2.zze(str3);
                    zztwVarZzf2.zzf((zztj) zztiVarZzf2.zzk());
                    return (zztx) zztwVarZzf2.zzk();
                }
                return zh3Var;
            } catch (Exception unused) {
                return new ev9(new zzbr(zzbp.zzb, zzbo.zzau, null));
            }
        } catch (Exception unused2) {
            return new ev9(new zzbr(zzbp.zzb, zzbo.zzat, null));
        }
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzf(zztn zztnVar, jf3 jf3Var) {
        if (!this.zza.zzb(zzm())) {
            return new ev9(new zzbr(zzbp.zzb, zzbo.zzar, null));
        }
        if (!zztnVar.zzR() || zztnVar.zzg().zzf().zzn()) {
            return new ev9(new zzbr(zzbp.zzb, zzbo.zzaD, null));
        }
        this.zzc = zztnVar.zzg().zzf().zzm();
        InitRequest initRequest = new InitRequest();
        Application applicationZzm = zzm();
        applicationZzm.getClass();
        zx4 zx4Var = new zx4(applicationZzm, null, zx4.s, yu.h, wg5.c);
        j jVarB = j.b();
        jVarB.e = new Feature[]{bqf.b};
        jVarB.d = new wtc(initRequest, 14);
        jVarB.b = 34001;
        Task taskC = zx4Var.c(0, jVarB.a());
        taskC.getClass();
        this.zzd = zzco.zza(taskC);
        return iic.a;
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final int zzk() {
        return 40;
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final int zzl() {
        return 39;
    }

    public zzs() {
        this(null, null, 3, null);
    }

    public zzs(zzci zzciVar, pm9 pm9Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(new zzci(zg5.b), null);
    }
}
