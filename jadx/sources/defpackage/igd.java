package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class igd extends nyd {
    private static final igd zzg;
    private int zzb;
    private hgd zzd;
    private hgd zze;
    private byte zzf = 2;

    static {
        igd igdVar = new igd();
        zzg = igdVar;
        nyd.i(igd.class, igdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new igd();
        }
        if (i2 == 4) {
            return new lfd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 == 6) {
            return nyd.g(igd.class);
        }
        this.zzf = nydVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
