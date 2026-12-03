package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gpf extends gpe implements yse {
    private static final gpf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private u7f zzg;
    private byte zzh = 2;

    static {
        gpf gpfVar = new gpf();
        zzb = gpfVar;
        gpe.g(gpf.class, gpfVar);
        u7f u7fVarM = u7f.m();
        yye yyeVar = yye.b;
        if (u7fVarM != null) {
            return;
        }
        oq3.n("Null containingTypeDefaultInstance");
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new gpf();
        }
        if (i2 == 4) {
            return new f5f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = gpeVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
