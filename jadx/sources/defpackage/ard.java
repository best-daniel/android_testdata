package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ard extends nyd {
    private static final ard zzg;
    private int zzb;
    private int zzd = 1;
    private int zze = 1;
    private int zzf;

    static {
        ard ardVar = new ard();
        zzg = ardVar;
        nyd.i(ard.class, ardVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", imd.D, "zze", imd.C, "zzf"});
        }
        if (i2 == 3) {
            return new ard();
        }
        if (i2 == 4) {
            return new lpd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ard.class);
    }
}
