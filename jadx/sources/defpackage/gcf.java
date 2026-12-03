package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gcf extends zwe {
    private static final gcf zzb;
    private int zzd;
    private s7f zze;
    private long zzf;

    static {
        gcf gcfVar = new gcf();
        zzb = gcfVar;
        zwe.f(gcf.class, gcfVar);
    }

    public static bcf q() {
        return (bcf) zzb.k();
    }

    public static /* synthetic */ void r(gcf gcfVar, s7f s7fVar) {
        gcfVar.zze = s7fVar;
        gcfVar.zzd |= 1;
    }

    public static /* synthetic */ void s(gcf gcfVar, long j) {
        gcfVar.zzd |= 2;
        gcfVar.zzf = j;
    }

    @Override // defpackage.zwe
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new b2f(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new gcf();
        }
        if (i2 == 4) {
            return new bcf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
