package com.google.android.recaptcha.internal;

import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzdn extends utb implements Function1 {
    final /* synthetic */ zzds zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdn(zzds zzdsVar, String str, jf3 jf3Var) {
        super(1, jf3Var);
        this.zza = zzdsVar;
        this.zzb = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new zzdn(this.zza, this.zzb, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzdn) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        return zzds.zzc(this.zza, this.zzb);
    }
}
