package defpackage;

import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f4e extends gpe implements yse {
    private static final f4e zzb;
    private int zzd;
    private qpe zze;
    private qpe zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        f4e f4eVar = new f4e();
        zzb = f4eVar;
        gpe.g(f4e.class, f4eVar);
    }

    public f4e() {
        eoe eoeVar = eoe.d;
        this.zze = eoeVar;
        this.zzf = eoeVar;
    }

    public static and m() {
        return (and) zzb.c();
    }

    public static /* synthetic */ void n(f4e f4eVar, int i) {
        f4eVar.zzd |= 2;
        f4eVar.zzh = i;
    }

    public static void o(f4e f4eVar, float f) {
        RandomAccess randomAccess = f4eVar.zze;
        if (!((pie) randomAccess).a) {
            eoe eoeVar = (eoe) randomAccess;
            int i = eoeVar.c;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                g8a.b();
                return;
            } else {
                eoe eoeVar2 = new eoe(Arrays.copyOf(eoeVar.b, i2), eoeVar.c, true);
                f4eVar.zze = eoeVar2;
                randomAccess = eoeVar2;
            }
        }
        ((eoe) randomAccess).c(f);
    }

    public static void p(f4e f4eVar, float f) {
        RandomAccess randomAccess = f4eVar.zzf;
        if (!((pie) randomAccess).a) {
            eoe eoeVar = (eoe) randomAccess;
            int i = eoeVar.c;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                g8a.b();
                return;
            } else {
                eoe eoeVar2 = new eoe(Arrays.copyOf(eoeVar.b, i2), eoeVar.c, true);
                f4eVar.zzf = eoeVar2;
                randomAccess = eoeVar2;
            }
        }
        ((eoe) randomAccess).c(f);
    }

    public static /* synthetic */ void q(f4e f4eVar, int i) {
        f4eVar.zzd |= 1;
        f4eVar.zzg = i;
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new f4e();
        }
        if (i2 == 4) {
            return new and(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
