package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fwd extends nyd {
    private static final fwd zze;
    private tyd zzb = mzd.e;
    private String zzd = "";

    static {
        fwd fwdVar = new fwd();
        zze = fwdVar;
        nyd.i(fwd.class, fwdVar);
    }

    public static fwd q() {
        return zze;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002Ȉ", new Object[]{"zzb", ztd.class, "zzd"});
        }
        if (i2 == 3) {
            return new fwd();
        }
        if (i2 == 4) {
            return new gvd(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(fwd.class);
    }

    public final List p() {
        return this.zzb;
    }
}
