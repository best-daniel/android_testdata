package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ebf extends zwe {
    private static final ebf zzb;
    private int zzd;
    private int zzf;
    private rxe zze = o1f.e;
    private String zzg = "";

    static {
        ebf ebfVar = new ebf();
        zzb = ebfVar;
        zwe.f(ebf.class, ebfVar);
    }

    @Override // defpackage.zwe
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new b2f(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ebf();
        }
        if (i2 == 4) {
            return new roe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
