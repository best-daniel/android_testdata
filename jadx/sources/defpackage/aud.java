package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aud extends nyd {
    private static final aud zzi;
    private int zzd;
    private int zze;
    private String zzb = "";
    private tyd zzf = mzd.e;
    private String zzg = "";
    private String zzh = "";

    static {
        aud audVar = new aud();
        zzi = audVar;
        nyd.i(aud.class, audVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzi, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u001b\u0005Ȉ\u0006Ȉ", new Object[]{"zzb", "zzd", "zze", "zzf", xrd.class, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new aud();
        }
        if (i2 == 4) {
            return new ltd(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(aud.class);
    }

    public final String p() {
        return this.zzb;
    }

    public final int q() {
        return this.zzd;
    }

    public final int r() {
        return this.zze;
    }

    public final tyd s() {
        return this.zzf;
    }

    public final String t() {
        return this.zzg;
    }

    public final String u() {
        return this.zzh;
    }
}
