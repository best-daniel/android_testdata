package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dld extends nyd {
    private static final dld zzk;
    private int zzb;
    private int zzd;
    private tyd zze;
    private String zzf;
    private String zzg;
    private boolean zzh;
    private tyd zzi;
    private int zzj;

    static {
        dld dldVar = new dld();
        zzk = dldVar;
        nyd.i(dld.class, dldVar);
    }

    public dld() {
        mzd mzdVar = mzd.e;
        this.zze = mzdVar;
        this.zzf = "";
        this.zzg = "";
        this.zzi = mzdVar;
    }

    public static cld p() {
        return (cld) zzk.e();
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006\u001a\u0007င\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new dld();
        }
        if (i2 == 4) {
            return new cld(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(dld.class);
    }

    public final void q(String str) {
        Objects.requireNonNull(str);
        tyd tydVarZzg = this.zze;
        if (!((pxd) tydVarZzg).a) {
            int size = tydVarZzg.size();
            tydVarZzg = tydVarZzg.zzg(size + size);
            this.zze = tydVarZzg;
        }
        tydVarZzg.add(str);
    }

    public final /* synthetic */ void r(int i) {
        this.zzb |= 16;
        this.zzj = i;
    }
}
