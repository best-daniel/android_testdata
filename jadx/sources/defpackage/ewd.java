package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ewd extends nyd {
    private static final ewd zzn;
    private int zzb;
    private int zzf;
    private boolean zzg;
    private int zzh;
    private int zzl;
    private String zzd = "";
    private String zze = "";
    private ryd zzi = oyd.e;
    private String zzj = "";
    private String zzk = "";
    private String zzm = "";

    static {
        ewd ewdVar = new ewd();
        zzn = ewdVar;
        nyd.i(ewd.class, ewdVar);
    }

    public static cwd p() {
        return (cwd) zzn.e();
    }

    public static ewd q() {
        return zzn;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzn, "\u0000\n\u0000\u0001\u0001\f\n\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004\u0007\u0005Ȉ\u0006Ȉ\t\u0004\nȈ\u000bဌ\u0000\f,", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzj", "zzk", "zzl", "zzm", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ewd();
        }
        if (i2 == 4) {
            return new cwd(zzn);
        }
        if (i2 == 5) {
            return zzn;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(ewd.class);
    }

    public final /* synthetic */ void r(String str) {
        Objects.requireNonNull(str);
        this.zzd = str;
    }

    public final /* synthetic */ void s(String str) {
        Objects.requireNonNull(str);
        this.zze = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        ryd rydVar = this.zzi;
        boolean z = ((pxd) rydVar).a;
        Object obj = rydVar;
        if (!z) {
            oyd oydVarK = nyd.k(rydVar);
            this.zzi = oydVarK;
            obj = oydVarK;
        }
        ((oyd) obj).zzh(1);
    }

    public final /* synthetic */ void u(String str) {
        Objects.requireNonNull(str);
        this.zzj = str;
    }

    public final /* synthetic */ void v(String str) {
        this.zzk = str;
    }

    public final /* synthetic */ void w(int i) {
        this.zzf = i - 2;
    }

    public final /* synthetic */ void x(int i) {
        this.zzh = 0;
        this.zzb |= 1;
    }
}
