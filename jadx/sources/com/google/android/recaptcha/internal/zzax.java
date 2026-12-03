package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import defpackage.ma5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzax implements ma5 {
    public static final zzax zza = new zzax();

    @Override // defpackage.ma5
    public final Object invoke() throws zzbr {
        int i = zzbj.zza;
        Object objZzb = zzbi.zza().zzb(-800379174);
        if (objZzb != null) {
            return (StandardIntegrityManager) objZzb;
        }
        throw new zzbr(zzbp.zzb, zzbo.zzaA, null);
    }
}
