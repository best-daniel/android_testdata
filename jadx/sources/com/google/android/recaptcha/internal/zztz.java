package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zztz extends zzon implements zzpt {
    private static final zztz zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zztz zztzVar = new zztz();
        zzb = zztzVar;
        zzon.zzI(zztz.class, zztzVar);
    }

    private zztz() {
    }

    public static zzty zzf() {
        return (zzty) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zztz zztzVar, String str) {
        str.getClass();
        zztzVar.zze |= 2;
        zztzVar.zzg = str;
    }

    public static /* synthetic */ void zzj(zztz zztzVar, String str) {
        str.getClass();
        zztzVar.zze |= 1;
        zztzVar.zzf = str;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zztz();
        }
        zzuc zzucVar = null;
        if (i2 == 4) {
            return new zzty(zzucVar);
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
        synchronized (zztz.class) {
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
