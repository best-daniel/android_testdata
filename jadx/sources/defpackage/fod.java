package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fod extends nyd {
    private static final fod zze;
    private tyd zzb;
    private tyd zzd;

    static {
        fod fodVar = new fod();
        zze = fodVar;
        nyd.i(fod.class, fodVar);
    }

    public fod() {
        mzd mzdVar = mzd.e;
        this.zzb = mzdVar;
        this.zzd = mzdVar;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001b", new Object[]{"zzb", "zzd", hkd.class});
        }
        if (i2 == 3) {
            return new fod();
        }
        if (i2 == 4) {
            return new omd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(fod.class);
    }
}
