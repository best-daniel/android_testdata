package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvd extends zzon implements zzpt {
    private static final zzvd zzb;
    private static volatile zzqa zzd;
    private int zze;
    private int zzi;
    private boolean zzm;
    private boolean zzn;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzo = "";
    private String zzp = "";

    static {
        zzvd zzvdVar = new zzvd();
        zzb = zzvdVar;
        zzon.zzI(zzvd.class, zzvdVar);
    }

    private zzvd() {
    }

    public static /* synthetic */ void zzM(zzvd zzvdVar, String str) {
        str.getClass();
        zzvdVar.zzk = str;
    }

    public static /* synthetic */ void zzN(zzvd zzvdVar, String str) {
        str.getClass();
        zzvdVar.zzg = str;
    }

    public static /* synthetic */ void zzP(zzvd zzvdVar, String str) {
        str.getClass();
        zzvdVar.zzj = str;
    }

    public static /* synthetic */ void zzQ(zzvd zzvdVar, String str) {
        str.getClass();
        zzvdVar.zzf = str;
    }

    public static zzvc zzf() {
        return (zzvc) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzvd zzvdVar, String str) {
        str.getClass();
        zzvdVar.zzo = str;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0006Ȉ\u0007Ȉ\bȈ\t\u0007\n\u0007\u000bȈ\fለ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new zzvd();
        }
        zzvv zzvvVar = null;
        if (i2 == 4) {
            return new zzvc(zzvvVar);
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
        synchronized (zzvd.class) {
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
