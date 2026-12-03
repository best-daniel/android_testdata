package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.ev9;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzac extends utb implements bb5 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zztn zzd;
    final /* synthetic */ zzad zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zztn zztnVar, zzad zzadVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzd = zztnVar;
        this.zze = zzadVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzac(this.zzd, this.zze, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzac) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        zztp zztpVarZzk;
        Iterator it;
        if (this.zzc != 0) {
            it = (Iterator) this.zzb;
            zztpVarZzk = (zztp) this.zza;
            mwc.g(obj);
        } else {
            mwc.g(obj);
            if (!this.zzd.zzU()) {
                return new gv9(new ev9(new zzbr(zzbp.zzb, zzbo.zzab, null)));
            }
            zztpVarZzk = this.zzd.zzk();
            if (zztpVarZzk.zzi().zzn()) {
                return new gv9(new ev9(new zzbr(zzbp.zzb, zzbo.zzab, null)));
            }
            this.zze.zzb = zztpVarZzk.zzi();
            it = this.zze.zza.iterator();
        }
        while (it.hasNext()) {
            zzai zzaiVar = (zzai) it.next();
            this.zza = zztpVarZzk;
            this.zzb = it;
            this.zzc = 1;
            Object objZzd = zzaiVar.zzd(zztpVarZzk, this);
            zh3 zh3Var = zh3.a;
            if (objZzd == zh3Var) {
                return zh3Var;
            }
        }
        return new gv9(iic.a);
    }
}
