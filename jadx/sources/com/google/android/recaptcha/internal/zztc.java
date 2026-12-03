package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zztc extends zzon implements zzpt {
    private static final zztc zzb;
    private static volatile zzqa zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private zznv zzj;
    private zzqt zzk;
    private int zzl;
    private zzsj zzm;
    private String zzh = "";
    private String zzi = "";
    private zzou zzn = zzon.zzB();

    static {
        zztc zztcVar = new zztc();
        zzb = zztcVar;
        zzon.zzI(zztc.class, zztcVar);
    }

    private zztc() {
    }

    public static zztc zzg() {
        return zzb;
    }

    public static zztc zzi(byte[] bArr) {
        return (zztc) zzon.zzx(zzb, bArr);
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\t\u0000\u0001\u0001\u000b\t\u0000\u0001\u0000\u0001\u0004\u0003ဉ\u0000\u0004ဉ\u0001\u0005\f\u0007\u001b\b\f\tȈ\nȈ\u000bဉ\u0002", new Object[]{"zze", "zzf", "zzj", "zzk", "zzl", "zzn", zzst.class, "zzg", "zzh", "zzi", "zzm"});
        }
        if (i2 == 3) {
            return new zztc();
        }
        zztb zztbVar = null;
        if (i2 == 4) {
            return new zzta(zztbVar);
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
        synchronized (zztc.class) {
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
