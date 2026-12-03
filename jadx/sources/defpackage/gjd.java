package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gjd extends nyd {
    private static final gjd zze;
    private int zzb;
    private int zzd;

    static {
        gjd gjdVar = new gjd();
        zze = gjdVar;
        nyd.i(gjd.class, gjdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new gjd();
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
        return nyd.g(gjd.class);
    }
}
