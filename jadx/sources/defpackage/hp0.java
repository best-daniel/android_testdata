package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hp0 extends gpe implements yse {
    private static final hp0 zzb;
    private int zzd;
    private v1f zze;
    private oad zzf;
    private zjf zzg;

    static {
        hp0 hp0Var = new hp0();
        zzb = hp0Var;
        gpe.g(hp0.class, hp0Var);
    }

    public static m8f m() {
        return (m8f) zzb.c();
    }

    public static /* synthetic */ void n(hp0 hp0Var, v1f v1fVar) {
        hp0Var.zze = v1fVar;
        hp0Var.zzd |= 1;
    }

    public static /* synthetic */ void o(hp0 hp0Var, oad oadVar) {
        hp0Var.zzf = oadVar;
        hp0Var.zzd |= 2;
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new hp0();
        }
        if (i2 == 4) {
            return new m8f(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
