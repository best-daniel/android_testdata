package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fed extends nyd {
    private static final fed zzt;
    private int zzb;
    private ped zze;
    private qed zzf;
    private drd zzg;
    private hfd zzh;
    private qfd zzi;
    private ifd zzj;
    private wed zzk;
    private oed zzl;
    private efd zzm;
    private ffd zzn;
    private bfd zzo;
    private hed zzp;
    private kfd zzq;
    private ved zzr;
    private byte zzs = 2;
    private int zzd = 1;

    static {
        fed fedVar = new fed();
        zzt = fedVar;
        nyd.i(fed.class, fedVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzs);
        }
        if (i2 == 2) {
            return new nzd(zzt, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0001\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000fဉ\u000e", new Object[]{"zzb", "zzd", kad.u, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i2 == 3) {
            return new fed();
        }
        if (i2 == 4) {
            return new aed(zzt);
        }
        if (i2 == 5) {
            return zzt;
        }
        if (i2 == 6) {
            return nyd.g(fed.class);
        }
        this.zzs = nydVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
