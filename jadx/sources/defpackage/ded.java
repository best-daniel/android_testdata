package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ded extends nyd {
    private static final ded zzg;
    private int zzb;
    private int zzd;
    private long zze;
    private long zzf;

    static {
        ded dedVar = new ded();
        zzg = dedVar;
        nyd.i(ded.class, dedVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဃ\u0001\u0003ဃ\u0002", new Object[]{"zzb", "zzd", kad.r, "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ded();
        }
        if (i2 == 4) {
            return new aed(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ded.class);
    }
}
