package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hid extends nyd {
    private static final hid zzg;
    private int zzb;
    private int zze;
    private String zzd = "";
    private tyd zzf = mzd.e;

    static {
        hid hidVar = new hid();
        zzg = hidVar;
        nyd.i(hid.class, hidVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", gid.class});
        }
        if (i2 == 3) {
            return new hid();
        }
        if (i2 == 4) {
            return new ygd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(hid.class);
    }
}
