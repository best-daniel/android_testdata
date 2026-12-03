package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jv2;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzgz extends utb implements bb5 {
    final /* synthetic */ String[] zza;
    final /* synthetic */ zzha zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgz(String[] strArr, zzha zzhaVar, String str, jf3 jf3Var) {
        super(2, jf3Var);
        this.zza = strArr;
        this.zzb = zzhaVar;
        this.zzc = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzgz(this.zza, this.zzb, this.zzc, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgz) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        String[] strArr = this.zza;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("\"" + str + "\"");
        }
        this.zzb.zza.evaluateJavascript(this.zzc + "(" + jv2.V(arrayList, ",", null, null, null, 62) + ")", null);
        return iic.a;
    }
}
