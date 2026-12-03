package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzte extends zzon implements zzpt {
    private static final zzte zzb;
    private static volatile zzqa zzd;
    private zzou zze = zzon.zzB();

    static {
        zzte zzteVar = new zzte();
        zzb = zzteVar;
        zzon.zzI(zzte.class, zzteVar);
    }

    private zzte() {
    }

    public static zzte zzg() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzte();
        }
        zzth zzthVar = null;
        if (i2 == 4) {
            return new zztd(zzthVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (i2 != 6) {
            throw null;
        }
        zzqa zzqaVar = zzd;
        if (zzqaVar != null) {
            return zzqaVar;
        }
        synchronized (zzte.class) {
            try {
                zzoiVar = zzd;
                if (zzoiVar == null) {
                    zzoiVar = new zzoi(zzb);
                    zzd = zzoiVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzoiVar;
    }

    public final List zzi() {
        return this.zze;
    }
}
