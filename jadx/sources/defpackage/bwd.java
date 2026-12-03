package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bwd extends nyd {
    private static final bwd zze;
    private tyd zzb = mzd.e;
    private String zzd = "";

    static {
        bwd bwdVar = new bwd();
        zze = bwdVar;
        nyd.i(bwd.class, bwdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002Ȉ", new Object[]{"zzb", awd.class, "zzd"});
        }
        if (i2 == 3) {
            return new bwd();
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
        return nyd.g(bwd.class);
    }

    public final List p() {
        return this.zzb;
    }

    public final String q() {
        return this.zzd;
    }
}
