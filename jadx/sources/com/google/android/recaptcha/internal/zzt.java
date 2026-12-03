package com.google.android.recaptcha.internal;

import android.content.ContentResolver;
import defpackage.ma5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzt implements ma5 {
    public static final zzt zza = new zzt();

    @Override // defpackage.ma5
    public final Object invoke() throws zzbr {
        int i = zzbj.zza;
        Object objZzb = zzbi.zza().zzb(1931397515);
        if (objZzb != null) {
            return (ContentResolver) objZzb;
        }
        throw new zzbr(zzbp.zzb, zzbo.zzaA, null);
    }
}
