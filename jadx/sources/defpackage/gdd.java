package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gdd extends nyd {
    private static final gdd zzf;
    private int zzb;
    private tyd zzd = mzd.e;
    private int zze;

    static {
        gdd gddVar = new gdd();
        zzf = gddVar;
        nyd.i(gdd.class, gddVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဋ\u0000", new Object[]{"zzb", "zzd", cdd.class, "zze"});
        }
        if (i2 == 3) {
            return new gdd();
        }
        if (i2 == 4) {
            return new x0e(17, zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(gdd.class);
    }
}
