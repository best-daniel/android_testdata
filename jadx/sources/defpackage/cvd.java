package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cvd extends nyd {
    private static final cvd zze;
    private int zzb;
    private z0e zzd;

    static {
        cvd cvdVar = new cvd();
        zze = cvdVar;
        nyd.i(cvd.class, cvdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new cvd();
        }
        if (i2 == 4) {
            return new ltd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(cvd.class);
    }

    public final z0e p() {
        z0e z0eVar = this.zzd;
        return z0eVar == null ? z0e.s() : z0eVar;
    }
}
