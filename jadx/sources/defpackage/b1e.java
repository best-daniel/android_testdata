package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b1e extends nyd {
    private static final b1e zze;
    private double zzb;
    private double zzd;

    static {
        b1e b1eVar = new b1e();
        zze = b1eVar;
        nyd.i(b1e.class, b1eVar);
    }

    public static a1e r() {
        return (a1e) zze.e();
    }

    public static b1e s() {
        return zze;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new b1e();
        }
        if (i2 == 4) {
            return new a1e(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(b1e.class);
    }

    public final double p() {
        return this.zzb;
    }

    public final double q() {
        return this.zzd;
    }

    public final /* synthetic */ void t(double d) {
        this.zzb = d;
    }

    public final /* synthetic */ void u(double d) {
        this.zzd = d;
    }
}
