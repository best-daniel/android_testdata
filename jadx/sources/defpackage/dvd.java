package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dvd extends nyd {
    private static final dvd zzk;
    private int zzb;
    private boolean zzd;
    private tyd zze;
    private tyd zzf;
    private int zzg;
    private tyd zzh;
    private uzd zzi;
    private uzd zzj;

    static {
        dvd dvdVar = new dvd();
        zzk = dvdVar;
        nyd.i(dvd.class, dvdVar);
    }

    public dvd() {
        mzd mzdVar = mzd.e;
        this.zze = mzdVar;
        this.zzf = mzdVar;
        this.zzh = mzdVar;
    }

    public static dvd z() {
        return zzk;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzk, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001ဇ\u0000\u0002\u001b\u0003Ț\u0004\f\u0005\u001b\u0006ဉ\u0001\u0007ဉ\u0002", new Object[]{"zzb", "zzd", "zze", avd.class, "zzf", "zzg", "zzh", cvd.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new dvd();
        }
        if (i2 == 4) {
            return new ltd(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(dvd.class);
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final boolean q() {
        return this.zzd;
    }

    public final tyd r() {
        return this.zze;
    }

    public final tyd s() {
        return this.zzf;
    }

    public final bvd t() {
        bvd bvdVar;
        switch (this.zzg) {
            case 0:
                bvdVar = bvd.SECONDARY_HOURS_TYPE_UNSPECIFIED;
                break;
            case 1:
                bvdVar = bvd.DRIVE_THROUGH;
                break;
            case 2:
                bvdVar = bvd.HAPPY_HOUR;
                break;
            case 3:
                bvdVar = bvd.DELIVERY;
                break;
            case 4:
                bvdVar = bvd.TAKEOUT;
                break;
            case 5:
                bvdVar = bvd.KITCHEN;
                break;
            case 6:
                bvdVar = bvd.BREAKFAST;
                break;
            case 7:
                bvdVar = bvd.LUNCH;
                break;
            case 8:
                bvdVar = bvd.DINNER;
                break;
            case 9:
                bvdVar = bvd.BRUNCH;
                break;
            case 10:
                bvdVar = bvd.PICKUP;
                break;
            case 11:
                bvdVar = bvd.ACCESS;
                break;
            case 12:
                bvdVar = bvd.SENIOR_HOURS;
                break;
            case 13:
                bvdVar = bvd.ONLINE_SERVICE_HOURS;
                break;
            default:
                bvdVar = null;
                break;
        }
        return bvdVar == null ? bvd.UNRECOGNIZED : bvdVar;
    }

    public final tyd u() {
        return this.zzh;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final uzd w() {
        uzd uzdVar = this.zzi;
        return uzdVar == null ? uzd.s() : uzdVar;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final uzd y() {
        uzd uzdVar = this.zzj;
        return uzdVar == null ? uzd.s() : uzdVar;
    }
}
