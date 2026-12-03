package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gme extends nyd {
    private static final gme zzg;
    private int zzb;
    private int zzd = 0;
    private Object zze;
    private q9e zzf;

    static {
        gme gmeVar = new gme();
        zzg = gmeVar;
        nyd.i(gme.class, gmeVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", "zzb", "zzf", wle.class, dme.class});
        }
        if (i2 == 3) {
            return new gme();
        }
        if (i2 == 4) {
            return new yke(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(gme.class);
    }
}
