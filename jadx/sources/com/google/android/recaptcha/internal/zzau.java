package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzau extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzbb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzau(zzbb zzbbVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzbbVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzau(this.zzb, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzau) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            this.zzb.zzc = zzbc.zza;
            zzbb zzbbVar = this.zzb;
            this.zza = 1;
            Object objZze = zzbbVar.zze(this);
            zh3 zh3Var = zh3.a;
            if (objZze == zh3Var) {
                return zh3Var;
            }
        }
        return iic.a;
    }
}
