package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ece extends gpe implements yse {
    private static final ece zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        ece eceVar = new ece();
        zzb = eceVar;
        gpe.g(ece.class, eceVar);
    }

    public static ece m() {
        return zzb;
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new ece();
        }
        if (i2 == 4) {
            return new q7f(10, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String n() {
        return this.zzh;
    }

    public final String o() {
        return this.zze;
    }

    public final String p() {
        return this.zzj;
    }

    public final String q() {
        return this.zzi;
    }

    public final String r() {
        return this.zzg;
    }

    public final String s() {
        return this.zzf;
    }

    public final String t() {
        return this.zzk;
    }
}
