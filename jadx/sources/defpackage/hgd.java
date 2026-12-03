package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hgd extends nyd {
    private static final hgd zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private byte zzf = 2;

    static {
        hgd hgdVar = new hgd();
        zzg = hgdVar;
        nyd.i(hgd.class, hgdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return new nzd(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔆ\u0000\u0002ᔆ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new hgd();
        }
        if (i2 == 4) {
            return new lfd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 == 6) {
            return nyd.g(hgd.class);
        }
        this.zzf = nydVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
