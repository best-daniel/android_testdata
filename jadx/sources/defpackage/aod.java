package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aod extends nyd {
    private static final aod zzg;
    private int zzb;
    private int zzd;
    private long zze;
    private int zzf;

    static {
        aod aodVar = new aod();
        zzg = aodVar;
        nyd.i(aod.class, aodVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\b\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\b᠌\u0002", new Object[]{"zzb", "zzd", imd.o, "zze", "zzf", ojd.q});
        }
        if (i2 == 3) {
            return new aod();
        }
        if (i2 == 4) {
            return new omd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(aod.class);
    }
}
