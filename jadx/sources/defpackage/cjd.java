package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cjd extends nyd {
    private static final cjd zzg;
    private int zzb;
    private int zzd;
    private long zze;
    private long zzf;

    static {
        cjd cjdVar = new cjd();
        zzg = cjdVar;
        nyd.i(cjd.class, cjdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zzd", vfd.r, "zze", "zzf"});
        }
        if (i2 == 3) {
            return new cjd();
        }
        if (i2 == 4) {
            return new mid(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(cjd.class);
    }
}
