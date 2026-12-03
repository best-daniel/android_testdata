package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gsd extends nyd {
    private static final gsd zzl;
    private int zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private int zzg;
    private int zzh;
    private int zzj;
    private ryd zzi = oyd.e;
    private syd zzk = bzd.e;

    static {
        gsd gsdVar = new gsd();
        zzl = gsdVar;
        nyd.i(gsd.class, gsdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            imd imdVar = imd.n;
            brd brdVar = brd.g;
            return new nzd(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005င\u0004\u0006ࠞ\u0007᠌\u0005\b%", new Object[]{"zzb", "zzd", imdVar, "zze", "zzf", "zzg", "zzh", "zzi", brdVar, "zzj", brdVar, "zzk"});
        }
        if (i2 == 3) {
            return new gsd();
        }
        if (i2 == 4) {
            return new lpd(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(gsd.class);
    }
}
