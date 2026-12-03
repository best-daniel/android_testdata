package com.google.android.recaptcha.internal;

import android.app.Application;
import defpackage.ex6;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.qkf;
import defpackage.tob;
import defpackage.zg5;
import defpackage.zh3;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzap implements zzai {
    private final zzbb zza;
    private final zzcj zzb;
    private boolean zzc;
    private String zzd;
    private final ex6 zze;

    public zzap(zzbb zzbbVar, zzcj zzcjVar) {
        this.zza = zzbbVar;
        this.zzb = zzcjVar;
        this.zzc = true;
        this.zzd = "";
        int i = zzbj.zza;
        this.zze = tob.d(zzao.zza);
    }

    private static final String zzi(zzmn zzmnVar) {
        zzlq zzlqVarZzg = zzlq.zzg();
        byte[] bArrZzo = zzmnVar.zzo();
        byte[] bArrZzd = zzlh.zza().zza(zzlqVarZzg.zzi(bArrZzo, 0, bArrZzo.length), StandardCharsets.UTF_8).zzd();
        zzmn zzmnVarZzl = zzmn.zzl(bArrZzd, 0, bArrZzd.length);
        zzlq zzlqVarZzh = zzlq.zzh();
        byte[] bArrZzo2 = zzmnVarZzl.zzo();
        return zzlqVarZzh.zzi(bArrZzo2, 0, bArrZzo2.length);
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final /* synthetic */ zzfi zzb() {
        return zzag.zza(this);
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzc(String str, jf3 jf3Var) {
        return qkf.d(new zzam(this, str, null), jf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zzai
    public final Object zzd(zztp zztpVar, jf3 jf3Var) throws zzbr {
        zzan zzanVar;
        zzfm zzfmVar;
        if (jf3Var instanceof zzan) {
            zzanVar = (zzan) jf3Var;
            int i = zzanVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzanVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzanVar = new zzan(this, jf3Var);
            }
        } else {
            zzanVar = new zzan(this, jf3Var);
        }
        Object obj = zzanVar.zza;
        int i2 = zzanVar.zzc;
        iic iicVar = iic.a;
        if (i2 == 0) {
            mwc.g(obj);
            zzfm zzfmVarZzd = zzaj.zzd(this);
            if (!this.zzb.zzb((Application) this.zze.getValue()) || zztpVar.zzf() == 0) {
                this.zzc = false;
                zzfmVarZzd.zzb(new zzbr(zzbp.zzb, zzbo.zzab, null));
                return iicVar;
            }
            this.zzd = zzi(zztpVar.zzg());
            this.zza.zzh(zztpVar.zzf());
            zzbb zzbbVar = this.zza;
            zzanVar.zzd = zzfmVarZzd;
            zzanVar.zzc = 1;
            Object objZze = zzbbVar.zze(zzanVar);
            zh3 zh3Var = zh3.a;
            if (objZze == zh3Var) {
                return zh3Var;
            }
            zzfmVar = zzfmVarZzd;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzfmVar = zzanVar.zzd;
            mwc.g(obj);
        }
        zzfmVar.zza();
        return iicVar;
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final void zze(zzug zzugVar) {
        this.zzd = zzi(zzugVar.zzf());
    }

    @Override // com.google.android.recaptcha.internal.zzai
    public final boolean zzf() {
        return this.zzc;
    }

    public zzap() {
        this(null, null, 3, null);
    }

    public zzap(zzbb zzbbVar, zzcj zzcjVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(new zzbb(28800000L), new zzci(zg5.b));
    }
}
