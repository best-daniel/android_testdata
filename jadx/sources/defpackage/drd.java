package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class drd extends nyd {
    private static final drd zzt;
    private int zzb;
    private int zzd;
    private wqd zze;
    private wqd zzf;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private wqd zzm;
    private xqd zzn;
    private zqd zzo;
    private int zzp;
    private int zzq;
    private yqd zzr;
    private byte zzs = 2;
    private tyd zzg = mzd.e;

    static {
        drd drdVar = new drd();
        zzt = drdVar;
        nyd.i(drd.class, drdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzs);
        }
        if (i2 == 2) {
            return new nzd(zzt, "\u0001\u000f\u0000\u0001\u0002\u0010\u000f\u0000\u0001\u0001\u0002ᔄ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005\u001b\u0006င\u0003\u0007င\u0004\bင\u0005\tင\u0006\nင\u0007\u000bဉ\b\fဉ\t\rဉ\n\u000eင\u000b\u000fင\f\u0010ဉ\r", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", crd.class, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i2 == 3) {
            return new drd();
        }
        if (i2 == 4) {
            return new lpd(zzt);
        }
        if (i2 == 5) {
            return zzt;
        }
        if (i2 == 6) {
            return nyd.g(drd.class);
        }
        this.zzs = nydVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
