package com.google.android.recaptcha.internal;

import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.sbf;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzew extends utb implements Function1 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfa zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzew(long j, zzfa zzfaVar, jf3 jf3Var) {
        super(1, jf3Var);
        this.zzb = j;
        this.zzc = zzfaVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new zzew(this.zzb, this.zzc, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzew) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            long j = this.zzb;
            zzev zzevVar = new zzev(this.zzc, null);
            this.zza = 1;
            Object objF = sbf.f(j, zzevVar, this);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
        }
        return iic.a;
    }
}
