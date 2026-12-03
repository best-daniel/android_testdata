package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class avd extends nyd {
    private static final avd zzf;
    private int zzb;
    private zud zzd;
    private zud zze;

    static {
        avd avdVar = new avd();
        zzf = avdVar;
        nyd.i(avd.class, avdVar);
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzf, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new avd();
        }
        if (i2 == 4) {
            return new ltd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(avd.class);
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final zud q() {
        zud zudVar = this.zzd;
        return zudVar == null ? zud.v() : zudVar;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final zud s() {
        zud zudVar = this.zze;
        return zudVar == null ? zud.v() : zudVar;
    }
}
