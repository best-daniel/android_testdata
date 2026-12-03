package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gmd extends nyd {
    private static final gmd zzf;
    private int zzb;
    private int zzd;
    private qnd zze;

    static {
        gmd gmdVar = new gmd();
        zzf = gmdVar;
        nyd.i(gmd.class, gmdVar);
    }

    public static fmd p() {
        return (fmd) zzf.e();
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", zkd.B, "zze"});
        }
        if (i2 == 3) {
            return new gmd();
        }
        if (i2 == 4) {
            return new fmd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(gmd.class);
    }

    public final /* synthetic */ void q(qnd qndVar) {
        this.zze = qndVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void r(int i) {
        this.zzd = i - 1;
        this.zzb |= 1;
    }
}
