package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzdm extends utb implements bb5 {
    Object zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzds zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzdf zzf;
    final /* synthetic */ String zzg;
    final /* synthetic */ zzcc zzh;
    final /* synthetic */ zzcz zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdm(zzds zzdsVar, long j, zzdf zzdfVar, String str, zzcc zzccVar, zzcz zzczVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzd = zzdsVar;
        this.zze = j;
        this.zzf = zzdfVar;
        this.zzg = str;
        this.zzh = zzccVar;
        this.zzi = zzczVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        zzdm zzdmVar = new zzdm(this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, jf3Var);
        zzdmVar.zzc = obj;
        return zzdmVar;
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdm) create((zzfi) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        zzfi zzfiVar;
        zzdf zzdfVar;
        if (this.zzb != 0) {
            zzdfVar = (zzdf) this.zza;
            zzfiVar = (zzfi) this.zzc;
            mwc.g(obj);
        } else {
            mwc.g(obj);
            zzfiVar = (zzfi) this.zzc;
            zzds.zzh(this.zzd, this.zze);
            zzdf zzdfVarZzb = this.zzf;
            if (zzdfVarZzb == null) {
                zzdfVarZzb = zzds.zzb(this.zzd, this.zzg, this.zzh, this.zzi, zzfiVar);
            }
            zzdfVar = zzdfVarZzb;
            long j = this.zze;
            this.zzc = zzfiVar;
            this.zza = zzdfVar;
            this.zzb = 1;
            Object objZzb = zzdfVar.zzb(j, this);
            zh3 zh3Var = zh3.a;
            if (objZzb == zh3Var) {
                return zh3Var;
            }
        }
        zzdz zzdzVar = new zzdz(zzdfVar, this.zzg, this.zzh, zzfiVar);
        this.zzd.zzc = zzdzVar;
        return zzdzVar;
    }
}
