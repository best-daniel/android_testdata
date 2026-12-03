package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class htd extends nyd {
    private static final htd zzj;
    private int zzb;
    private int zzd;
    private double zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private uzd zzi;

    static {
        htd htdVar = new htd();
        zzj = htdVar;
        nyd.i(htd.class, htdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzj, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0002\u0000\u0003\u0004\u0004င\u0000\u0005င\u0001\u0006ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new htd();
        }
        if (i2 == 4) {
            return new trd(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(htd.class);
    }

    public final ktd p() {
        ktd ktdVar;
        switch (this.zzd) {
            case 0:
                ktdVar = ktd.EV_CONNECTOR_TYPE_UNSPECIFIED;
                break;
            case 1:
                ktdVar = ktd.EV_CONNECTOR_TYPE_OTHER;
                break;
            case 2:
                ktdVar = ktd.EV_CONNECTOR_TYPE_J1772;
                break;
            case 3:
                ktdVar = ktd.EV_CONNECTOR_TYPE_TYPE_2;
                break;
            case 4:
                ktdVar = ktd.EV_CONNECTOR_TYPE_CHADEMO;
                break;
            case 5:
                ktdVar = ktd.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                break;
            case 6:
                ktdVar = ktd.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                break;
            case 7:
                ktdVar = ktd.EV_CONNECTOR_TYPE_TESLA;
                break;
            case 8:
                ktdVar = ktd.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                break;
            case 9:
                ktdVar = ktd.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                break;
            case 10:
                ktdVar = ktd.EV_CONNECTOR_TYPE_NACS;
                break;
            default:
                ktdVar = null;
                break;
        }
        return ktdVar == null ? ktd.UNRECOGNIZED : ktdVar;
    }

    public final double q() {
        return this.zze;
    }

    public final int r() {
        return this.zzf;
    }

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final int t() {
        return this.zzg;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final int v() {
        return this.zzh;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final uzd x() {
        uzd uzdVar = this.zzi;
        return uzdVar == null ? uzd.s() : uzdVar;
    }
}
