package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fjd extends nyd {
    private static final fjd zze;
    private int zzb = 0;
    private Object zzd;

    static {
        fjd fjdVar = new fjd();
        zze = fjdVar;
        nyd.i(fjd.class, fjdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"zzd", "zzb", egd.class});
        }
        if (i2 == 3) {
            return new fjd();
        }
        if (i2 == 4) {
            return new mid(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(fjd.class);
    }
}
