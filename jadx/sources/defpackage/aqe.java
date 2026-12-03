package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aqe extends nyd {
    private static final aqe zzg;
    private int zzb;
    private tyd zzd = mzd.e;
    private float zze;
    private float zzf;

    static {
        aqe aqeVar = new aqe();
        zzg = aqeVar;
        nyd.i(aqe.class, aqeVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ခ\u0000\u0003ခ\u0001", new Object[]{"zzb", "zzd", zqe.class, "zze", "zzf"});
        }
        if (i2 == 3) {
            return new aqe();
        }
        if (i2 == 4) {
            return new yke(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(aqe.class);
    }
}
