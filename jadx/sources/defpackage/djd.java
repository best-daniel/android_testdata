package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class djd extends nyd {
    private static final djd zzg;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private int zzf;

    static {
        djd djdVar = new djd();
        zzg = djdVar;
        nyd.i(djd.class, djdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", "zze", "zzf", vfd.u});
        }
        if (i2 == 3) {
            return new djd();
        }
        if (i2 == 4) {
            return new mid(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(djd.class);
    }
}
