package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class did extends nyd {
    private static final did zzf;
    private int zzb;
    private int zzd;
    private float zze;

    static {
        did didVar = new did();
        zzf = didVar;
        nyd.i(did.class, didVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0001\u0002\u0000\u0001\u0010\u0011\u0002\u0000\u0000\u0000\u0010᠌\u0000\u0011ခ\u0001", new Object[]{"zzb", "zzd", kad.t, "zze"});
        }
        if (i2 == 3) {
            return new did();
        }
        if (i2 == 4) {
            return new ygd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(did.class);
    }
}
