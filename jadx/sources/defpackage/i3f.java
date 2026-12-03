package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i3f extends gpe implements yse {
    private static final i3f zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        i3f i3fVar = new i3f();
        zzb = i3fVar;
        gpe.g(i3f.class, i3fVar);
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new i3f();
        }
        if (i2 == 4) {
            return new q7f(25, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
