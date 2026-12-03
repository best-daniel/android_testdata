package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class asd extends nyd {
    private static final asd zze;
    private int zzb = 0;
    private Object zzd;

    static {
        asd asdVar = new asd();
        zze = asdVar;
        nyd.i(asd.class, asdVar);
    }

    public static zrd p() {
        return (zrd) zze.e();
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zzd", "zzb", vqd.class, psd.class});
        }
        if (i2 == 3) {
            return new asd();
        }
        if (i2 == 4) {
            return new zrd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(asd.class);
    }

    public final /* synthetic */ void q(vqd vqdVar) {
        this.zzd = vqdVar;
        this.zzb = 1;
    }

    public final /* synthetic */ void r(psd psdVar) {
        this.zzd = psdVar;
        this.zzb = 2;
    }
}
