package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aef extends gpe implements yse {
    private static final aef zzb;
    private int zzd;
    private ype zze = xte.d;
    private String zzf = "";

    static {
        aef aefVar = new aef();
        zzb = aefVar;
        gpe.g(aef.class, aefVar);
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new aef();
        }
        if (i2 == 4) {
            return new f5f(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
