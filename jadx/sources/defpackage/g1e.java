package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g1e extends nyd {
    private static final g1e zze;
    private String zzb = "";
    private String zzd = "";

    static {
        g1e g1eVar = new g1e();
        zze = g1eVar;
        nyd.i(g1e.class, g1eVar);
    }

    public static g1e q() {
        return zze;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new g1e();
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
        return nyd.g(g1e.class);
    }

    public final String p() {
        return this.zzb;
    }
}
