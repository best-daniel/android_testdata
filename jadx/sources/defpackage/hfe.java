package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hfe extends gpe implements yse {
    private static final hfe zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        hfe hfeVar = new hfe();
        zzb = hfeVar;
        gpe.g(hfe.class, hfeVar);
    }

    public static hfe m() {
        return zzb;
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zbd.f, "zzf"});
        }
        if (i2 == 3) {
            return new hfe();
        }
        if (i2 == 4) {
            return new q7f(11, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String n() {
        return this.zzf;
    }

    public final int o() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
