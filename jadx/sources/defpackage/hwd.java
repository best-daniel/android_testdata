package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hwd extends nyd {
    private static final hwd zzd;
    private syd zzb = bzd.e;

    static {
        hwd hwdVar = new hwd();
        zzd = hwdVar;
        nyd.i(hwd.class, hwdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzd, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001&", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new hwd();
        }
        if (i2 == 4) {
            return new gvd(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(hwd.class);
    }
}
