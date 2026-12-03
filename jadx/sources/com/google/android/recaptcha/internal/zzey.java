package com.google.android.recaptcha.internal;

import defpackage.h13;
import defpackage.i13;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzey extends utb implements Function1 {
    Object zza;
    int zzb;
    final /* synthetic */ zzfa zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ h13 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzey(zzfa zzfaVar, long j, h13 h13Var, jf3 jf3Var) {
        super(1, jf3Var);
        this.zzc = zzfaVar;
        this.zzd = j;
        this.zze = h13Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new zzey(this.zzc, this.zzd, this.zze, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzey) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        zzfm zzfmVarZzf;
        int i = this.zzb;
        zh3 zh3Var = zh3.a;
        try {
            if (i == 0) {
                mwc.g(obj);
                zzfmVarZzf = this.zzc.zzc.zzf(41);
                zzer zzerVar = this.zzc.zza;
                long j = this.zzd;
                this.zza = zzfmVarZzf;
                this.zzb = 1;
                obj = zzerVar.zzp(j, this);
                if (obj != zh3Var) {
                }
                return zh3Var;
            }
            zzfmVarZzf = (zzfm) this.zza;
            if (i != 1) {
                mwc.g(obj);
            } else {
                mwc.g(obj);
            }
            zzfmVarZzf.zza();
            this.zzc.zzg = zzde.zzb;
            return Boolean.valueOf(((i13) this.zze).S(iic.a));
            zztn zztnVar = (zztn) obj;
            this.zzc.zzf = zztnVar;
            zzer zzerVar2 = this.zzc.zza;
            long j2 = this.zzd;
            this.zza = zzfmVarZzf;
            this.zzb = 2;
            if (zzerVar2.zzo(zztnVar, j2, this) == zh3Var) {
                return zh3Var;
            }
            zzfmVarZzf.zza();
            this.zzc.zzg = zzde.zzb;
            return Boolean.valueOf(((i13) this.zze).S(iic.a));
        } catch (zzbr e) {
            this.zzc.zze = e;
            zzfmVarZzf.zzb(e);
            throw e;
        }
    }
}
