package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ihd extends nyd {
    private static final ihd zzl;
    private int zzb;
    private int zzd;
    private long zze;
    private xgd zzf;
    private long zzg;
    private int zzh;
    private ryd zzi;
    private ryd zzj;
    private int zzk;

    static {
        ihd ihdVar = new ihd();
        zzl = ihdVar;
        nyd.i(ihd.class, ihdVar);
    }

    public ihd() {
        oyd oydVar = oyd.e;
        this.zzi = oydVar;
        this.zzj = oydVar;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001᠌\u0000\u0002စ\u0001\u0003ဉ\u0002\u0004ဂ\u0003\u0005င\u0004\u0006\u0016\u0007\u0016\bင\u0005", new Object[]{"zzb", "zzd", vfd.m, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new ihd();
        }
        if (i2 == 4) {
            return new ygd(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ihd.class);
    }
}
