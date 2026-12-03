package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zztx extends zzon implements zzpt {
    private static final zztx zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private zzub zzk;
    private zztr zzl;
    private zztz zzm;
    private zztj zzn;
    private zztv zzo;

    static {
        zztx zztxVar = new zztx();
        zzb = zztxVar;
        zzon.zzI(zztx.class, zztxVar);
    }

    private zztx() {
    }

    public static /* synthetic */ void zzN(zztx zztxVar, String str) {
        str.getClass();
        zztxVar.zze |= 1;
        zztxVar.zzf = str;
    }

    public static /* synthetic */ void zzO(zztx zztxVar, zztj zztjVar) {
        zztjVar.getClass();
        zztxVar.zzn = zztjVar;
        zztxVar.zze |= 256;
    }

    public static /* synthetic */ void zzP(zztx zztxVar, zztr zztrVar) {
        zztrVar.getClass();
        zztxVar.zzl = zztrVar;
        zztxVar.zze |= 64;
    }

    public static /* synthetic */ void zzQ(zztx zztxVar, zzub zzubVar) {
        zzubVar.getClass();
        zztxVar.zzk = zzubVar;
        zztxVar.zze |= 32;
    }

    public static /* synthetic */ void zzR(zztx zztxVar, zztz zztzVar) {
        zztzVar.getClass();
        zztxVar.zzm = zztzVar;
        zztxVar.zze |= 128;
    }

    public static zztw zzf() {
        return (zztw) zzb.zzq();
    }

    public static zztx zzi(byte[] bArr) {
        return (zztx) zzon.zzx(zzb, bArr);
    }

    @Deprecated
    public final String zzM() {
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
            return zzon.zzF(zzb, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new zztx();
        }
        zzuc zzucVar = null;
        if (i2 == 4) {
            return new zztw(zzucVar);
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
        synchronized (zztx.class) {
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

    @Deprecated
    public final String zzj() {
        return this.zzi;
    }

    public final String zzk() {
        return this.zzf;
    }

    @Deprecated
    public final String zzl() {
        return this.zzg;
    }
}
