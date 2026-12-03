package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class awd extends nyd {
    private static final awd zzf;
    private int zzb;
    private byd zzd;
    private int zze;

    static {
        awd awdVar = new awd();
        zzf = awdVar;
        nyd.i(awd.class, awdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new awd();
        }
        if (i2 == 4) {
            return new gvd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(awd.class);
    }

    public final byd p() {
        byd bydVar = this.zzd;
        return bydVar == null ? byd.r() : bydVar;
    }

    public final int q() {
        return this.zze;
    }
}
