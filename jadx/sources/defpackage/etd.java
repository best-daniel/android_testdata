package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class etd extends nyd {
    private static final etd zzh;
    private Object zzd;
    private int zzb = 0;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        etd etdVar = new etd();
        zzh = etdVar;
        nyd.i(etd.class, etdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzh, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"zzd", "zzb", dtd.class, ctd.class, "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new etd();
        }
        if (i2 == 4) {
            return new trd(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(etd.class);
    }
}
