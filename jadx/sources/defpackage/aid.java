package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aid extends nyd {
    private static final aid zzn;
    private int zzb;
    private long zzd;
    private long zze;
    private tyd zzf;
    private tyd zzg;
    private tyd zzh;
    private tyd zzi;
    private eid zzj;
    private eid zzk;
    private eid zzl;
    private eid zzm;

    static {
        aid aidVar = new aid();
        zzn = aidVar;
        nyd.i(aid.class, aidVar);
    }

    public aid() {
        mzd mzdVar = mzd.e;
        this.zzf = mzdVar;
        this.zzg = mzdVar;
        this.zzh = mzdVar;
        this.zzi = mzdVar;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzn, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဉ\u0002\bဉ\u0003\tဉ\u0004\nဉ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", bid.class, "zzg", bid.class, "zzh", bid.class, "zzi", bid.class, "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new aid();
        }
        if (i2 == 4) {
            return new ygd(zzn);
        }
        if (i2 == 5) {
            return zzn;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(aid.class);
    }
}
