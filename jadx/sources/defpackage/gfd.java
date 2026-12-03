package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gfd extends nyd {
    private static final gfd zzk;
    private int zzb;
    private long zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private dzd zzj = dzd.b;
    private wxd zze = wxd.b;

    static {
        gfd gfdVar = new gfd();
        zzk = gfdVar;
        nyd.i(gfd.class, gfdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            brd brdVar = brd.l;
            b0e b0eVar = b0e.c;
            return new nzd(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0001\u0000\u0000\u0001ဂ\u0000\u0002ည\u0001\u0003᠌\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u00072", new Object[]{"zzb", "zzd", "zze", "zzf", brdVar, "zzg", "zzh", "zzi", "zzj", new czd(b0eVar, b0eVar)});
        }
        if (i2 == 3) {
            return new gfd();
        }
        if (i2 == 4) {
            return new aed(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(gfd.class);
    }
}
