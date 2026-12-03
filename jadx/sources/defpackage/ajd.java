package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ajd extends nyd {
    private static final ajd zzg;
    private int zzb;
    private doe zzd;
    private ogd zze;
    private whd zzf;

    static {
        ajd ajdVar = new ajd();
        zzg = ajdVar;
        nyd.i(ajd.class, ajdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0000", new Object[]{"zzb", "zze", "zzf", "zzd"});
        }
        if (i2 == 3) {
            return new ajd();
        }
        if (i2 == 4) {
            return new ygd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ajd.class);
    }
}
