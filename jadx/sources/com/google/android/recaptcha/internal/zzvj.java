package com.google.android.recaptcha.internal;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvj extends zzon implements zzpt {
    private static final zzvj zzb;
    private static volatile zzqa zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzvj zzvjVar = new zzvj();
        zzb = zzvjVar;
        zzon.zzI(zzvj.class, zzvjVar);
    }

    private zzvj() {
    }

    public static zzvj zzg(InputStream inputStream) {
        return (zzvj) zzon.zzw(zzb, inputStream);
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzvj();
        }
        zzvv zzvvVar = null;
        if (i2 == 4) {
            return new zzvi(zzvvVar);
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
        synchronized (zzvj.class) {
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

    public final zzvk zzi() {
        zzvk zzvkVarZzb = zzvk.zzb(this.zzg);
        return zzvkVarZzb == null ? zzvk.UNRECOGNIZED : zzvkVarZzb;
    }
}
