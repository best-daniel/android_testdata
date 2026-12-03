package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eud extends nyd {
    private static final eud zzi;
    private int zzb;
    private c1e zzd;
    private c1e zze;
    private vvd zzf;
    private tyd zzg = mzd.e;
    private String zzh = "";

    static {
        eud eudVar = new eud();
        zzi = eudVar;
        nyd.i(eud.class, eudVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzi, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0002\u0003ဉ\u0001\u0004\u001b\u0005Ȉ", new Object[]{"zzb", "zzd", "zzf", "zze", "zzg", qsd.class, "zzh"});
        }
        if (i2 == 3) {
            return new eud();
        }
        if (i2 == 4) {
            return new ltd(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(eud.class);
    }
}
