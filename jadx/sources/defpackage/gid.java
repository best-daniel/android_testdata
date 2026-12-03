package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gid extends nyd {
    private static final gid zzm;
    private int zzb;
    private float zzd;
    private float zze;
    private float zzf;
    private int zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    static {
        gid gidVar = new gid();
        zzm = gidVar;
        nyd.i(gid.class, gidVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004င\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new gid();
        }
        if (i2 == 4) {
            return new ygd(zzm);
        }
        if (i2 == 5) {
            return zzm;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(gid.class);
    }
}
