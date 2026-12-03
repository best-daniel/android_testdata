package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvq extends zzon implements zzpt {
    private static final zzvq zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";
    private zzos zzg = zzon.zzy();
    private zzot zzh = zzon.zzA();
    private zzva zzi;

    static {
        zzvq zzvqVar = new zzvq();
        zzb = zzvqVar;
        zzon.zzI(zzvq.class, zzvqVar);
    }

    private zzvq() {
    }

    public static zzvq zzi(byte[] bArr) {
        return (zzvq) zzon.zzx(zzb, bArr);
    }

    public final zzva zzf() {
        zzva zzvaVar = this.zzi;
        return zzvaVar == null ? zzva.zzg() : zzvaVar;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001Ȉ\u0002'\u0003%\u0004ဉ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzvq();
        }
        zzvv zzvvVar = null;
        if (i2 == 4) {
            return new zzvp(zzvvVar);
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
        synchronized (zzvq.class) {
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
        return this.zzh;
    }
}
