package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zztp extends zzon implements zzpt {
    private static final zztp zzb;
    private static volatile zzqa zzd;
    private zzmn zze;
    private String zzf;
    private long zzg;
    private zzmn zzh;
    private String zzi;
    private String zzj;

    static {
        zztp zztpVar = new zztp();
        zzb = zztpVar;
        zzon.zzI(zztp.class, zztpVar);
    }

    private zztp() {
        zzmn zzmnVar = zzmn.zzb;
        this.zze = zzmnVar;
        this.zzf = "";
        this.zzh = zzmnVar;
        this.zzi = "";
        this.zzj = "";
    }

    public static zztp zzk() {
        return zzb;
    }

    public final long zzf() {
        return this.zzg;
    }

    public final zzmn zzg() {
        return this.zzh;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003\u0002\u0004\n\u0005Ȉ\u0006Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zztp();
        }
        zzuc zzucVar = null;
        if (i2 == 4) {
            return new zzto(zzucVar);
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
        synchronized (zztp.class) {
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

    public final zzmn zzi() {
        return this.zze;
    }

    public final String zzl() {
        return this.zzf;
    }
}
