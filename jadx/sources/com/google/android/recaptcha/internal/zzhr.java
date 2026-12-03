package com.google.android.recaptcha.internal;

import defpackage.kv2;
import defpackage.omc;
import defpackage.x40;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhr implements zzib {
    public static final zzhr zza = new zzhr();

    private zzhr() {
    }

    private static final boolean zzb(List list) {
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((zzvt) it.next()).zzR()));
        }
        return !arrayList.contains(Boolean.FALSE);
    }

    @Override // com.google.android.recaptcha.internal.zzib
    public final void zza(int i, zzhh zzhhVar, zzvt... zzvtVarArr) throws zzcv {
        if (!zzb(x40.M(zzvtVarArr))) {
            omc.f(4, 5, null);
            return;
        }
        for (zzvt zzvtVar : zzvtVarArr) {
            zzhhVar.zzc().zzb(zzvtVar.zzi());
        }
    }
}
