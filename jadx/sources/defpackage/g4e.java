package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g4e extends gpe implements yse {
    private static final g4e zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private eme zzf;
    private String zzg;
    private yad zzh;
    private int zzi;
    private sif zzj;
    private sqf zzk;
    private hfe zzl;
    private mcd zzm;
    private qgd zzn;
    private led zzo;
    private jtf zzp;
    private zff zzq;
    private blf zzr;
    private z4f zzs;
    private ype zzt;
    private upe zzu;
    private String zzv;
    private ype zzw;
    private boolean zzx;
    private double zzy;
    private eme zzz;

    static {
        g4e g4eVar = new g4e();
        zzb = g4eVar;
        gpe.g(g4e.class, g4eVar);
    }

    public g4e() {
        bme bmeVar = eme.b;
        this.zzf = bmeVar;
        this.zzg = "";
        xte xteVar = xte.d;
        this.zzt = xteVar;
        this.zzu = ipe.d;
        this.zzv = "";
        this.zzw = xteVar;
        this.zzx = true;
        this.zzz = bmeVar;
    }

    public static void A(g4e g4eVar, int i, lbd lbdVar) {
        ype ypeVarZzd = g4eVar.zzt;
        if (!((pie) ypeVarZzd).a) {
            int size = ypeVarZzd.size();
            ypeVarZzd = ypeVarZzd.zzd(size == 0 ? 10 : size + size);
            g4eVar.zzt = ypeVarZzd;
        }
        ypeVarZzd.set(i, lbdVar);
    }

    public final boolean B() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean C() {
        return (this.zzd & 32) != 0;
    }

    public final boolean D() {
        return (this.zzd & 8192) != 0;
    }

    public final boolean E() {
        return (this.zzd & 64) != 0;
    }

    public final boolean F() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean G() {
        return (this.zzd & 128) != 0;
    }

    public final boolean H() {
        return (this.zzd & 256) != 0;
    }

    public final boolean I() {
        return (this.zzd & 1024) != 0;
    }

    public final boolean J() {
        return (this.zzd & 512) != 0;
    }

    public final int K() {
        int iH = cqf.h(this.zze);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", zbd.g, "zzf", "zzg", "zzi", zbd.h, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", lbd.class, "zzv", "zzw", lbd.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i2 == 3) {
            return new g4e();
        }
        if (i2 == 4) {
            return new dnd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzA = gpeVar == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int m() {
        int iC = yqf.c(this.zzi);
        if (iC == 0) {
            return 1;
        }
        return iC;
    }

    public final int n() {
        return this.zzt.size();
    }

    public final hfe o() {
        hfe hfeVar = this.zzl;
        return hfeVar == null ? hfe.m() : hfeVar;
    }

    public final zff p() {
        zff zffVar = this.zzq;
        return zffVar == null ? zff.o() : zffVar;
    }

    public final sif q() {
        sif sifVar = this.zzj;
        return sifVar == null ? sif.n() : sifVar;
    }

    public final blf r() {
        blf blfVar = this.zzr;
        return blfVar == null ? blf.m() : blfVar;
    }

    public final sqf s() {
        sqf sqfVar = this.zzk;
        return sqfVar == null ? sqf.m() : sqfVar;
    }

    public final jtf t() {
        jtf jtfVar = this.zzp;
        return jtfVar == null ? jtf.o() : jtfVar;
    }

    public final mcd u() {
        mcd mcdVar = this.zzm;
        return mcdVar == null ? mcd.m() : mcdVar;
    }

    public final led v() {
        led ledVar = this.zzo;
        return ledVar == null ? led.m() : ledVar;
    }

    public final qgd w() {
        qgd qgdVar = this.zzn;
        return qgdVar == null ? qgd.m() : qgdVar;
    }

    public final eme x() {
        return this.zzf;
    }

    public final String y() {
        return this.zzg;
    }

    public final ype z() {
        return this.zzt;
    }
}
