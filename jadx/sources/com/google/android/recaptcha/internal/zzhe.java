package com.google.android.recaptcha.internal;

import defpackage.bn4;
import defpackage.rg6;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhe extends zzhb {
    private final zzhd zza;
    private final String zzb;

    public zzhe(zzhd zzhdVar, String str, Object obj) {
        super(obj);
        this.zza = zzhdVar;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzhb
    public final boolean zza(Object obj, Method method, Object[] objArr) {
        List listAsList;
        if (!rg6.d(method.getName(), this.zzb)) {
            return false;
        }
        zzhd zzhdVar = this.zza;
        if (objArr != null) {
            listAsList = Arrays.asList(objArr);
            listAsList.getClass();
        } else {
            listAsList = bn4.a;
        }
        zzhdVar.zzb(listAsList);
        return true;
    }
}
