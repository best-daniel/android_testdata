package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.sbf;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzed extends utb implements bb5 {
    Object zza;
    int zzb;
    final /* synthetic */ zzer zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzue zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzed(zzer zzerVar, String str, long j, zzue zzueVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzc = zzerVar;
        this.zzd = str;
        this.zze = j;
        this.zzf = zzueVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzed(this.zzc, this.zzd, this.zze, this.zzf, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzed) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        zzfm zzfmVar = this.zzb;
        try {
            if (zzfmVar != 0) {
                zzfm zzfmVar2 = (zzfm) this.zza;
                mwc.g(obj);
                zzfmVar = zzfmVar2;
            } else {
                mwc.g(obj);
                zzfm zzfmVarZzf = this.zzc.zzv(this.zzd).zzf(28);
                long j = this.zze;
                zzec zzecVar = new zzec(this.zzc, this.zzf, zzfmVarZzf, null);
                this.zza = zzfmVarZzf;
                this.zzb = 1;
                obj = sbf.f(j, zzecVar, this);
                zh3 zh3Var = zh3.a;
                zzfmVar = zzfmVarZzf;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            }
            return (zzug) obj;
        } catch (zzbr e) {
            zzbr zzbrVarZzt = this.zzc.zzt(e, e);
            zzfmVar.zzb(zzbrVarZzt);
            throw zzbrVarZzt;
        } catch (TimeoutCancellationException e2) {
            zzbr zzbrVarZzt2 = this.zzc.zzt(e2, new zzbr(zzbp.zzc, zzbo.zzb, e2.getMessage()));
            zzfmVar.zzb(zzbrVarZzt2);
            throw zzbrVarZzt2;
        } catch (Exception e3) {
            zzbr zzbrVarZzt3 = this.zzc.zzt(e3, new zzbr(zzbp.zzc, zzbo.zzZ, e3.getMessage()));
            zzfmVar.zzb(zzbrVarZzt3);
            throw zzbrVarZzt3;
        }
    }
}
