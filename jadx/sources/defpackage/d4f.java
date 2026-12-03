package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d4f extends gpe implements yse {
    private static final d4f zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private eme zzh = eme.b;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        d4f d4fVar = new d4f();
        zzb = d4fVar;
        gpe.g(d4f.class, d4fVar);
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            zbd zbdVar = zbd.v;
            zbd zbdVar2 = zbd.w;
            return new cue(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", zbdVar, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zbdVar2, "zzn", zbdVar2, "zzo"});
        }
        if (i2 == 3) {
            return new d4f();
        }
        if (i2 == 4) {
            return new q7f(27, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
