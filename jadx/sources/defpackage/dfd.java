package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dfd extends nyd {
    private static final dfd zzj;
    private int zzb;
    private double zzd;
    private long zze;
    private wxd zzf;
    private wxd zzg;
    private int zzh;
    private long zzi;

    static {
        dfd dfdVar = new dfd();
        zzj = dfdVar;
        nyd.i(dfd.class, dfdVar);
    }

    public dfd() {
        vxd vxdVar = wxd.b;
        this.zzf = vxdVar;
        this.zzg = vxdVar;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001က\u0000\u0002ဂ\u0001\u0003ည\u0002\u0004ည\u0003\u0005᠌\u0004\u0006ဂ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", kad.B, "zzi"});
        }
        if (i2 == 3) {
            return new dfd();
        }
        if (i2 == 4) {
            return new aed(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(dfd.class);
    }
}
