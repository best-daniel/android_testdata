package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzd extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzf zzb;
    final /* synthetic */ zztn zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zzf zzfVar, zztn zztnVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzfVar;
        this.zzc = zztnVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzd(this.zzb, this.zzc, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object objZzf;
        int i = this.zza;
        mwc.g(obj);
        if (i != 0) {
            objZzf = ((gv9) obj).a;
        } else {
            zzf zzfVar = this.zzb;
            zztn zztnVar = this.zzc;
            this.zza = 1;
            objZzf = zzfVar.zzf(zztnVar, this);
            zh3 zh3Var = zh3.a;
            if (objZzf == zh3Var) {
                return zh3Var;
            }
        }
        return new gv9(objZzf);
    }
}
