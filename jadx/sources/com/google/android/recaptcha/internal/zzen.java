package com.google.android.recaptcha.internal;

import android.app.Application;
import defpackage.ma5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzen implements ma5 {
    public static final zzen zza = new zzen();

    @Override // defpackage.ma5
    public final Object invoke() throws zzbr {
        int i = zzbj.zza;
        Object objZzb = zzbi.zza().zzb(735120228);
        if (objZzb != null) {
            return (Application) objZzb;
        }
        throw new zzbr(zzbp.zzb, zzbo.zzaA, null);
    }
}
