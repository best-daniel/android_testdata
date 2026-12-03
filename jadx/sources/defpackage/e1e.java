package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e1e extends nyd {
    private static final e1e zzn;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private tyd zzk;
    private tyd zzl;
    private String zzm;

    static {
        e1e e1eVar = new e1e();
        zzn = e1eVar;
        nyd.i(e1e.class, e1eVar);
    }

    public e1e() {
        mzd mzdVar = mzd.e;
        this.zzk = mzdVar;
        this.zzl = mzdVar;
        this.zzm = "";
    }

    public static e1e z() {
        return zzn;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzn, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0002\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȚ\nȚ\u000bȈ", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new e1e();
        }
        if (i2 == 4) {
            return new hxd(zzn);
        }
        if (i2 == 5) {
            return zzn;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(e1e.class);
    }

    public final String p() {
        return this.zzd;
    }

    public final String q() {
        return this.zze;
    }

    public final String r() {
        return this.zzf;
    }

    public final String s() {
        return this.zzg;
    }

    public final String t() {
        return this.zzh;
    }

    public final String u() {
        return this.zzi;
    }

    public final String v() {
        return this.zzj;
    }

    public final tyd w() {
        return this.zzk;
    }

    public final tyd x() {
        return this.zzl;
    }

    public final String y() {
        return this.zzm;
    }
}
