package com.google.android.recaptcha.internal;

import defpackage.iic;
import defpackage.jf3;
import defpackage.omc;
import defpackage.oq3;
import defpackage.qkf;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgx implements zzgs {
    private final xh3 zza;
    private final zzhj zzb;
    private final zzjb zzc;
    private final Map zzd;

    public zzgx(xh3 xh3Var, zzhj zzhjVar, zzjb zzjbVar, Map map) {
        this.zza = xh3Var;
        this.zzb = zzhjVar;
        this.zzc = zzjbVar;
        this.zzd = map;
    }

    public static final /* synthetic */ void zzf(zzgx zzgxVar, zzvu zzvuVar, zzhh zzhhVar) throws zzcv {
        zzkn zzknVarZzb = zzkn.zzb();
        int iZza = zzhhVar.zza();
        zzib zzibVar = (zzib) zzgxVar.zzd.get(Integer.valueOf(zzvuVar.zzf()));
        if (zzibVar == null) {
            omc.f(5, 2, null);
            return;
        }
        int iZzg = zzvuVar.zzg();
        zzvt[] zzvtVarArr = (zzvt[]) zzvuVar.zzj().toArray(new zzvt[0]);
        zzibVar.zza(iZzg, zzhhVar, (zzvt[]) Arrays.copyOf(zzvtVarArr, zzvtVarArr.length));
        if (iZza == zzhhVar.zza()) {
            zzhhVar.zzg(zzhhVar.zza() + 1);
        }
        zzknVarZzb.zzf();
        long jZza = zzknVarZzb.zza(TimeUnit.MICROSECONDS);
        int i = zzbz.zza;
        int iZzk = zzvuVar.zzk();
        if (iZzk != 1) {
            zzbz.zza(iZzk - 2, jZza);
        } else {
            oq3.n("Can't get the number of an unknown enum value.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(List list, zzhh zzhhVar, jf3 jf3Var) {
        Object objD = qkf.d(new zzgu(zzhhVar, list, this, null), jf3Var);
        return objD == zh3.a ? objD : iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzh(Exception exc, zzhh zzhhVar, jf3 jf3Var) {
        Object objD = qkf.d(new zzgv(exc, zzhhVar, this, null), jf3Var);
        return objD == zh3.a ? objD : iic.a;
    }

    @Override // com.google.android.recaptcha.internal.zzgs
    public final void zza(String str) {
        wye.e(this.zza, null, null, new zzgw(new zzhh(this.zzb), this, str, null), 3);
    }
}
