package com.google.android.recaptcha.internal;

import defpackage.iic;
import defpackage.jf3;
import defpackage.l78;
import defpackage.mwc;
import defpackage.n78;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.x40;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcs {
    private Object zza;
    private final l78 zzb = new n78();

    public zzcs(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(Object obj, jf3 jf3Var) {
        zzcp zzcpVar;
        n78 n78Var;
        l78 l78Var;
        if (jf3Var instanceof zzcp) {
            zzcpVar = (zzcp) jf3Var;
            int i = zzcpVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcpVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcpVar = new zzcp(this, jf3Var);
            }
        } else {
            zzcpVar = new zzcp(this, jf3Var);
        }
        Object obj2 = zzcpVar.zzb;
        int i2 = zzcpVar.zzd;
        if (i2 == 0) {
            mwc.g(obj2);
            l78 l78Var2 = this.zzb;
            zzcpVar.zze = this;
            zzcpVar.zzf = (zzkk) obj;
            zzcpVar.zza = l78Var2;
            zzcpVar.zzd = 1;
            n78Var = (n78) l78Var2;
            Object objF = n78Var.f(zzcpVar);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                l78Var = n78Var;
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l78 l78Var3 = (l78) zzcpVar.zza;
            obj = zzcpVar.zzf;
            zzcs zzcsVar = zzcpVar.zze;
            mwc.g(obj2);
            l78Var = l78Var3;
            this = zzcsVar;
        }
        try {
            l78Var = n78Var;
            return Boolean.valueOf(rg6.d(this.zza, obj));
        } finally {
            ((n78) l78Var).h(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzb(Object[] objArr, jf3 jf3Var) {
        zzcq zzcqVar;
        n78 n78Var;
        l78 l78Var;
        if (jf3Var instanceof zzcq) {
            zzcqVar = (zzcq) jf3Var;
            int i = zzcqVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcqVar = new zzcq(this, jf3Var);
            }
        } else {
            zzcqVar = new zzcq(this, jf3Var);
        }
        Object obj = zzcqVar.zzb;
        int i2 = zzcqVar.zzd;
        if (i2 == 0) {
            mwc.g(obj);
            l78 l78Var2 = this.zzb;
            zzcqVar.zze = this;
            zzcqVar.zzf = (zzkk[]) objArr;
            zzcqVar.zza = l78Var2;
            zzcqVar.zzd = 1;
            n78Var = (n78) l78Var2;
            Object objF = n78Var.f(zzcqVar);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                l78Var = n78Var;
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l78 l78Var3 = (l78) zzcqVar.zza;
            objArr = zzcqVar.zzf;
            zzcs zzcsVar = zzcqVar.zze;
            mwc.g(obj);
            l78Var = l78Var3;
            this = zzcsVar;
        }
        try {
            l78Var = n78Var;
            return Boolean.valueOf(x40.j(objArr, this.zza));
        } finally {
            ((n78) l78Var).h(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzc(Object obj, jf3 jf3Var) {
        zzcr zzcrVar;
        n78 n78Var;
        l78 l78Var;
        if (jf3Var instanceof zzcr) {
            zzcrVar = (zzcr) jf3Var;
            int i = zzcrVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcrVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcrVar = new zzcr(this, jf3Var);
            }
        } else {
            zzcrVar = new zzcr(this, jf3Var);
        }
        Object obj2 = zzcrVar.zzb;
        int i2 = zzcrVar.zzd;
        if (i2 == 0) {
            mwc.g(obj2);
            l78 l78Var2 = this.zzb;
            zzcrVar.zze = this;
            zzcrVar.zzf = (zzkk) obj;
            zzcrVar.zza = l78Var2;
            zzcrVar.zzd = 1;
            n78Var = (n78) l78Var2;
            Object objF = n78Var.f(zzcrVar);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                l78Var = n78Var;
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l78 l78Var3 = (l78) zzcrVar.zza;
            obj = zzcrVar.zzf;
            zzcs zzcsVar = zzcrVar.zze;
            mwc.g(obj2);
            l78Var = l78Var3;
            this = zzcsVar;
        }
        try {
            l78Var = n78Var;
            this.zza = obj;
            return iic.a;
        } finally {
            ((n78) l78Var).h(null);
        }
    }
}
