package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d1e extends nyd {
    private static final d1e zzf;
    private String zzb = "";
    private long zzd;
    private int zze;

    static {
        d1e d1eVar = new d1e();
        zzf = d1eVar;
        nyd.i(d1e.class, d1eVar);
    }

    public static d1e s() {
        return zzf;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0004", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new d1e();
        }
        if (i2 == 4) {
            return new hxd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(d1e.class);
    }

    public final String p() {
        return this.zzb;
    }

    public final long q() {
        return this.zzd;
    }

    public final int r() {
        return this.zze;
    }
}
