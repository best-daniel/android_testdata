package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bed extends nyd {
    private static final bed zzg;
    private int zzb;
    private long zzd;
    private int zze;
    private int zzf;

    static {
        bed bedVar = new bed();
        zzg = bedVar;
        nyd.i(bed.class, bedVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", kad.p, "zzf"});
        }
        if (i2 == 3) {
            return new bed();
        }
        if (i2 == 4) {
            return new aed(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(bed.class);
    }
}
