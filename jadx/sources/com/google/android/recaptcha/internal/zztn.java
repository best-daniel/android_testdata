package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zztn extends zzon implements zzpt {
    private static final zztn zzb;
    private static volatile zzqa zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private zzot zzl = zzon.zzA();
    private zzmn zzm = zzmn.zzb;
    private zztp zzn;
    private zztl zzo;
    private zztt zzp;

    static {
        zztn zztnVar = new zztn();
        zzb = zztnVar;
        zzon.zzI(zztn.class, zztnVar);
    }

    private zztn() {
    }

    public static zztn zzj() {
        return zzb;
    }

    public final String zzM() {
        return this.zzi;
    }

    public final String zzN() {
        return this.zzh;
    }

    public final String zzO() {
        return this.zzj;
    }

    public final String zzP() {
        return this.zzk;
    }

    public final List zzQ() {
        return this.zzl;
    }

    public final boolean zzR() {
        return (this.zze & 256) != 0;
    }

    public final boolean zzS() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzT() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzU() {
        return (this.zze & 128) != 0;
    }

    public final boolean zzV() {
        return (this.zze & 64) != 0;
    }

    public final zzmn zzf() {
        return this.zzm;
    }

    public final zztl zzg() {
        zztl zztlVar = this.zzo;
        return zztlVar == null ? zztl.zzi() : zztlVar;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u000b\u0000\u0001\u0001\r\u000b\u0000\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007%\bည\u0006\u000bဉ\u0007\fဉ\b\rဉ\t", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new zztn();
        }
        zzuc zzucVar = null;
        if (i2 == 4) {
            return new zztm(zzucVar);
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
        synchronized (zztn.class) {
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

    public final zztp zzk() {
        zztp zztpVar = this.zzn;
        return zztpVar == null ? zztp.zzk() : zztpVar;
    }

    public final String zzl() {
        return this.zzg;
    }
}
