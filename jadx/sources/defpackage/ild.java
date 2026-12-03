package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ild extends nyd {
    private static final ild zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ild ildVar = new ild();
        zzg = ildVar;
        nyd.i(ild.class, ildVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", zkd.j, "zze", zkd.h, "zzf", zkd.i});
        }
        if (i2 == 3) {
            return new ild();
        }
        if (i2 == 4) {
            return new ujd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ild.class);
    }
}
