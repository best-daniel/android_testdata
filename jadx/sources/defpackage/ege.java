package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ege extends nyd {
    private static final ege zzg;
    private int zzb;
    private doe zzd;
    private ple zze;
    private tyd zzf = mzd.e;

    static {
        ege egeVar = new ege();
        zzg = egeVar;
        nyd.i(ege.class, egeVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", gme.class});
        }
        if (i2 == 3) {
            return new ege();
        }
        if (i2 == 4) {
            return new hxd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ege.class);
    }
}
