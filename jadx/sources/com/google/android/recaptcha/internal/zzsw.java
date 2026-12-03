package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzsw extends zzon implements zzpt {
    private static final zzsw zzb;
    private static volatile zzqa zzd;
    private int zze;
    private zznv zzf;
    private zzqt zzg;
    private zznv zzh;
    private zzqt zzi;

    static {
        zzsw zzswVar = new zzsw();
        zzb = zzswVar;
        zzon.zzI(zzsw.class, zzswVar);
    }

    private zzsw() {
    }

    public static zzsu zzf() {
        return (zzsu) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzsw zzswVar, zzqt zzqtVar) {
        zzqtVar.getClass();
        zzswVar.zzi = zzqtVar;
        zzswVar.zze |= 8;
    }

    public static /* synthetic */ void zzj(zzsw zzswVar, zznv zznvVar) {
        zznvVar.getClass();
        zzswVar.zzh = zznvVar;
        zzswVar.zze |= 4;
    }

    public static /* synthetic */ void zzk(zzsw zzswVar, zzqt zzqtVar) {
        zzqtVar.getClass();
        zzswVar.zzg = zzqtVar;
        zzswVar.zze |= 2;
    }

    public static /* synthetic */ void zzl(zzsw zzswVar, zznv zznvVar) {
        zznvVar.getClass();
        zzswVar.zzf = zznvVar;
        zzswVar.zze |= 1;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzsw();
        }
        zzsv zzsvVar = null;
        if (i2 == 4) {
            return new zzsu(zzsvVar);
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
        synchronized (zzsw.class) {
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
}
