package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzug extends zzon implements zzpt {
    private static final zzug zzb;
    private static volatile zzqa zzd;
    private int zze;
    private long zzg;
    private int zzh;
    private String zzf = "";
    private zzou zzi = zzon.zzB();
    private zzmn zzj = zzmn.zzb;
    private String zzk = "";
    private String zzl = "";

    static {
        zzug zzugVar = new zzug();
        zzb = zzugVar;
        zzon.zzI(zzug.class, zzugVar);
    }

    private zzug() {
    }

    public static zzug zzi() {
        return zzb;
    }

    public final zzmn zzf() {
        return this.zzj;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0007\u0000\u0001\u0001\b\u0007\u0000\u0001\u0000\u0001ለ\u0000\u0002ဂ\u0001\u0004ဌ\u0002\u0005\u001b\u0006ည\u0003\u0007ለ\u0004\bለ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzui.class, "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new zzug();
        }
        zzuj zzujVar = null;
        if (i2 == 4) {
            return new zzuf(zzujVar);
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
        synchronized (zzug.class) {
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

    public final String zzj() {
        return this.zzf;
    }

    public final List zzk() {
        return this.zzi;
    }
}
