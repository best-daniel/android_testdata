package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzdq extends utb implements Function1 {
    int zza;
    final /* synthetic */ bb5 zzb;
    final /* synthetic */ zzfi zzc;
    final /* synthetic */ zzfm zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdq(bb5 bb5Var, zzfi zzfiVar, zzfm zzfmVar, jf3 jf3Var) {
        super(1, jf3Var);
        this.zzb = bb5Var;
        this.zzc = zzfiVar;
        this.zzd = zzfmVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new zzdq(this.zzb, this.zzc, this.zzd, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzdq) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            bb5 bb5Var = this.zzb;
            zzfi zzfiVar = this.zzc;
            this.zza = 1;
            obj = bb5Var.invoke(zzfiVar, this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        }
        this.zzd.zza();
        return obj;
    }
}
