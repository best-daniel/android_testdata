package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g0e extends nyd {
    private static final g0e zzj;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private int zzg;
    private tyd zzh;
    private tyd zzi;

    static {
        g0e g0eVar = new g0e();
        zzj = g0eVar;
        nyd.i(g0e.class, g0eVar);
    }

    public g0e() {
        mzd mzdVar = mzd.e;
        this.zzh = mzdVar;
        this.zzi = mzdVar;
    }

    public static e0e p() {
        return (e0e) zzj.e();
    }

    public static g0e q() {
        return zzj;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzj, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0002\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\f\u0006Ț\u0007Ț", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new g0e();
        }
        if (i2 == 4) {
            return new e0e(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(g0e.class);
    }

    public final /* synthetic */ void r(f0e f0eVar) {
        this.zzb = f0eVar.zza();
    }

    public final /* synthetic */ void s(String str) {
        Objects.requireNonNull(str);
        this.zzd = str;
    }

    public final /* synthetic */ void t(String str) {
        Objects.requireNonNull(str);
        this.zzf = str;
    }

    public final /* synthetic */ void u(int i) {
        this.zzg = 2;
    }
}
