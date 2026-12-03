package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dgd extends nyd {
    private static final dgd zzb;

    static {
        dgd dgdVar = new dgd();
        zzb = dgdVar;
        nyd.i(dgd.class, dgdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new dgd();
        }
        if (i2 == 4) {
            return new lfd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(dgd.class);
    }
}
