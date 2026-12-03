package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzrx extends zzon implements zzpt {
    private static final zzrx zzb;
    private static volatile zzqa zzd;
    private zzmn zze;
    private String zzf;
    private zzmn zzg;
    private String zzh;
    private String zzi;
    private zzmn zzj;
    private String zzk;
    private zzmn zzl;

    static {
        zzrx zzrxVar = new zzrx();
        zzb = zzrxVar;
        zzon.zzI(zzrx.class, zzrxVar);
    }

    private zzrx() {
        zzmn zzmnVar = zzmn.zzb;
        this.zze = zzmnVar;
        this.zzf = "";
        this.zzg = zzmnVar;
        this.zzh = "";
        this.zzi = "";
        this.zzj = zzmnVar;
        this.zzk = "";
        this.zzl = zzmnVar;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003\n\u0004Ȉ\u0005Ȉ\u0006\n\u0007Ȉ\b\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new zzrx();
        }
        zzrw zzrwVar = null;
        if (i2 == 4) {
            return new zzrv(zzrwVar);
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
        synchronized (zzrx.class) {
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
