package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzqc {
    public static final /* synthetic */ int zza = 0;
    private static final zzqc zzb = new zzqc();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final zzqh zzc = new zzpk();

    private zzqc() {
    }

    public static zzqc zza() {
        return zzb;
    }

    public final zzqg zzb(Class cls) {
        zzov.zzc(cls, "messageType");
        zzqg zzqgVar = (zzqg) this.zzd.get(cls);
        if (zzqgVar != null) {
            return zzqgVar;
        }
        zzqg zzqgVarZza = this.zzc.zza(cls);
        zzov.zzc(cls, "messageType");
        zzqg zzqgVar2 = (zzqg) this.zzd.putIfAbsent(cls, zzqgVarZza);
        return zzqgVar2 == null ? zzqgVarZza : zzqgVar2;
    }
}
