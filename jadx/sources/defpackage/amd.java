package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class amd extends nyd {
    private static final amd zzh;
    private int zzb;
    private igd zze;
    private dld zzf;
    private byte zzg = 2;
    private String zzd = "";

    static {
        amd amdVar = new amd();
        zzh = amdVar;
        nyd.i(amd.class, amdVar);
    }

    public static zld p() {
        return (zld) zzh.e();
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new nzd(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new amd();
        }
        if (i2 == 4) {
            return new zld(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 == 6) {
            return nyd.g(amd.class);
        }
        this.zzg = nydVar == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final /* synthetic */ void q(dld dldVar) {
        this.zzf = dldVar;
        this.zzb |= 4;
    }
}
