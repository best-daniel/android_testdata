package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hvd extends nyd {
    private static final hvd zze;
    private String zzb = "";
    private String zzd = "";

    static {
        hvd hvdVar = new hvd();
        zze = hvdVar;
        nyd.i(hvd.class, hvdVar);
    }

    public static hvd r() {
        return zze;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new hvd();
        }
        if (i2 == 4) {
            return new gvd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(hvd.class);
    }

    public final String p() {
        return this.zzb;
    }

    public final String q() {
        return this.zzd;
    }
}
