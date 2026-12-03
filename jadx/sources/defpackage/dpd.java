package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dpd extends nyd {
    private static final dpd zzj;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private boolean zzh;
    private int zzi;

    static {
        dpd dpdVar = new dpd();
        zzj = dpdVar;
        nyd.i(dpd.class, dpdVar);
    }

    public static cpd p() {
        return (cpd) zzj.e();
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဈ\u0003\u0005ဇ\u0004\u0006င\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new dpd();
        }
        if (i2 == 4) {
            return new cpd(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(dpd.class);
    }

    public final /* synthetic */ void q(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void r(int i) {
        this.zzb |= 2;
        this.zze = i;
    }

    public final /* synthetic */ void s(int i) {
        this.zzb |= 4;
        this.zzf = i;
    }

    public final /* synthetic */ void t(boolean z) {
        this.zzb |= 16;
        this.zzh = z;
    }

    public final /* synthetic */ void u(int i) {
        this.zzb |= 32;
        this.zzi = i;
    }
}
