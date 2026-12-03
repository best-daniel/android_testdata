package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hkd extends nyd {
    private static final hkd zzf;
    private int zzb;
    private String zzd = "";
    private int zze;

    static {
        hkd hkdVar = new hkd();
        zzf = hkdVar;
        nyd.i(hkd.class, hkdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", "zze", ojd.t});
        }
        if (i2 == 3) {
            return new hkd();
        }
        if (i2 == 4) {
            return new ujd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(hkd.class);
    }
}
