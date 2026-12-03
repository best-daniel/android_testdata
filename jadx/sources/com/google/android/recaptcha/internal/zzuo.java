package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzuo extends zzon implements zzpt {
    private static final zzuo zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";
    private zzou zzg = zzon.zzB();

    static {
        zzuo zzuoVar = new zzuo();
        zzb = zzuoVar;
        zzon.zzI(zzuo.class, zzuoVar);
    }

    private zzuo() {
    }

    public static zzun zzf() {
        return (zzun) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzuo zzuoVar, Iterable iterable) {
        zzuoVar.zzl();
        zzlx.zzc(iterable, zzuoVar.zzg);
    }

    public static /* synthetic */ void zzj(zzuo zzuoVar, zzum zzumVar) {
        zzumVar.getClass();
        zzuoVar.zzl();
        zzuoVar.zzg.add(zzumVar);
    }

    public static /* synthetic */ void zzk(zzuo zzuoVar, String str) {
        str.getClass();
        zzuoVar.zze |= 1;
        zzuoVar.zzf = str;
    }

    private final void zzl() {
        zzou zzouVar = this.zzg;
        if (zzouVar.zzc()) {
            return;
        }
        this.zzg = zzon.zzC(zzouVar);
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zze", "zzg", zzum.class, "zzf"});
        }
        if (i2 == 3) {
            return new zzuo();
        }
        zzup zzupVar = null;
        if (i2 == 4) {
            return new zzun(zzupVar);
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
        synchronized (zzuo.class) {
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
