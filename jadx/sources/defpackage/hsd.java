package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hsd extends nyd {
    private static final hsd zzj;
    private int zzb;
    private esd zzf;
    private ksd zzg;
    private int zzi;
    private String zzd = "";
    private String zze = "";
    private tyd zzh = mzd.e;

    static {
        hsd hsdVar = new hsd();
        zzj = hsdVar;
        nyd.i(hsd.class, hsdVar);
    }

    public static hsd u() {
        return zzj;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzj, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ț\u0006\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new hsd();
        }
        if (i2 == 4) {
            return new trd(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(hsd.class);
    }

    public final String p() {
        return this.zze;
    }

    public final esd q() {
        esd esdVar = this.zzf;
        return esdVar == null ? esd.r() : esdVar;
    }

    public final ksd r() {
        ksd ksdVar = this.zzg;
        return ksdVar == null ? ksd.r() : ksdVar;
    }

    public final tyd s() {
        return this.zzh;
    }

    public final int t() {
        return this.zzi;
    }
}
