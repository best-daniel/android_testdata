package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dud extends nyd {
    private static final dud zzg;
    private String zzb = "";
    private String zzd = "";
    private tyd zze = mzd.e;
    private String zzf = "";

    static {
        dud dudVar = new dud();
        zzg = dudVar;
        nyd.i(dud.class, dudVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzg, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ȉ", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new dud();
        }
        if (i2 == 4) {
            return new ltd(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(dud.class);
    }

    public final String p() {
        return this.zzb;
    }

    public final String q() {
        return this.zzd;
    }

    public final tyd r() {
        return this.zze;
    }
}
