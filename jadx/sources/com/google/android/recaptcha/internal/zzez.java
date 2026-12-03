package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.h13;
import defpackage.i13;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzez extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzfa zzb;
    final /* synthetic */ h13 zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzez(zzfa zzfaVar, h13 h13Var, long j, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzfaVar;
        this.zzc = h13Var;
        this.zzd = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzez(this.zzb, this.zzc, this.zzd, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzez) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Exception {
        zzbr zzbrVar;
        zzez zzezVar;
        zzbr e;
        if (this.zza != 0) {
            try {
                mwc.g(obj);
                zzezVar = this;
            } catch (zzbr e2) {
                zzbrVar = e2;
                zzezVar = this;
                zzezVar.zzb.zzg = zzde.zzd;
                ((i13) zzezVar.zzc).g0(zzbrVar);
            }
        } else {
            mwc.g(obj);
            try {
                zzcg zzcgVar = zzcg.zza;
                zzex zzexVar = new zzex(this.zzb);
                zzey zzeyVar = new zzey(this.zzb, this.zzd, this.zzc, null);
                this.zza = 1;
                zzezVar = this;
                try {
                    obj = zzcgVar.zza(zzexVar, 100L, 1000L, 2.0d, zzeyVar, zzezVar);
                    zh3 zh3Var = zh3.a;
                    if (obj == zh3Var) {
                        return zh3Var;
                    }
                } catch (zzbr e3) {
                    e = e3;
                    zzbrVar = e;
                    zzezVar.zzb.zzg = zzde.zzd;
                    ((i13) zzezVar.zzc).g0(zzbrVar);
                }
            } catch (zzbr e4) {
                e = e4;
                zzezVar = this;
                zzbrVar = e;
                zzezVar.zzb.zzg = zzde.zzd;
                ((i13) zzezVar.zzc).g0(zzbrVar);
            }
        }
        ((Boolean) obj).getClass();
        return iic.a;
    }
}
