package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.dm6;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.xse;
import defpackage.zh3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzaa extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzad zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(zzad zzadVar, String str, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzadVar;
        this.zzc = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        zzaa zzaaVar = new zzaa(this.zzb, this.zzc, jf3Var);
        zzaaVar.zzd = obj;
        return zzaaVar;
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaa) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        mwc.g(obj);
        if (i == 0) {
            xh3 xh3Var = (xh3) this.zzd;
            ArrayList arrayList = new ArrayList();
            this.zzb.zzo().put(this.zzc, arrayList);
            ArrayList arrayList2 = new ArrayList();
            List list = this.zzb.zza;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzai) obj2).zzf()) {
                    arrayList3.add(obj2);
                }
            }
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                arrayList2.add(wye.e(xh3Var, null, null, new zzz((zzai) obj3, this.zzc, arrayList, null), 3));
            }
            dm6[] dm6VarArr = (dm6[]) arrayList2.toArray(new dm6[0]);
            dm6[] dm6VarArr2 = (dm6[]) Arrays.copyOf(dm6VarArr, dm6VarArr.length);
            this.zza = 1;
            Object objJ = xse.j(dm6VarArr2, this);
            zh3 zh3Var = zh3.a;
            if (objJ == zh3Var) {
                return zh3Var;
            }
        }
        return new gv9(this.zzb.zzq(this.zzc));
    }
}
