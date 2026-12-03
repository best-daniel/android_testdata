package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class byd extends nyd {
    private static final byd zze;
    private long zzb;
    private int zzd;

    static {
        byd bydVar = new byd();
        zze = bydVar;
        nyd.i(byd.class, bydVar);
    }

    public static byd r() {
        return zze;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new byd();
        }
        if (i2 == 4) {
            return new hxd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(byd.class);
    }

    public final long p() {
        return this.zzb;
    }

    public final int q() {
        return this.zzd;
    }
}
