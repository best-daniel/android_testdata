package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzuw extends zzon implements zzpt {
    private static final zzuw zzb;
    private static volatile zzqa zzd;
    private int zze = 0;
    private Object zzf;

    static {
        zzuw zzuwVar = new zzuw();
        zzb = zzuwVar;
        zzon.zzI(zzuw.class, zzuwVar);
    }

    private zzuw() {
    }

    public static /* synthetic */ void zzM(zzuw zzuwVar, float f) {
        zzuwVar.zze = 9;
        zzuwVar.zzf = Float.valueOf(f);
    }

    public static /* synthetic */ void zzN(zzuw zzuwVar, int i) {
        zzuwVar.zze = 4;
        zzuwVar.zzf = Integer.valueOf(i);
    }

    public static /* synthetic */ void zzO(zzuw zzuwVar, int i) {
        zzuwVar.zze = 5;
        zzuwVar.zzf = Integer.valueOf(i);
    }

    public static /* synthetic */ void zzP(zzuw zzuwVar, long j) {
        zzuwVar.zze = 7;
        zzuwVar.zzf = Long.valueOf(j);
    }

    public static /* synthetic */ void zzQ(zzuw zzuwVar, String str) {
        str.getClass();
        zzuwVar.zze = 11;
        zzuwVar.zzf = str;
    }

    public static zzuv zzf() {
        return (zzuv) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzuw zzuwVar, boolean z) {
        zzuwVar.zze = 1;
        zzuwVar.zzf = Boolean.valueOf(z);
    }

    public static /* synthetic */ void zzj(zzuw zzuwVar, zzmn zzmnVar) {
        zzuwVar.zze = 2;
        zzuwVar.zzf = zzmnVar;
    }

    public static /* synthetic */ void zzk(zzuw zzuwVar, String str) {
        str.getClass();
        zzuwVar.zze = 3;
        zzuwVar.zzf = str;
    }

    public static /* synthetic */ void zzl(zzuw zzuwVar, double d) {
        zzuwVar.zze = 10;
        zzuwVar.zzf = Double.valueOf(d);
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u000b\u0001\u0000\u0001\u000b\u000b\u0000\u0000\u0000\u0001:\u0000\u0002=\u0000\u0003Ȼ\u0000\u0004B\u0000\u0005B\u0000\u0006>\u0000\u0007C\u0000\b6\u0000\t4\u0000\n3\u0000\u000bȻ\u0000", new Object[]{"zzf", "zze"});
        }
        if (i2 == 3) {
            return new zzuw();
        }
        zzuy zzuyVar = null;
        if (i2 == 4) {
            return new zzuv(zzuyVar);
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
        synchronized (zzuw.class) {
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
