package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvm extends zzon implements zzpt {
    private static final zzvm zzb;
    private static volatile zzqa zzd;
    private int zze = 0;
    private Object zzf;

    static {
        zzvm zzvmVar = new zzvm();
        zzb = zzvmVar;
        zzon.zzI(zzvm.class, zzvmVar);
    }

    private zzvm() {
    }

    public static /* synthetic */ void zzM(zzvm zzvmVar, zztc zztcVar) {
        zztcVar.getClass();
        zzvmVar.zzf = zztcVar;
        zzvmVar.zze = 2;
    }

    public static zzvl zzi() {
        return (zzvl) zzb.zzq();
    }

    public static zzvm zzk(byte[] bArr) {
        return (zzvm) zzon.zzx(zzb, bArr);
    }

    public static /* synthetic */ void zzl(zzvm zzvmVar, zzsn zzsnVar) {
        zzsnVar.getClass();
        zzvmVar.zzf = zzsnVar;
        zzvmVar.zze = 1;
    }

    public final int zzN() {
        int i = this.zze;
        if (i == 0) {
            return 3;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public final zzsn zzf() {
        return this.zze == 1 ? (zzsn) this.zzf : zzsn.zzk();
    }

    public final zztc zzg() {
        return this.zze == 2 ? (zztc) this.zzf : zztc.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zzf", "zze", zzsn.class, zztc.class});
        }
        if (i2 == 3) {
            return new zzvm();
        }
        zzvv zzvvVar = null;
        if (i2 == 4) {
            return new zzvl(zzvvVar);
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
        synchronized (zzvm.class) {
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
