package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gtd extends nyd {
    private static final gtd zze;
    private int zzb;
    private tyd zzd = mzd.e;

    static {
        gtd gtdVar = new gtd();
        zze = gtdVar;
        nyd.i(gtd.class, gtdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"zzb", "zzd", ftd.class});
        }
        if (i2 == 3) {
            return new gtd();
        }
        if (i2 == 4) {
            return new trd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(gtd.class);
    }
}
