package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cgd extends nyd {
    private static final cgd zzf;
    private int zzb;
    private doe zzd;
    private int zze;

    static {
        cgd cgdVar = new cgd();
        zzf = cgdVar;
        nyd.i(cgd.class, cgdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", "zze", vfd.f});
        }
        if (i2 == 3) {
            return new cgd();
        }
        if (i2 == 4) {
            return new lfd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(cgd.class);
    }
}
