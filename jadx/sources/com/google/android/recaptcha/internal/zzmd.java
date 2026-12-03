package com.google.android.recaptcha.internal;

import defpackage.omc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzmd {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i, zzmc zzmcVar) throws zzox {
        int iZzi = zzi(bArr, i, zzmcVar);
        int i2 = zzmcVar.zza;
        if (i2 < 0) {
            omc.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iZzi) {
            omc.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            zzmcVar.zzc = zzmn.zzb;
            return iZzi;
        }
        zzmcVar.zzc = zzmn.zzl(bArr, iZzi, i2);
        return iZzi + i2;
    }

    public static int zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int zzc(zzqg zzqgVar, byte[] bArr, int i, int i2, int i3, zzmc zzmcVar) throws zzox {
        Object objZze = zzqgVar.zze();
        int iZzm = zzm(objZze, zzqgVar, bArr, i, i2, i3, zzmcVar);
        zzqgVar.zzf(objZze);
        zzmcVar.zzc = objZze;
        return iZzm;
    }

    public static int zzd(zzqg zzqgVar, byte[] bArr, int i, int i2, zzmc zzmcVar) throws zzox {
        Object objZze = zzqgVar.zze();
        int iZzn = zzn(objZze, zzqgVar, bArr, i, i2, zzmcVar);
        zzqgVar.zzf(objZze);
        zzmcVar.zzc = objZze;
        return iZzn;
    }

    public static int zze(zzqg zzqgVar, int i, byte[] bArr, int i2, int i3, zzou zzouVar, zzmc zzmcVar) throws zzox {
        int iZzd = zzd(zzqgVar, bArr, i2, i3, zzmcVar);
        zzouVar.add(zzmcVar.zzc);
        while (iZzd < i3) {
            int iZzi = zzi(bArr, iZzd, zzmcVar);
            if (i != zzmcVar.zza) {
                break;
            }
            iZzd = zzd(zzqgVar, bArr, iZzi, i3, zzmcVar);
            zzouVar.add(zzmcVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i, zzou zzouVar, zzmc zzmcVar) throws zzox {
        zzoo zzooVar = (zzoo) zzouVar;
        int iZzi = zzi(bArr, i, zzmcVar);
        int i2 = zzmcVar.zza + iZzi;
        while (iZzi < i2) {
            iZzi = zzi(bArr, iZzi, zzmcVar);
            zzooVar.zzh(zzmcVar.zza);
        }
        if (iZzi == i2) {
            return iZzi;
        }
        omc.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int zzg(byte[] bArr, int i, zzmc zzmcVar) throws zzox {
        int iZzi = zzi(bArr, i, zzmcVar);
        int i2 = zzmcVar.zza;
        if (i2 < 0) {
            omc.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 == 0) {
            zzmcVar.zzc = "";
            return iZzi;
        }
        zzmcVar.zzc = new String(bArr, iZzi, i2, zzov.zza);
        return iZzi + i2;
    }

    public static int zzh(int i, byte[] bArr, int i2, int i3, zzqw zzqwVar, zzmc zzmcVar) throws zzox {
        if ((i >>> 3) == 0) {
            omc.p("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzl = zzl(bArr, i2, zzmcVar);
            zzqwVar.zzj(i, Long.valueOf(zzmcVar.zzb));
            return iZzl;
        }
        if (i4 == 1) {
            zzqwVar.zzj(i, Long.valueOf(zzp(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzi = zzi(bArr, i2, zzmcVar);
            int i5 = zzmcVar.zza;
            if (i5 < 0) {
                omc.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iZzi) {
                omc.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                zzqwVar.zzj(i, zzmn.zzb);
            } else {
                zzqwVar.zzj(i, zzmn.zzl(bArr, iZzi, i5));
            }
            return iZzi + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzqwVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
                return i2 + 4;
            }
            omc.p("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        zzqw zzqwVarZzf = zzqw.zzf();
        int i7 = zzmcVar.zze + 1;
        zzmcVar.zze = i7;
        zzq(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iZzi2 = zzi(bArr, i2, zzmcVar);
            int i9 = zzmcVar.zza;
            if (i9 == i6) {
                i8 = i9;
                i2 = iZzi2;
                break;
            }
            i2 = zzh(i9, bArr, iZzi2, i3, zzqwVarZzf, zzmcVar);
            i8 = i9;
        }
        zzmcVar.zze--;
        if (i2 > i3 || i8 != i6) {
            omc.p("Failed to parse the message.");
            return 0;
        }
        zzqwVar.zzj(i, zzqwVarZzf);
        return i2;
    }

    public static int zzi(byte[] bArr, int i, zzmc zzmcVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzj(b, bArr, i2, zzmcVar);
        }
        zzmcVar.zza = b;
        return i2;
    }

    public static int zzj(int i, byte[] bArr, int i2, zzmc zzmcVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzmcVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzmcVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzmcVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzmcVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzmcVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zzk(int i, byte[] bArr, int i2, int i3, zzou zzouVar, zzmc zzmcVar) {
        zzoo zzooVar = (zzoo) zzouVar;
        int iZzi = zzi(bArr, i2, zzmcVar);
        zzooVar.zzh(zzmcVar.zza);
        while (iZzi < i3) {
            int iZzi2 = zzi(bArr, iZzi, zzmcVar);
            if (i != zzmcVar.zza) {
                break;
            }
            iZzi = zzi(bArr, iZzi2, zzmcVar);
            zzooVar.zzh(zzmcVar.zza);
        }
        return iZzi;
    }

    public static int zzl(byte[] bArr, int i, zzmc zzmcVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzmcVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzmcVar.zzb = j2;
        return i3;
    }

    public static int zzm(Object obj, zzqg zzqgVar, byte[] bArr, int i, int i2, int i3, zzmc zzmcVar) throws zzox {
        int i4 = zzmcVar.zze + 1;
        zzmcVar.zze = i4;
        zzq(i4);
        int iZzc = ((zzpv) zzqgVar).zzc(obj, bArr, i, i2, i3, zzmcVar);
        zzmcVar.zze--;
        zzmcVar.zzc = obj;
        return iZzc;
    }

    public static int zzn(Object obj, zzqg zzqgVar, byte[] bArr, int i, int i2, zzmc zzmcVar) throws zzox {
        int iZzj = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzj = zzj(i3, bArr, iZzj, zzmcVar);
            i3 = zzmcVar.zza;
        }
        int i4 = iZzj;
        if (i3 < 0 || i3 > i2 - i4) {
            omc.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = zzmcVar.zze + 1;
        zzmcVar.zze = i5;
        zzq(i5);
        int i6 = i4 + i3;
        zzqgVar.zzi(obj, bArr, i4, i6, zzmcVar);
        zzmcVar.zze--;
        zzmcVar.zzc = obj;
        return i6;
    }

    public static int zzo(int i, byte[] bArr, int i2, int i3, zzmc zzmcVar) throws zzox {
        if ((i >>> 3) == 0) {
            omc.p("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzl(bArr, i2, zzmcVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zzi(bArr, i2, zzmcVar) + zzmcVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            omc.p("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zzi(bArr, i2, zzmcVar);
            i6 = zzmcVar.zza;
            if (i6 == i5) {
                break;
            }
            i2 = zzo(i6, bArr, i2, i3, zzmcVar);
        }
        if (i2 <= i3 && i6 == i5) {
            return i2;
        }
        omc.p("Failed to parse the message.");
        return 0;
    }

    public static long zzp(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    private static void zzq(int i) throws zzox {
        if (i < zzb) {
            return;
        }
        omc.p("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
