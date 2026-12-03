package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzsq extends zzon implements zzpt {
    private static final zzsq zzb;
    private static volatile zzqa zzd;
    private int zze;
    private zzou zzf = zzon.zzB();
    private zzou zzg = zzon.zzB();
    private zzrx zzh;

    static {
        zzsq zzsqVar = new zzsq();
        zzb = zzsqVar;
        zzon.zzI(zzsq.class, zzsqVar);
    }

    private zzsq() {
    }

    public static /* synthetic */ void zzM(zzsq zzsqVar, zzsn zzsnVar) {
        zzsnVar.getClass();
        zzou zzouVar = zzsqVar.zzf;
        if (!zzouVar.zzc()) {
            zzsqVar.zzf = zzon.zzC(zzouVar);
        }
        zzsqVar.zzf.add(zzsnVar);
    }

    public static /* synthetic */ void zzN(zzsq zzsqVar, zztc zztcVar) {
        zztcVar.getClass();
        zzou zzouVar = zzsqVar.zzg;
        if (!zzouVar.zzc()) {
            zzsqVar.zzg = zzon.zzC(zzouVar);
        }
        zzsqVar.zzg.add(zztcVar);
    }

    public static zzso zzi() {
        return (zzso) zzb.zzq();
    }

    public static zzsq zzk(byte[] bArr) {
        return (zzsq) zzon.zzx(zzb, bArr);
    }

    public final int zzf() {
        return this.zzf.size();
    }

    public final int zzg() {
        return this.zzg.size();
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zze", "zzf", zzsn.class, "zzg", zztc.class, "zzh"});
        }
        if (i2 == 3) {
            return new zzsq();
        }
        zzsp zzspVar = null;
        if (i2 == 4) {
            return new zzso(zzspVar);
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
        synchronized (zzsq.class) {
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

    public final List zzl() {
        return this.zzf;
    }
}
