package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dsd extends nyd {
    private static final dsd zzq;
    private int zzb;
    private String zzd = "";
    private asd zze;
    private csd zzf;
    private tyd zzg;
    private tyd zzh;
    private String zzi;
    private String zzj;
    private b1e zzk;
    private int zzl;
    private boolean zzm;
    private String zzn;
    private boolean zzo;
    private boolean zzp;

    static {
        dsd dsdVar = new dsd();
        zzq = dsdVar;
        nyd.i(dsd.class, dsdVar);
    }

    public dsd() {
        mzd mzdVar = mzd.e;
        this.zzg = mzdVar;
        this.zzh = mzdVar;
        this.zzi = "";
        this.zzj = "";
        this.zzn = "";
    }

    public static yrd p() {
        return (yrd) zzq.e();
    }

    public static dsd q() {
        return zzq;
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zzn = str;
    }

    public final /* synthetic */ void B() {
        this.zzo = true;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzq, "\u0000\r\u0000\u0001\u0001\r\r\u0000\u0002\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004Ț\u0005Ț\u0006Ȉ\u0007Ȉ\bဉ\u0002\t\u0004\n\u0007\u000bȈ\f\u0007\r\u0007", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new dsd();
        }
        if (i2 == 4) {
            return new yrd(zzq);
        }
        if (i2 == 5) {
            return zzq;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(dsd.class);
    }

    public final /* synthetic */ void r(String str) {
        Objects.requireNonNull(str);
        this.zzd = str;
    }

    public final /* synthetic */ void s(asd asdVar) {
        this.zze = asdVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void t(csd csdVar) {
        this.zzf = csdVar;
        this.zzb |= 2;
    }

    public final void u(String str) {
        Objects.requireNonNull(str);
        tyd tydVarZzg = this.zzg;
        if (!((pxd) tydVarZzg).a) {
            int size = tydVarZzg.size();
            tydVarZzg = tydVarZzg.zzg(size + size);
            this.zzg = tydVarZzg;
        }
        tydVarZzg.add(str);
    }

    public final void v(String str) {
        Objects.requireNonNull(str);
        tyd tydVarZzg = this.zzh;
        if (!((pxd) tydVarZzg).a) {
            int size = tydVarZzg.size();
            tydVarZzg = tydVarZzg.zzg(size + size);
            this.zzh = tydVarZzg;
        }
        tydVarZzg.add(str);
    }

    public final /* synthetic */ void w(String str) {
        Objects.requireNonNull(str);
        this.zzi = str;
    }

    public final /* synthetic */ void x(String str) {
        Objects.requireNonNull(str);
        this.zzj = str;
    }

    public final /* synthetic */ void y(b1e b1eVar) {
        this.zzk = b1eVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void z(int i) {
        this.zzl = i;
    }
}
