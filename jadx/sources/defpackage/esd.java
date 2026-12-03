package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class esd extends nyd {
    private static final esd zze;
    private String zzb = "";
    private tyd zzd = mzd.e;

    static {
        esd esdVar = new esd();
        zze = esdVar;
        nyd.i(esd.class, esdVar);
    }

    public static esd r() {
        return zze;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zzd", jsd.class});
        }
        if (i2 == 3) {
            return new esd();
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
        return nyd.g(esd.class);
    }

    public final String p() {
        return this.zzb;
    }

    public final tyd q() {
        return this.zzd;
    }
}
