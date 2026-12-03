package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class egd extends nyd {
    private static final egd zze;
    private int zzb = 0;
    private Object zzd;

    static {
        egd egdVar = new egd();
        zze = egdVar;
        nyd.i(egd.class, egdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zzd", "zzb", ggd.class, dgd.class, fgd.class});
        }
        if (i2 == 3) {
            return new egd();
        }
        if (i2 == 4) {
            return new lfd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(egd.class);
    }
}
