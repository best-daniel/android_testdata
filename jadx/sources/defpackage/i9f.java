package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i9f extends zwe {
    private static final i9f zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        i9f i9fVar = new i9f();
        zzb = i9fVar;
        zwe.f(i9f.class, i9fVar);
    }

    public static c9f A() {
        return (c9f) zzb.k();
    }

    public static /* synthetic */ void B(i9f i9fVar, int i) {
        i9fVar.zzd |= 128;
        i9fVar.zzl = i;
    }

    public static /* synthetic */ void C(i9f i9fVar, int i) {
        i9fVar.zzd |= 256;
        i9fVar.zzm = i;
    }

    public static /* synthetic */ void D(i9f i9fVar, int i) {
        i9fVar.zzd |= 8;
        i9fVar.zzh = i;
    }

    public static /* synthetic */ void E(i9f i9fVar, long j) {
        i9fVar.zzd |= 16;
        i9fVar.zzi = j;
    }

    public static /* synthetic */ void F(i9f i9fVar, long j) {
        i9fVar.zzd |= 32;
        i9fVar.zzj = j;
    }

    public static /* synthetic */ void q(i9f i9fVar) {
        i9fVar.zzd |= 512;
        i9fVar.zzn = 926300087L;
    }

    public static /* synthetic */ void r(i9f i9fVar, String str) {
        str.getClass();
        i9fVar.zzd |= 4;
        i9fVar.zzg = str;
    }

    public static /* synthetic */ void s(i9f i9fVar) {
        String str = Build.BRAND;
        str.getClass();
        i9fVar.zzd |= 1024;
        i9fVar.zzo = str;
    }

    public static /* synthetic */ void t(i9f i9fVar) {
        String str = Build.FINGERPRINT;
        str.getClass();
        i9fVar.zzd |= 8192;
        i9fVar.zzr = str;
    }

    public static /* synthetic */ void u(i9f i9fVar) {
        String str = Build.MANUFACTURER;
        str.getClass();
        i9fVar.zzd |= 4096;
        i9fVar.zzq = str;
    }

    public static /* synthetic */ void v(i9f i9fVar) {
        String str = Build.MODEL;
        str.getClass();
        i9fVar.zzd |= 2048;
        i9fVar.zzp = str;
    }

    public static /* synthetic */ void w(i9f i9fVar, int i) {
        i9fVar.zzd |= 16384;
        i9fVar.zzs = i;
    }

    public static /* synthetic */ void x(i9f i9fVar, boolean z) {
        i9fVar.zzd |= 64;
        i9fVar.zzk = z;
    }

    public static /* synthetic */ void y(i9f i9fVar) {
        i9fVar.zzd |= 1;
        i9fVar.zze = "9.1.0";
    }

    public static /* synthetic */ void z(i9f i9fVar, String str) {
        i9fVar.zzd |= 2;
        i9fVar.zzf = str;
    }

    @Override // defpackage.zwe
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new b2f(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new i9f();
        }
        if (i2 == 4) {
            return new c9f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
