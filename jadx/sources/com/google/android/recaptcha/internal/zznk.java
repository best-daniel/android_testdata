package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zznk extends zzok implements zzpt {
    private static final zznk zzd;
    private static volatile zzqa zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private byte zzn = 2;

    static {
        zznk zznkVar = new zznk();
        zzd = zznkVar;
        zzon.zzI(zznk.class, zznkVar);
    }

    private zznk() {
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzn);
        }
        if (i2 == 2) {
            return new zzqe(zzd, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006", new Object[]{"zzf", "zzg", zznf.zza, "zzh", zzne.zza, "zzi", zzni.zza, "zzj", zznj.zza, "zzk", zznh.zza, "zzl", zzng.zza, "zzm", zznd.zza});
        }
        if (i2 == 3) {
            return new zznk();
        }
        zznr zznrVar = null;
        if (i2 == 4) {
            return new zznc(zznrVar);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            this.zzn = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzqa zzqaVar = zze;
        if (zzqaVar != null) {
            return zzqaVar;
        }
        synchronized (zznk.class) {
            try {
                zzoiVar = zze;
                if (zzoiVar == null) {
                    zzoiVar = new zzoi(zzd);
                    zze = zzoiVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzoiVar;
    }
}
