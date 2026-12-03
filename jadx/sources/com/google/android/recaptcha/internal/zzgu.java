package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.bye;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jv2;
import defpackage.mwc;
import defpackage.qkf;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzgu extends utb implements bb5 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zzhh zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzgx zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgu(zzhh zzhhVar, List list, zzgx zzgxVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzhhVar;
        this.zzc = list;
        this.zzd = zzgxVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        zzgu zzguVar = new zzgu(this.zzb, this.zzc, this.zzd, jf3Var);
        zzguVar.zzf = obj;
        return zzguVar;
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgu) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        iic iicVar = iic.a;
        mwc.g(obj);
        if (i != 0) {
            return iicVar;
        }
        xh3 xh3Var = (xh3) this.zzf;
        while (true) {
            zzhh zzhhVar = this.zzb;
            if (zzhhVar.zza() < 0) {
                break;
            }
            if (zzhhVar.zza() >= this.zzc.size() || !qkf.g(xh3Var)) {
                break;
            }
            zzvu zzvuVar = (zzvu) this.zzc.get(this.zzb.zza());
            try {
                zzgx.zzf(this.zzd, zzvuVar, this.zzb);
            } catch (Exception e) {
                zzvuVar.zzk();
                bye.a(zzvuVar.zzg());
                List listZzj = zzvuVar.zzj();
                final zzgx zzgxVar = this.zzd;
                jv2.V(listZzj, null, null, null, new Function1(zzgxVar) { // from class: com.google.android.recaptcha.internal.zzgt
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        ((zzvt) obj2).getClass();
                        return "";
                    }
                }, 31);
                zzgx zzgxVar2 = this.zzd;
                zzhh zzhhVar2 = this.zzb;
                this.zza = 1;
                Object objZzh = zzgxVar2.zzh(e, zzhhVar2, this);
                zh3 zh3Var = zh3.a;
                if (objZzh == zh3Var) {
                    return zh3Var;
                }
            }
        }
        return iicVar;
    }
}
