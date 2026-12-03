package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzue extends zzon implements zzpt {
    private static final zzue zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private zztx zzm;

    static {
        zzue zzueVar = new zzue();
        zzb = zzueVar;
        zzon.zzI(zzue.class, zzueVar);
    }

    private zzue() {
    }

    public static /* synthetic */ void zzM(zzue zzueVar, String str) {
        str.getClass();
        zzueVar.zze |= 4;
        zzueVar.zzh = str;
    }

    public static zzud zzf() {
        return (zzud) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzue zzueVar, String str) {
        str.getClass();
        zzueVar.zze |= 8;
        zzueVar.zzi = str;
    }

    public static /* synthetic */ void zzj(zzue zzueVar, String str) {
        str.getClass();
        zzueVar.zze |= 2;
        zzueVar.zzg = str;
    }

    public static /* synthetic */ void zzk(zzue zzueVar, String str) {
        str.getClass();
        zzueVar.zze |= 1;
        zzueVar.zzf = str;
    }

    public static /* synthetic */ void zzl(zzue zzueVar, zztx zztxVar) {
        zztxVar.getClass();
        zzueVar.zzm = zztxVar;
        zzueVar.zze |= 128;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\bဉ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new zzue();
        }
        zzuj zzujVar = null;
        if (i2 == 4) {
            return new zzud(zzujVar);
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
        synchronized (zzue.class) {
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
