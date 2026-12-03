package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e7f extends zwe {
    private static final e7f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        e7f e7fVar = new e7f();
        zzb = e7fVar;
        zwe.f(e7f.class, e7fVar);
    }

    public static /* synthetic */ void q(e7f e7fVar, int i) {
        e7fVar.zzg = i - 1;
        e7fVar.zzd |= 1;
    }

    public static x6f r() {
        return (x6f) zzb.k();
    }

    public static void t(e7f e7fVar, h8f h8fVar) {
        e7fVar.zzh = h8fVar.a;
        e7fVar.zzd |= 2;
    }

    public static /* synthetic */ void u(e7f e7fVar, qaf qafVar) {
        e7fVar.zzf = qafVar;
        e7fVar.zze = 4;
    }

    public static /* synthetic */ void v(e7f e7fVar, wcf wcfVar) {
        e7fVar.zzf = wcfVar;
        e7fVar.zze = 3;
    }

    @Override // defpackage.zwe
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new b2f(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", are.c, aaf.class, wcf.class, qaf.class, "zzh", are.e});
        }
        if (i2 == 3) {
            return new e7f();
        }
        if (i2 == 4) {
            return new x6f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final qaf s() {
        return this.zze == 4 ? (qaf) this.zzf : qaf.q();
    }
}
