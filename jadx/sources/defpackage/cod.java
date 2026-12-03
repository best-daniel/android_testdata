package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cod extends nyd {
    private static final cod zzC;
    private qod zzA;
    private int zzb;
    private int zzd;
    private dld zzg;
    private nod zzh;
    private lnd zzi;
    private yld zzj;
    private smd zzk;
    private amd zzl;
    private qmd zzm;
    private rod zzn;
    private rod zzo;
    private mnd zzp;
    private lmd zzq;
    private dod zzr;
    private eod zzs;
    private und zzt;
    private ond zzu;
    private fod zzv;
    private iod zzw;
    private mod zzx;
    private smd zzy;
    private kod zzz;
    private byte zzB = 2;
    private String zze = "";
    private String zzf = "";

    static {
        cod codVar = new cod();
        zzC = codVar;
        nyd.i(cod.class, codVar);
    }

    public static bod p() {
        return (bod) zzC.e();
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzB);
        }
        if (i2 == 2) {
            return new nzd(zzC, "\u0001\u0018\u0000\u0001\u0001\u0018\u0018\u0000\u0000\u0004\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003\u0005ᐉ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bဉ\u0007\tᐉ\b\nဉ\t\u000bဉ\u000b\fဉ\n\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဉ\u0010\u0012ဉ\u0011\u0013ဉ\u0012\u0014ဉ\u0013\u0015ဉ\u0014\u0016ဉ\u0015\u0017ဉ\u0016\u0018ဉ\u0017", new Object[]{"zzb", "zzd", imd.p, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzo", "zzn", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA"});
        }
        if (i2 == 3) {
            return new cod();
        }
        if (i2 == 4) {
            return new bod(zzC);
        }
        if (i2 == 5) {
            return zzC;
        }
        if (i2 == 6) {
            return nyd.g(cod.class);
        }
        this.zzB = nydVar == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final /* synthetic */ void q(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void r(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void s(smd smdVar) {
        this.zzk = smdVar;
        this.zzb |= 128;
    }

    public final /* synthetic */ void t(amd amdVar) {
        this.zzl = amdVar;
        this.zzb |= 256;
    }

    public final /* synthetic */ void u(iod iodVar) {
        this.zzw = iodVar;
        this.zzb |= 524288;
    }

    public final /* synthetic */ void v(mod modVar) {
        this.zzx = modVar;
        this.zzb |= 1048576;
    }

    public final /* synthetic */ void w(smd smdVar) {
        this.zzy = smdVar;
        this.zzb |= 2097152;
    }

    public final /* synthetic */ void x(kod kodVar) {
        this.zzz = kodVar;
        this.zzb |= 4194304;
    }

    public final /* synthetic */ void y(qod qodVar) {
        this.zzA = qodVar;
        this.zzb |= 8388608;
    }

    public final /* synthetic */ void z(int i) {
        this.zzd = i - 1;
        this.zzb |= 1;
    }
}
