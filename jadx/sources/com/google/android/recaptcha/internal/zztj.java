package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zztj extends zzon implements zzpt {
    private static final zztj zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";

    static {
        zztj zztjVar = new zztj();
        zzb = zztjVar;
        zzon.zzI(zztj.class, zztjVar);
    }

    private zztj() {
    }

    public static zzti zzf() {
        return (zzti) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zztj zztjVar, String str) {
        zztjVar.zze |= 1;
        zztjVar.zzf = str;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zztj();
        }
        zzuc zzucVar = null;
        if (i2 == 4) {
            return new zzti(zzucVar);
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
        synchronized (zztj.class) {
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
