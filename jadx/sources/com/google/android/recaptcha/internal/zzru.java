package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzru extends zzon implements zzpt {
    private static final zzru zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private zzos zzk = zzon.zzy();

    static {
        zzru zzruVar = new zzru();
        zzb = zzruVar;
        zzon.zzI(zzru.class, zzruVar);
    }

    private zzru() {
    }

    public static /* synthetic */ void zzM(zzru zzruVar, String str) {
        str.getClass();
        zzruVar.zzf = str;
    }

    public static /* synthetic */ void zzN(zzru zzruVar, String str) {
        str.getClass();
        zzruVar.zzi = str;
    }

    public static zzrr zzf() {
        return (zzrr) zzb.zzq();
    }

    public static /* synthetic */ void zzi(zzru zzruVar, Iterable iterable) {
        zzos zzosVar = zzruVar.zzk;
        if (!zzosVar.zzc()) {
            zzruVar.zzk = zzon.zzz(zzosVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzruVar.zzk.zzh(((zzrs) it.next()).zza());
        }
    }

    public static /* synthetic */ void zzk(zzru zzruVar, String str) {
        str.getClass();
        zzruVar.zzj = str;
    }

    public static /* synthetic */ void zzl(zzru zzruVar, String str) {
        str.getClass();
        zzruVar.zzh = str;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007,", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new zzru();
        }
        zzrt zzrtVar = null;
        if (i2 == 4) {
            return new zzrr(zzrtVar);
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
        synchronized (zzru.class) {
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
