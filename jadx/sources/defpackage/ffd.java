package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ffd extends nyd {
    private static final ffd zzd;
    private tyd zzb = mzd.e;

    static {
        ffd ffdVar = new ffd();
        zzd = ffdVar;
        nyd.i(ffd.class, ffdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", gfd.class});
        }
        if (i2 == 3) {
            return new ffd();
        }
        if (i2 == 4) {
            return new aed(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ffd.class);
    }
}
