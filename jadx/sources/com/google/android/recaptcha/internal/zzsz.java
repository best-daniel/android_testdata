package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzsz extends zzon implements zzpt {
    private static final zzsz zzb;
    private static volatile zzqa zzd;
    private int zze;
    private zzsd zzg;
    private zzru zzh;
    private zzsg zzi;
    private String zzf = "";
    private String zzj = "";
    private String zzk = "";

    static {
        zzsz zzszVar = new zzsz();
        zzb = zzszVar;
        zzon.zzI(zzsz.class, zzszVar);
    }

    private zzsz() {
    }

    public static zzsx zzf() {
        return (zzsx) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzsz zzszVar, zzru zzruVar) {
        zzruVar.getClass();
        zzszVar.zzh = zzruVar;
        zzszVar.zze |= 2;
    }

    public static /* synthetic */ void zzj(zzsz zzszVar, String str) {
        str.getClass();
        zzszVar.zzk = str;
    }

    public static /* synthetic */ void zzk(zzsz zzszVar, String str) {
        str.getClass();
        zzszVar.zzj = str;
    }

    public static /* synthetic */ void zzl(zzsz zzszVar, String str) {
        str.getClass();
        zzszVar.zzf = str;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005Ȉ\u0006Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new zzsz();
        }
        zzsy zzsyVar = null;
        if (i2 == 4) {
            return new zzsx(zzsyVar);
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
        synchronized (zzsz.class) {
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
