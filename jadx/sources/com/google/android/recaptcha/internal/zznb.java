package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zznb extends zzok implements zzpt {
    private static final zznb zzd;
    private static volatile zzqa zze;
    private int zzf;
    private boolean zzg;
    private zznk zzh;
    private boolean zzi;
    private zznm zzj;
    private byte zzl = 2;
    private zzou zzk = zzqd.zze();

    static {
        zznb zznbVar = new zznb();
        zzd = zznbVar;
        zzon.zzI(zznb.class, zznbVar);
    }

    private zznb() {
    }

    public static zznb zzg() {
        return zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return new zzqe(zzd, "\u0001\u0005\u0000\u0001\u0001ϧ\u0005\u0000\u0001\u0002\u0001ဇ\u0000\u0002ᐉ\u0001\u0003ဇ\u0002\u0004ဉ\u0003ϧЛ", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zznq.class});
        }
        if (i2 == 3) {
            return new zznb();
        }
        zznr zznrVar = null;
        if (i2 == 4) {
            return new zzna(zznrVar);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            this.zzl = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzqa zzqaVar = zze;
        if (zzqaVar != null) {
            return zzqaVar;
        }
        synchronized (zznb.class) {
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
