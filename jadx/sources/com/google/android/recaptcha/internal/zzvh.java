package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvh extends zzon implements zzpt {
    private static final zzvh zzb;
    private static volatile zzqa zzd;
    private int zze;

    static {
        zzvh zzvhVar = new zzvh();
        zzb = zzvhVar;
        zzon.zzI(zzvh.class, zzvhVar);
    }

    private zzvh() {
    }

    public static zzvh zzg(byte[] bArr) {
        return (zzvh) zzon.zzx(zzb, bArr);
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzvh();
        }
        zzvv zzvvVar = null;
        if (i2 == 4) {
            return new zzvg(zzvvVar);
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
        synchronized (zzvh.class) {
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
        zzvk zzvkVarZzb = zzvk.zzb(this.zze);
        return zzvkVarZzb == null ? zzvk.UNRECOGNIZED : zzvkVarZzb;
    }
}
