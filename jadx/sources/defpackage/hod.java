package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hod extends nyd {
    private static final hod zzf;
    private int zzb;
    private double zzd;
    private ryd zze = oyd.e;

    static {
        hod hodVar = new hod();
        zzf = hodVar;
        nyd.i(hod.class, hodVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001က\u0000\u0002ࠬ", new Object[]{"zzb", "zzd", "zze", ojd.u});
        }
        if (i2 == 3) {
            return new hod();
        }
        if (i2 == 4) {
            return new omd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(hod.class);
    }
}
