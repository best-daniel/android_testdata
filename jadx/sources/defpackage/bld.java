package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bld extends nyd {
    private static final bld zzv;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private ryd zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private qnd zzk;
    private int zzl;
    private int zzm;
    private wld zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private int zzt;
    private ryd zzu;

    static {
        bld bldVar = new bld();
        zzv = bldVar;
        nyd.i(bld.class, bldVar);
    }

    public bld() {
        oyd oydVar = oyd.e;
        this.zzg = oydVar;
        this.zzu = oydVar;
    }

    public static ykd p() {
        return (ykd) zzv.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(ArrayList arrayList) {
        ryd rydVar = this.zzu;
        if (!((pxd) rydVar).a) {
            this.zzu = nyd.k(rydVar);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oyd) this.zzu).zzh(((xld) obj).a);
        }
    }

    public final /* synthetic */ void B(int i) {
        this.zzh = i - 1;
        this.zzb |= 8;
    }

    public final /* synthetic */ void C(int i) {
        this.zzl = i - 1;
        this.zzb |= 128;
    }

    @Override // defpackage.nyd
    public final Object c(int i, nyd nydVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new nzd(zzv, "\u0001\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ࠬ\u0005᠌\u0003\u0006င\u0004\u0007ဇ\u0005\bဉ\u0006\t᠌\u0007\n᠌\b\u000bဉ\t\fဇ\n\rဇ\u000b\u000eဇ\f\u000fဇ\r\u0010ဇ\u000e\u0011᠌\u000f\u0012ࠬ", new Object[]{"zzb", "zzd", zkd.d, "zze", zkd.f, "zzf", zkd.e, "zzg", zkd.c, "zzh", zkd.b, "zzi", "zzj", "zzk", "zzl", zkd.w, "zzm", zkd.y, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", ojd.s, "zzu", zkd.z});
        }
        if (i2 == 3) {
            return new bld();
        }
        if (i2 == 4) {
            return new ykd(zzv);
        }
        if (i2 == 5) {
            return zzv;
        }
        if (i2 != 6) {
            return null;
        }
        return nyd.g(bld.class);
    }

    public final void q(int i) {
        this.zze = hh3.B(i);
        this.zzb |= 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(Iterable iterable) {
        ryd rydVar = this.zzg;
        if (!((pxd) rydVar).a) {
            this.zzg = nyd.k(rydVar);
        }
        ArrayList arrayList = (ArrayList) iterable;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oyd) this.zzg).zzh(((ald) obj).a);
        }
    }

    public final /* synthetic */ void s(int i) {
        this.zzb |= 16;
        this.zzi = i;
    }

    public final /* synthetic */ void t(boolean z) {
        this.zzb |= 32;
        this.zzj = z;
    }

    public final /* synthetic */ void u(qnd qndVar) {
        this.zzk = qndVar;
        this.zzb |= 64;
    }

    public final void v(int i) {
        this.zzm = hh3.B(i);
        this.zzb |= 256;
    }

    public final /* synthetic */ void w(wld wldVar) {
        this.zzn = wldVar;
        this.zzb |= 512;
    }

    public final /* synthetic */ void x(boolean z) {
        this.zzb |= 8192;
        this.zzr = z;
    }

    public final /* synthetic */ void y(boolean z) {
        this.zzb |= 16384;
        this.zzs = z;
    }

    public final void z(int i) {
        this.zzt = hh3.B(i);
        this.zzb |= 32768;
    }
}
