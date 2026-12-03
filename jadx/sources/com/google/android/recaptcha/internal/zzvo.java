package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvo extends zzon implements zzpt {
    private static final zzvo zzb;
    private static volatile zzqa zzd;
    private zzou zze = zzon.zzB();

    static {
        zzvo zzvoVar = new zzvo();
        zzb = zzvoVar;
        zzon.zzI(zzvo.class, zzvoVar);
    }

    private zzvo() {
    }

    public static zzvo zzg(byte[] bArr) {
        return (zzvo) zzon.zzx(zzb, bArr);
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzvu.class});
        }
        if (i2 == 3) {
            return new zzvo();
        }
        zzvv zzvvVar = null;
        if (i2 == 4) {
            return new zzvn(zzvvVar);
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
        synchronized (zzvo.class) {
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

    public final List zzi() {
        return this.zze;
    }
}
