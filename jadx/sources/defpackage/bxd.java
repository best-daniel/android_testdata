package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bxd extends nyd {
    private static final bxd zzj;
    private int zzb;
    private c1e zzd;
    private String zze = "";
    private String zzf = "";
    private kxd zzg;
    private tyd zzh;
    private tyd zzi;

    static {
        bxd bxdVar = new bxd();
        zzj = bxdVar;
        nyd.i(bxd.class, bxdVar);
    }

    public bxd() {
        mzd mzdVar = mzd.e;
        this.zzh = mzdVar;
        this.zzi = mzdVar;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzj, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001ဉ\u0000\u0002Ȉ\u0003Ȉ\u0004ဉ\u0001\u0005\u001b\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", lxd.class, "zzi", jxd.class});
        }
        if (i2 == 3) {
            return new bxd();
        }
        if (i2 == 4) {
            return new gvd(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(bxd.class);
    }
}
