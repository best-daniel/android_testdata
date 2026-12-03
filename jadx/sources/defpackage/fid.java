package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fid extends nyd {
    private static final fid zze;
    private int zzb;
    private int zzd;

    static {
        fid fidVar = new fid();
        zze = fidVar;
        nyd.i(fid.class, fidVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", vfd.s});
        }
        if (i2 == 3) {
            return new fid();
        }
        if (i2 == 4) {
            return new ygd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(fid.class);
    }
}
