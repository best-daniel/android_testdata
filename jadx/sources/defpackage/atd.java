package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class atd extends nyd {
    private static final atd zzm;
    private int zzb;
    private int zzd;
    private tyd zze;
    private boolean zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private tyd zzl;

    static {
        atd atdVar = new atd();
        zzm = atdVar;
        nyd.i(atd.class, atdVar);
    }

    public atd() {
        mzd mzdVar = mzd.e;
        this.zze = mzdVar;
        this.zzl = mzdVar;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzm, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001\f\u0002\u001b\u0003\u0007\u0004င\u0000\u0005င\u0001\u0006င\u0002\u0007င\u0003\b\f\t\u001b", new Object[]{"zzb", "zzd", "zze", wtd.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", wtd.class});
        }
        if (i2 == 3) {
            return new atd();
        }
        if (i2 == 4) {
            return new trd(zzm);
        }
        if (i2 == 5) {
            return zzm;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(atd.class);
    }
}
