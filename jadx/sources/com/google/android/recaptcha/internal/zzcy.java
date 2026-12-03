package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import defpackage.kv2;
import defpackage.zg5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcy {
    public static final void zza(Application application) {
        int i = zzbj.zza;
        zzbk[] zzbkVarArr = {new zzbk(915034671, new zzbn(null, 1, null)), new zzbk(915034837, new zzgy()), new zzbk(915034676, new zzbs()), new zzbk(915034946, new zzkj()), new zzbk(915034696, new zzch("https://www.recaptcha.net/recaptcha/api3")), new zzbk(915034807, new zzfz(null, 1, null)), new zzbk(915034827, new zzgo(true)), new zzbk(735120228, application), new zzbk(915034677, new zzbt(application)), new zzbk(915034826, new zzgn()), new zzbk(915034662, new zzcb(application)), new zzbk(915034813, new zzgc()), new zzbk(915034819, new zzgg()), new zzbk(915034822, new zzgj()), new zzbk(915034698, new zzci(zg5.b)), new zzbk(915034691, new zzbx()), new zzbk(915034802, new zzfw()), new zzbk(915034795, new zzft(application)), new zzbk(915034791, new zzfj()), new zzbk(1931397515, application.getContentResolver()), new zzbk(-800379174, IntegrityManagerFactory.createStandard(application)), new zzbk(-940314075, new zzh(kv2.n(new zzad(null, 1, null), new zzs(null, null, 3, null), new zzkg())))};
        for (int i2 = 0; i2 < 22; i2++) {
            zzbk zzbkVar = zzbkVarArr[i2];
            if (!zzbj.zzc.containsKey(Integer.valueOf(zzbkVar.zza()))) {
                zzbj.zzc.put(Integer.valueOf(zzbkVar.zza()), zzbkVar);
            }
        }
    }
}
