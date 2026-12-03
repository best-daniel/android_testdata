package com.google.android.recaptcha.internal;

import com.stytch.sdk.common.ConstantsKt;
import defpackage.hc7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzsn extends zzon implements zzpt {
    private static final zzsn zzb;
    private static volatile zzqa zzd;
    private int zze;
    private Object zzg;
    private int zzh;
    private int zzi;
    private long zzn;
    private zznv zzo;
    private int zzp;
    private zzsa zzq;
    private zzsz zzr;
    private zzqt zzt;
    private zznv zzu;
    private int zzw;
    private int zzf = 0;
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";
    private String zzs = "";
    private zzos zzv = zzon.zzy();

    static {
        zzsn zzsnVar = new zzsn();
        zzb = zzsnVar;
        zzon.zzI(zzsn.class, zzsnVar);
    }

    private zzsn() {
    }

    public static /* synthetic */ void zzO(zzsn zzsnVar, int i) {
        zzos zzosVar = zzsnVar.zzv;
        if (!zzosVar.zzc()) {
            zzsnVar.zzv = zzon.zzz(zzosVar);
        }
        zzsnVar.zzv.zzh(0);
    }

    public static /* synthetic */ void zzP(zzsn zzsnVar, String str) {
        str.getClass();
        zzsnVar.zzj = str;
    }

    public static /* synthetic */ void zzR(zzsn zzsnVar, zzsa zzsaVar) {
        zzsnVar.zzq = zzsaVar;
        zzsnVar.zze |= 2;
    }

    public static /* synthetic */ void zzT(zzsn zzsnVar, String str) {
        str.getClass();
        zzsnVar.zzk = str;
    }

    public static /* synthetic */ void zzU(zzsn zzsnVar, zzsz zzszVar) {
        zzszVar.getClass();
        zzsnVar.zzr = zzszVar;
        zzsnVar.zze |= 4;
    }

    public static /* synthetic */ void zzV(zzsn zzsnVar, int i) {
        zzsnVar.zze |= 32;
        zzsnVar.zzw = i;
    }

    public static zzsk zzi() {
        return (zzsk) zzb.zzq();
    }

    public static zzsn zzk() {
        return zzb;
    }

    public static zzsn zzl(byte[] bArr) {
        return (zzsn) zzon.zzx(zzb, bArr);
    }

    public final String zzM() {
        return this.zzk;
    }

    public final String zzN() {
        return this.zzl;
    }

    public final boolean zzY() {
        return (this.zze & 2) != 0;
    }

    public final int zzZ() {
        int i;
        switch (this.zzh) {
            case 0:
                i = 2;
                break;
            case 1:
                i = 3;
                break;
            case 2:
                i = 4;
                break;
            case 3:
                i = 5;
                break;
            case 4:
                i = 6;
                break;
            case 5:
                i = 7;
                break;
            case 6:
                i = 8;
                break;
            case 7:
                i = 9;
                break;
            case 8:
                i = 10;
                break;
            case 9:
                i = 11;
                break;
            case 10:
                i = 12;
                break;
            case 11:
                i = 13;
                break;
            case 12:
                i = 14;
                break;
            case 13:
                i = 15;
                break;
            case 14:
                i = 16;
                break;
            case 15:
                i = 17;
                break;
            case 16:
                i = 18;
                break;
            case 17:
                i = 19;
                break;
            case 18:
                i = 20;
                break;
            case 19:
                i = 21;
                break;
            case 20:
                i = 22;
                break;
            case 21:
                i = 23;
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                i = 24;
                break;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                i = 25;
                break;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                i = 26;
                break;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                i = 27;
                break;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                i = 28;
                break;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                i = 29;
                break;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                i = 30;
                break;
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                i = 31;
                break;
            case 30:
                i = 32;
                break;
            case 31:
                i = 33;
                break;
            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                i = 34;
                break;
            case 33:
                i = 35;
                break;
            case 34:
                i = 36;
                break;
            case 35:
                i = 37;
                break;
            case 36:
                i = 38;
                break;
            case 37:
                i = 39;
                break;
            case 38:
                i = 40;
                break;
            case 39:
                i = 41;
                break;
            case 40:
                i = 42;
                break;
            case 41:
                i = 43;
                break;
            case 42:
                i = 44;
                break;
            case 43:
                i = 45;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final int zzaa() {
        int i = this.zzp;
        int i2 = 2;
        if (i != 0) {
            if (i != 1) {
                i2 = i != 2 ? 0 : 4;
            } else {
                i2 = 3;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    @Deprecated
    public final long zzf() {
        return this.zzn;
    }

    public final zzsa zzg() {
        zzsa zzsaVar = this.zzq;
        return zzsaVar == null ? zzsa.zzj() : zzsaVar;
    }

    @Override // com.google.android.recaptcha.internal.zzon
    public final Object zzh(int i, Object obj, Object obj2) {
        zzqa zzoiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzon.zzF(zzb, "\u0000\u0011\u0001\u0001\u0001\u0013\u0011\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003\u0003\u0004\f\u0005ဉ\u0001\u0006ဉ\u0002\u0007Ȉ\bȈ\tȈ\nဉ\u0000\u000bဉ\u0003\rဉ\u0004\u000eȈ\u000f<\u0000\u0011'\u0012င\u0005\u0013\f", new Object[]{"zzg", "zzf", "zze", "zzh", "zzk", "zzn", "zzp", "zzq", "zzr", "zzs", "zzl", "zzm", "zzo", "zzt", "zzu", "zzj", zzrq.class, "zzv", "zzw", "zzi"});
        }
        if (i2 == 3) {
            return new zzsn();
        }
        zzsm zzsmVar = null;
        if (i2 == 4) {
            return new zzsk(zzsmVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (i2 != 6) {
            throw null;
        }
        zzqa zzqaVar = zzd;
        if (zzqaVar != null) {
            return zzqaVar;
        }
        synchronized (zzsn.class) {
            try {
                zzoiVar = zzd;
                if (zzoiVar == null) {
                    zzoiVar = new zzoi(zzb);
                    zzd = zzoiVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzoiVar;
    }
}
