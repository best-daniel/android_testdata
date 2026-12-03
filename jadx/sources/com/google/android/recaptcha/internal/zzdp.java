package com.google.android.recaptcha.internal;

import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzdp extends utb implements Function1 {
    int zza;
    final /* synthetic */ Function1 zzb;
    final /* synthetic */ zzfm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdp(Function1 function1, zzfm zzfmVar, jf3 jf3Var) {
        super(1, jf3Var);
        this.zzb = function1;
        this.zzc = zzfmVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new zzdp(this.zzb, this.zzc, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzdp) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            Function1 function1 = this.zzb;
            this.zza = 1;
            obj = function1.invoke(this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        }
        if (obj != null) {
            this.zzc.zza();
        }
        return obj;
    }
}
