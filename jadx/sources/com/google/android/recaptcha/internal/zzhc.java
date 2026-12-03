package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.bn4;
import defpackage.rg6;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhc extends zzhb {
    private final bb5 zza;
    private final String zzb;

    public zzhc(bb5 bb5Var, String str, Object obj) {
        super(obj);
        this.zza = bb5Var;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzhb
    public final boolean zza(Object obj, Method method, Object[] objArr) {
        List arrayList;
        if (!rg6.d(method.getName(), this.zzb)) {
            return false;
        }
        zzuu zzuuVarZzf = zzux.zzf();
        if (objArr != null) {
            arrayList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                zzuv zzuvVarZzf = zzuw.zzf();
                zzuvVarZzf.zzw(obj2.toString());
                arrayList.add((zzuw) zzuvVarZzf.zzk());
            }
        } else {
            arrayList = bn4.a;
        }
        zzuuVarZzf.zze(arrayList);
        zzux zzuxVar = (zzux) zzuuVarZzf.zzk();
        bb5 bb5Var = this.zza;
        byte[] bArrZzd = zzuxVar.zzd();
        bb5Var.invoke(objArr, zzlq.zzh().zzi(bArrZzd, 0, bArrZzd.length));
        return true;
    }
}
