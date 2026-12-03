package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class crd extends nyd {
    private static final crd zzh;
    private int zzb;
    private int zzd;
    private int zze = 1;
    private int zzf;
    private int zzg;

    static {
        crd crdVar = new crd();
        zzh = crdVar;
        nyd.i(crd.class, crdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", imd.E, "zze", brd.b, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new crd();
        }
        if (i2 == 4) {
            return new lpd(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(crd.class);
    }
}
