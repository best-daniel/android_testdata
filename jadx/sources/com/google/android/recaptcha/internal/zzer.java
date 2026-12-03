package com.google.android.recaptcha.internal;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.recaptcha.RecaptchaAction;
import defpackage.dm6;
import defpackage.ex6;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq7;
import defpackage.kv2;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.pt2;
import defpackage.rg6;
import defpackage.sbf;
import defpackage.tob;
import defpackage.tua;
import defpackage.wye;
import defpackage.xse;
import defpackage.xze;
import defpackage.zh3;
import defpackage.zua;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzer {
    private final String zza;
    private final zzcc zzb;
    private final zzfi zzc;
    private final zzp zzd;
    private final ex6 zze;
    private final ex6 zzf;
    private final ex6 zzg;
    private final ex6 zzh;
    private final ex6 zzi;
    private final ex6 zzj;

    public zzer(String str, zzcc zzccVar, zzfi zzfiVar, zzp zzpVar) {
        this.zza = str;
        this.zzb = zzccVar;
        this.zzc = zzfiVar;
        this.zzd = zzpVar;
        int i = zzbj.zza;
        this.zze = tob.d(zzej.zza);
        this.zzf = tob.d(zzek.zza);
        this.zzg = tob.d(zzel.zza);
        this.zzh = tob.d(zzem.zza);
        this.zzi = tob.d(zzen.zza);
        this.zzj = tob.d(zzeo.zza);
    }

    public static final /* synthetic */ zzch zzd(zzer zzerVar) {
        return (zzch) zzerVar.zzf.getValue();
    }

    public static final /* synthetic */ zzcj zze(zzer zzerVar) {
        return (zzcj) zzerVar.zzj.getValue();
    }

    public static final /* synthetic */ zzgg zzh(zzer zzerVar) {
        return (zzgg) zzerVar.zze.getValue();
    }

    public static final /* synthetic */ zzgn zzi(zzer zzerVar) {
        return (zzgn) zzerVar.zzh.getValue();
    }

    public static final Object zzk(zzer zzerVar, jf3 jf3Var) {
        return wye.g(zzerVar.zzb.zza().t(), new zzee(zzerVar, null), jf3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application zzs() {
        return (Application) this.zzi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbr zzt(Exception exc, zzbr zzbrVar) {
        return !zzx() ? new zzbr(zzbp.zzc, zzbo.zzao, exc.getMessage()) : zzbrVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbt zzu() {
        return (zzbt) this.zzg.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzfi zzv(String str) {
        zzfi zzfiVarZza = this.zzc.zza();
        zzfiVarZza.zzc(str);
        return zzfiVarZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzw(zztn zztnVar, long j, jf3 jf3Var) throws Throwable {
        zzeg zzegVar;
        Object objZzc;
        tua children;
        if (jf3Var instanceof zzeg) {
            zzegVar = (zzeg) jf3Var;
            int i = zzegVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzegVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzegVar = new zzeg(this, jf3Var);
            }
        } else {
            zzegVar = new zzeg(this, jf3Var);
        }
        Object obj = zzegVar.zzb;
        int i2 = zzegVar.zzd;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            zzy(zztnVar.zzP());
            zzp zzpVar = this.zzd;
            zzegVar.zza = this;
            zzegVar.zzd = 1;
            objZzc = zzpVar.zzc(j, zztnVar, zzegVar);
            if (objZzc != zh3Var) {
            }
            return zh3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Throwable th = (Throwable) zzegVar.zza;
            mwc.g(obj);
            throw th;
        }
        this = (zzer) zzegVar.zza;
        mwc.g(obj);
        objZzc = ((gv9) obj).a;
        Throwable thA = gv9.a(objZzc);
        if (thA == null) {
            return iic.a;
        }
        dm6 dm6Var = (dm6) this.zzb.zzd().t().get(pt2.f);
        if (dm6Var != null && (children = dm6Var.getChildren()) != null) {
            Iterator it = children.iterator();
            while (it.hasNext()) {
                ((dm6) it.next()).cancel(null);
            }
        }
        List listG = zua.g(xze.q(this.zzb.zzd().t()).getChildren());
        zzegVar.zza = thA;
        zzegVar.zzd = 2;
        if (xse.i(listG, zzegVar) != zh3Var) {
            throw thA;
        }
        return zh3Var;
    }

    private final boolean zzx() {
        NetworkCapabilities networkCapabilities;
        int i = zzbj.zza;
        try {
            Object systemService = zzs().getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static final void zzy(String str) throws zzbr {
        try {
            zztg zztgVarZzj = zztg.zzj(zzck.zza(str));
            int i = zzbj.zza;
            ((zzgy) tob.d(zzeb.zza).getValue()).zza(zztgVarZzj);
        } catch (Exception e) {
            throw new zzbr(zzbp.zzl, zzbo.zzan, e.getMessage());
        }
    }

    public final zzue zzj(RecaptchaAction recaptchaAction, zztx zztxVar, zztn zztnVar) {
        zzud zzudVarZzf = zzue.zzf();
        zzudVarZzf.zzs(this.zza);
        zzudVarZzf.zze(recaptchaAction.getAction());
        zzudVarZzf.zzf(zztnVar.zzO());
        zzudVarZzf.zzq(zztnVar.zzN());
        zzudVarZzf.zzr(zztxVar);
        return (zzue) zzudVarZzf.zzk();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzm(String str, long j, jf3 jf3Var) throws zzbr {
        zzea zzeaVar;
        Exception e;
        zzfm zzfmVar;
        TimeoutCancellationException e2;
        zzbr e3;
        if (jf3Var instanceof zzea) {
            zzeaVar = (zzea) jf3Var;
            int i = zzeaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzeaVar = new zzea(this, jf3Var);
            }
        } else {
            zzeaVar = new zzea(this, jf3Var);
        }
        Object obj = zzeaVar.zza;
        int i2 = zzeaVar.zzc;
        if (i2 == 0) {
            mwc.g(obj);
            zzfm zzfmVarZzf = zzv(str).zzf(27);
            try {
                zzp zzpVar = this.zzd;
                zzeaVar.zzd = zzfmVarZzf;
                zzeaVar.zzc = 1;
                Object objZzb = zzpVar.zzb(str, j, zzeaVar);
                zh3 zh3Var = zh3.a;
                if (objZzb == zh3Var) {
                    return zh3Var;
                }
                obj = objZzb;
                zzfmVar = zzfmVarZzf;
            } catch (zzbr e4) {
                e3 = e4;
                zzfmVar = zzfmVarZzf;
                zzfmVar.zzb(e3);
                throw e3;
            } catch (TimeoutCancellationException e5) {
                e2 = e5;
                zzfmVar = zzfmVarZzf;
                zzbr zzbrVar = new zzbr(zzbp.zzb, zzbo.zzb, e2.getMessage());
                zzfmVar.zzb(zzbrVar);
                throw zzbrVar;
            } catch (Exception e6) {
                e = e6;
                zzfmVar = zzfmVarZzf;
                zzbr zzbrVar2 = new zzbr(zzbp.zzb, zzbo.zzaa, e.getMessage());
                zzfmVar.zzb(zzbrVar2);
                throw zzbrVar2;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzfmVar = zzeaVar.zzd;
            try {
                mwc.g(obj);
            } catch (zzbr e7) {
                e3 = e7;
                zzfmVar.zzb(e3);
                throw e3;
            } catch (TimeoutCancellationException e8) {
                e2 = e8;
                zzbr zzbrVar3 = new zzbr(zzbp.zzb, zzbo.zzb, e2.getMessage());
                zzfmVar.zzb(zzbrVar3);
                throw zzbrVar3;
            } catch (Exception e9) {
                e = e9;
                zzbr zzbrVar4 = new zzbr(zzbp.zzb, zzbo.zzaa, e.getMessage());
                zzfmVar.zzb(zzbrVar4);
                throw zzbrVar4;
            }
        }
        zztx zztxVar = (zztx) obj;
        zzfmVar.zza();
        return zztxVar;
    }

    public final Object zzn(zzue zzueVar, String str, long j, jf3 jf3Var) {
        return wye.g(this.zzb.zza().t(), new zzed(this, str, j, zzueVar, null), jf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzo(zztn zztnVar, long j, jf3 jf3Var) throws zzbr {
        zzeh zzehVar;
        if (jf3Var instanceof zzeh) {
            zzehVar = (zzeh) jf3Var;
            int i = zzehVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzehVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzehVar = new zzeh(this, jf3Var);
            }
        } else {
            zzehVar = new zzeh(this, jf3Var);
        }
        Object obj = zzehVar.zza;
        int i2 = zzehVar.zzc;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                zzei zzeiVar = new zzei(this, zztnVar, j, null);
                zzehVar.zzc = 1;
                Object objF = sbf.f(j, zzeiVar, zzehVar);
                zh3 zh3Var = zh3.a;
                if (objF == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            return iic.a;
        } catch (zzbr e) {
            throw e;
        } catch (TimeoutCancellationException e2) {
            throw new zzbr(zzbp.zzb, zzbo.zzb, e2.getMessage());
        } catch (Exception e3) {
            throw new zzbr(zzbp.zzb, zzbo.zzap, e3.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzp(long j, jf3 jf3Var) throws zzbr {
        zzep zzepVar;
        zzfm zzfmVarZzf;
        Exception e;
        zzer zzerVar;
        zzfm zzfmVar;
        TimeoutCancellationException e2;
        zzbr e3;
        if (jf3Var instanceof zzep) {
            zzepVar = (zzep) jf3Var;
            int i = zzepVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzepVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzepVar = new zzep(this, jf3Var);
            }
        } else {
            zzepVar = new zzep(this, jf3Var);
        }
        Object obj = zzepVar.zza;
        int i2 = zzepVar.zzc;
        if (i2 == 0) {
            mwc.g(obj);
            zzfmVarZzf = this.zzc.zzf(22);
            try {
                zzeq zzeqVar = new zzeq(this, zzfmVarZzf, null);
                zzepVar.zzd = this;
                zzepVar.zze = zzfmVarZzf;
                zzepVar.zzc = 1;
                Object objF = sbf.f(j, zzeqVar, zzepVar);
                zh3 zh3Var = zh3.a;
                if (objF == zh3Var) {
                    return zh3Var;
                }
                zzerVar = this;
                zzfmVar = zzfmVarZzf;
                obj = objF;
            } catch (zzbr e4) {
                e3 = e4;
                if (rg6.d(e3.zzb(), zzbp.zzc)) {
                    e3 = this.zzt(e3, e3);
                }
                zzfmVarZzf.zzb(e3);
                throw e3;
            } catch (TimeoutCancellationException e5) {
                e2 = e5;
                zzerVar = this;
                zzfmVar = zzfmVarZzf;
                zzbr zzbrVarZzt = zzerVar.zzt(e2, new zzbr(zzbp.zzc, zzbo.zzb, e2.getMessage()));
                zzfmVar.zzb(zzbrVarZzt);
                throw zzbrVarZzt;
            } catch (Exception e6) {
                e = e6;
                zzerVar = this;
                zzfmVar = zzfmVarZzf;
                zzbr zzbrVarZzt2 = zzerVar.zzt(e, new zzbr(zzbp.zzc, zzbo.zzaz, e.getMessage()));
                zzfmVar.zzb(zzbrVarZzt2);
                throw zzbrVarZzt2;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzfmVar = zzepVar.zze;
            zzerVar = zzepVar.zzd;
            try {
                mwc.g(obj);
            } catch (zzbr e7) {
                e3 = e7;
                zzfmVarZzf = zzfmVar;
                this = zzerVar;
                if (rg6.d(e3.zzb(), zzbp.zzc)) {
                    e3 = this.zzt(e3, e3);
                }
                zzfmVarZzf.zzb(e3);
                throw e3;
            } catch (TimeoutCancellationException e8) {
                e2 = e8;
                zzbr zzbrVarZzt3 = zzerVar.zzt(e2, new zzbr(zzbp.zzc, zzbo.zzb, e2.getMessage()));
                zzfmVar.zzb(zzbrVarZzt3);
                throw zzbrVarZzt3;
            } catch (Exception e9) {
                e = e9;
                zzbr zzbrVarZzt4 = zzerVar.zzt(e, new zzbr(zzbp.zzc, zzbo.zzaz, e.getMessage()));
                zzfmVar.zzb(zzbrVarZzt4);
                throw zzbrVarZzt4;
            }
        }
        return (zztn) obj;
    }

    public final void zzr(String str, zzug zzugVar) {
        zzfm zzfmVarZzf = zzv(str).zzf(29);
        try {
            List<zzui> listZzk = zzugVar.zzk();
            int iD = kq7.d(kv2.d(listZzk, 10));
            if (iD < 16) {
                iD = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
            for (zzui zzuiVar : listZzk) {
                linkedHashMap.put(zzuiVar.zzg(), zzuiVar.zzi());
            }
            zzu().zzb(linkedHashMap);
            this.zzd.zze(zzugVar);
            zzfmVarZzf.zza();
        } catch (zzbr e) {
            zzfmVarZzf.zzb(e);
        } catch (Exception e2) {
            zzfmVarZzf.zzb(new zzbr(zzbp.zzb, zzbo.zzav, e2.getMessage()));
        }
    }
}
