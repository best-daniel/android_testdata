package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.recaptcha.RecaptchaException;
import defpackage.ex6;
import defpackage.jf3;
import defpackage.l78;
import defpackage.mwc;
import defpackage.n78;
import defpackage.oq3;
import defpackage.pj1;
import defpackage.rg6;
import defpackage.tob;
import defpackage.xub;
import defpackage.zh3;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzds {
    private final Application zza;
    private zzdz zzc;
    private final ex6 zze;
    private final zzp zzf;
    private final l78 zzb = new n78();
    private final String zzd = UUID.randomUUID().toString();

    public zzds(Application application) {
        this.zza = application;
        int i = zzbj.zza;
        this.zze = tob.d(zzdr.zza);
        this.zzf = new zzp();
        zzcy.zza(application);
    }

    public static final /* synthetic */ zzdf zzb(zzds zzdsVar, String str, zzcc zzccVar, zzcz zzczVar, zzfi zzfiVar) {
        zzer zzerVar = new zzer(str, zzccVar, zzfiVar, zzdsVar.zzf);
        return rg6.d(zzczVar, zzcz.zza) ? new zzfd(zzerVar) : new zzfa(zzerVar, zzccVar, zzfiVar, new zzce());
    }

    public static final /* synthetic */ zzdz zzc(zzds zzdsVar, String str) throws zzbr {
        zzdz zzdzVar = zzdsVar.zzc;
        if (zzdzVar == null) {
            return null;
        }
        if (rg6.d(zzdzVar.zzd(), str)) {
            return zzdzVar;
        }
        throw new zzbr(zzbp.zzd, zzbo.zzam, null);
    }

    public static /* synthetic */ Object zzf(zzds zzdsVar, String str, long j, zzdf zzdfVar, zzcc zzccVar, zzcz zzczVar, jf3 jf3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            zzccVar = zzdsVar.zza();
        }
        zzcc zzccVar2 = zzccVar;
        if ((i & 16) != 0) {
            zzczVar = zzcz.zza;
        }
        zzcz zzczVar2 = zzczVar;
        if ((i & 2) != 0) {
            j = 10000;
        }
        return zzdsVar.zze(str, j, null, zzccVar2, zzczVar2, jf3Var);
    }

    public static final /* synthetic */ void zzh(zzds zzdsVar, long j) throws zzbr {
        if (j < 5000) {
            throw new zzbr(zzbp.zzj, zzbo.zzI, null);
        }
        if (pj1.a(zzdsVar.zza, "android.permission.INTERNET") != 0) {
            throw new zzbr(zzbp.zzc, zzbo.zzao, null);
        }
    }

    private final zzfi zzi(String str, zzsl zzslVar) {
        String string = UUID.randomUUID().toString();
        int i = zzbj.zza;
        xub xubVarD = tob.d(zzdj.zza);
        zzfi zzfiVar = new zzfi(str, this.zzd, string, zzslVar, this.zza, (zzfn) xubVarD.getValue(), null);
        zzfiVar.zzc(string);
        ((zzfj) tob.d(zzdk.zza).getValue()).zzb(zzfiVar);
        return zzfiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzj(zzfm zzfmVar, Function1 function1, jf3 jf3Var) throws RecaptchaException {
        zzdo zzdoVar;
        if (jf3Var instanceof zzdo) {
            zzdoVar = (zzdo) jf3Var;
            int i = zzdoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdoVar = new zzdo(this, jf3Var);
            }
        } else {
            zzdoVar = new zzdo(this, jf3Var);
        }
        Object obj = zzdoVar.zza;
        int i2 = zzdoVar.zzc;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zzfm zzfmVar2 = zzdoVar.zzd;
                mwc.g(obj);
                return obj;
            }
            mwc.g(obj);
            zzdoVar.zzd = zzfmVar;
            zzdoVar.zzc = 1;
            Object objInvoke = function1.invoke(zzdoVar);
            Object obj2 = zh3.a;
            return objInvoke == obj2 ? obj2 : objInvoke;
        } catch (zzbr e) {
            zzfmVar.zzb(e);
            throw e.zzc();
        } catch (Exception e2) {
            zzbr zzbrVar = new zzbr(zzbp.zzb, zzbo.zza, e2.getMessage());
            zzfmVar.zzb(zzbrVar);
            throw zzbrVar.zzc();
        }
    }

    public final zzcc zza() {
        return (zzcc) this.zze.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x010f A[Catch: all -> 0x0065, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:21:0x0059, B:41:0x0105, B:45:0x010f), top: B:55:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object zze(String str, long j, zzdf zzdfVar, zzcc zzccVar, zzcz zzczVar, jf3 jf3Var) throws Throwable {
        zzdl zzdlVar;
        zzds zzdsVar;
        zzcc zzccVar2;
        String str2;
        zzdf zzdfVar2;
        zzcz zzczVar2;
        long j2;
        l78 l78Var;
        l78 l78Var2;
        zzsl zzslVar;
        zzcz zzczVar3;
        zzcc zzccVar3;
        String str3;
        l78 l78Var3;
        zzdf zzdfVar3;
        long j3;
        zzds zzdsVar2;
        zzdz zzdzVar;
        if (jf3Var instanceof zzdl) {
            zzdlVar = (zzdl) jf3Var;
            int i = zzdlVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzdlVar = new zzdl(this, jf3Var);
            }
        } else {
            zzdlVar = new zzdl(this, jf3Var);
        }
        Object objZzj = zzdlVar.zzf;
        int i2 = zzdlVar.zzh;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objZzj);
                l78 l78Var4 = this.zzb;
                zzdlVar.zza = this;
                zzdlVar.zzi = str;
                zzdlVar.zzb = null;
                zzdlVar.zzc = zzccVar;
                zzdlVar.zzj = zzczVar;
                zzdlVar.zzd = l78Var4;
                zzdlVar.zze = j;
                zzdlVar.zzh = 1;
                n78 n78Var = (n78) l78Var4;
                if (n78Var.f(zzdlVar) != zh3Var) {
                    zzdsVar = this;
                    zzccVar2 = zzccVar;
                    str2 = str;
                    zzdfVar2 = null;
                    zzczVar2 = zzczVar;
                    j2 = j;
                    l78Var = n78Var;
                }
                return zh3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l78Var2 = (l78) zzdlVar.zza;
                    try {
                        mwc.g(objZzj);
                        l78Var2 = l78Var2;
                        zzdz zzdzVar2 = (zzdz) objZzj;
                        ((n78) l78Var2).h(null);
                        return zzdzVar2;
                    } catch (Throwable th) {
                        th = th;
                        ((n78) l78Var2).h(null);
                        throw th;
                    }
                }
                long j4 = zzdlVar.zze;
                zzslVar = zzdlVar.zzk;
                l78Var3 = (l78) zzdlVar.zzd;
                zzcz zzczVar4 = zzdlVar.zzj;
                zzcc zzccVar4 = (zzcc) zzdlVar.zzc;
                zzdf zzdfVar4 = (zzdf) zzdlVar.zzb;
                String str4 = zzdlVar.zzi;
                zzds zzdsVar3 = (zzds) zzdlVar.zza;
                try {
                    mwc.g(objZzj);
                    zzczVar3 = zzczVar4;
                    zzccVar3 = zzccVar4;
                    str3 = str4;
                    zzdsVar2 = zzdsVar3;
                    zzdfVar3 = zzdfVar4;
                    j3 = j4;
                    l78Var3 = l78Var3;
                    zzdzVar = (zzdz) objZzj;
                    if (zzdzVar != null) {
                        ((n78) l78Var3).h(null);
                        return zzdzVar;
                    }
                    zzdm zzdmVar = new zzdm(zzdsVar2, j3, zzdfVar3, str3, zzccVar3, zzczVar3, null);
                    zzdlVar.zza = l78Var3;
                    zzdlVar.zzi = null;
                    zzdlVar.zzb = null;
                    zzdlVar.zzc = null;
                    zzdlVar.zzj = null;
                    zzdlVar.zzd = null;
                    zzdlVar.zzk = null;
                    zzdlVar.zzh = 3;
                    zzfi zzfiVarZzi = zzdsVar2.zzi(str3, zzslVar);
                    zzfm zzfmVarZzf = zzfiVarZzi.zzf(6);
                    objZzj = zzdsVar2.zzj(zzfmVarZzf, new zzdq(zzdmVar, zzfiVarZzi, zzfmVarZzf, null), zzdlVar);
                    if (objZzj != zh3Var) {
                        l78Var2 = l78Var3;
                        zzdz zzdzVar3 = (zzdz) objZzj;
                        ((n78) l78Var2).h(null);
                        return zzdzVar3;
                    }
                    return zh3Var;
                } catch (Throwable th2) {
                    th = th2;
                    l78Var2 = l78Var3;
                    ((n78) l78Var2).h(null);
                    throw th;
                }
            }
            j2 = zzdlVar.zze;
            l78 l78Var5 = (l78) zzdlVar.zzd;
            zzczVar2 = zzdlVar.zzj;
            zzccVar2 = (zzcc) zzdlVar.zzc;
            zzdfVar2 = (zzdf) zzdlVar.zzb;
            str2 = zzdlVar.zzi;
            zzdsVar = (zzds) zzdlVar.zza;
            mwc.g(objZzj);
            l78Var = l78Var5;
            if (rg6.d(zzczVar2, zzcz.zza)) {
                zzslVar = zzsl.API_TYPE_GET_CLIENT;
            } else {
                zzslVar = rg6.d(zzczVar2, zzcz.zzb) ? zzsl.API_TYPE_FETCH_CLIENT : zzsl.UNKNOWN_API_TYPE;
            }
            zzdn zzdnVar = new zzdn(zzdsVar, str2, null);
            zzdlVar.zza = zzdsVar;
            zzdlVar.zzi = str2;
            zzdlVar.zzb = zzdfVar2;
            zzdlVar.zzc = zzccVar2;
            zzdlVar.zzj = zzczVar2;
            zzdlVar.zzd = l78Var;
            zzdlVar.zzk = zzslVar;
            zzdlVar.zze = j2;
            zzdlVar.zzh = 2;
            zzfm zzfmVarZzf2 = zzdsVar.zzi(str2, zzslVar).zzf(45);
            Object objZzj2 = zzdsVar.zzj(zzfmVarZzf2, new zzdp(zzdnVar, zzfmVarZzf2, null), zzdlVar);
            if (objZzj2 != zh3Var) {
                zzczVar3 = zzczVar2;
                zzccVar3 = zzccVar2;
                str3 = str2;
                l78Var3 = l78Var;
                objZzj = objZzj2;
                zzds zzdsVar4 = zzdsVar;
                zzdfVar3 = zzdfVar2;
                j3 = j2;
                zzdsVar2 = zzdsVar4;
                zzdzVar = (zzdz) objZzj;
                if (zzdzVar != null) {
                    ((n78) l78Var3).h(null);
                    return zzdzVar;
                }
                zzdm zzdmVar2 = new zzdm(zzdsVar2, j3, zzdfVar3, str3, zzccVar3, zzczVar3, null);
                zzdlVar.zza = l78Var3;
                zzdlVar.zzi = null;
                zzdlVar.zzb = null;
                zzdlVar.zzc = null;
                zzdlVar.zzj = null;
                zzdlVar.zzd = null;
                zzdlVar.zzk = null;
                zzdlVar.zzh = 3;
                zzfi zzfiVarZzi2 = zzdsVar2.zzi(str3, zzslVar);
                zzfm zzfmVarZzf3 = zzfiVarZzi2.zzf(6);
                objZzj = zzdsVar2.zzj(zzfmVarZzf3, new zzdq(zzdmVar2, zzfiVarZzi2, zzfmVarZzf3, null), zzdlVar);
                if (objZzj != zh3Var) {
                    l78Var2 = l78Var3;
                    zzdz zzdzVar4 = (zzdz) objZzj;
                    ((n78) l78Var2).h(null);
                    return zzdzVar4;
                }
            }
            return zh3Var;
        } catch (Throwable th3) {
            th = th3;
            l78Var2 = l78Var;
            ((n78) l78Var2).h(null);
            throw th;
        }
    }
}
