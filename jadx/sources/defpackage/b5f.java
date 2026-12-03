package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b5f extends gpe implements yse {
    private static final b5f zzb;
    private int zzd;
    private ype zzf;
    private int zzg;
    private gpf zzh;
    private wif zzi;
    private u7f zzj;
    private int zzk;
    private ype zzl;
    private byte zzm = 2;
    private int zze = 17;

    static {
        b5f b5fVar = new b5f();
        zzb = b5fVar;
        gpe.g(b5f.class, b5fVar);
    }

    public b5f() {
        xte xteVar = xte.d;
        this.zzf = xteVar;
        this.zzl = xteVar;
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", zbd.m, "zzf", pcd.class, "zzg", "zzh", "zzi", "zzk", "zzl", jed.class, "zzj"});
        }
        if (i2 == 3) {
            return new b5f();
        }
        if (i2 == 4) {
            return new q7f(13, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = gpeVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
