package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzux extends zzon implements zzpt {
    private static final zzux zzb;
    private static volatile zzqa zzd;
    private zzou zze = zzon.zzB();
    private int zzf;

    static {
        zzux zzuxVar = new zzux();
        zzb = zzuxVar;
        zzon.zzI(zzux.class, zzuxVar);
    }

    private zzux() {
    }

    public static zzuu zzf() {
        return (zzuu) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzux zzuxVar, Iterable iterable) {
        zzuxVar.zzl();
        zzlx.zzc(iterable, zzuxVar.zze);
    }

    public static /* synthetic */ void zzj(zzux zzuxVar, zzuw zzuwVar) {
        zzuwVar.getClass();
        zzuxVar.zzl();
        zzuxVar.zze.add(zzuwVar);
    }

    private final void zzl() {
        zzou zzouVar = this.zze;
        if (zzouVar.zzc()) {
            return;
        }
        this.zze = zzon.zzC(zzouVar);
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u000b", new Object[]{"zze", zzuw.class, "zzf"});
        }
        if (i2 == 3) {
            return new zzux();
        }
        zzuy zzuyVar = null;
        if (i2 == 4) {
            return new zzuu(zzuyVar);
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
        synchronized (zzux.class) {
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
