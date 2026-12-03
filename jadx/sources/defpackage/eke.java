package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eke extends nyd {
    private static final eke zzf;
    private int zzb;
    private int zzd;
    private tyd zze = mzd.e;

    static {
        eke ekeVar = new eke();
        zzf = ekeVar;
        nyd.i(eke.class, ekeVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", brd.n, "zze", rie.class});
        }
        if (i2 == 3) {
            return new eke();
        }
        if (i2 == 4) {
            return new hxd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(eke.class);
    }
}
