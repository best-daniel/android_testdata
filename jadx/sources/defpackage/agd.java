package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class agd extends nyd {
    private static final agd zzi;
    private int zzb;
    private doe zzd;
    private zfd zze;
    private tyd zzf = mzd.e;
    private int zzg;
    private int zzh;

    static {
        agd agdVar = new agd();
        zzi = agdVar;
        nyd.i(agd.class, agdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0001\u0002\u001b\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0000", new Object[]{"zzb", "zze", "zzf", sfd.class, "zzg", vfd.d, "zzh", vfd.c, "zzd"});
        }
        if (i2 == 3) {
            return new agd();
        }
        if (i2 == 4) {
            return new lfd(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(agd.class);
    }
}
