package com.google.android.recaptcha.internal;

import defpackage.oq3;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzrl {
    public static final /* synthetic */ int zza = 0;
    private static final ThreadLocal zzb;

    static {
        zzqr zzqrVarZzi = zzqt.zzi();
        zzqrVarZzi.zzf(-62135596800L);
        zzqrVarZzi.zze(0);
        zzqr zzqrVarZzi2 = zzqt.zzi();
        zzqrVarZzi2.zzf(253402300799L);
        zzqrVarZzi2.zze(999999999);
        zzqr zzqrVarZzi3 = zzqt.zzi();
        zzqrVarZzi3.zzf(0L);
        zzqrVarZzi3.zze(0);
        zzb = new zzrk();
        zzd("now");
        zzd("getEpochSecond");
        zzd("getNano");
    }

    public static zzqt zza(zzqt zzqtVar) {
        long jZzg = zzqtVar.zzg();
        boolean zZze = zze(jZzg);
        int iZzf = zzqtVar.zzf();
        if (zZze && iZzf >= 0 && iZzf < 1000000000) {
            return zzqtVar;
        }
        oq3.n(zzko.zza("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", Long.valueOf(jZzg), Integer.valueOf(iZzf)));
        return null;
    }

    public static zzqt zzb(long j) {
        long jZza = j / 1000;
        if (!zze(jZza)) {
            oq3.n(zzko.zza("Timestamp is not valid. Input seconds is too large. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. ", Long.valueOf(jZza)));
            return null;
        }
        int i = (int) ((j % 1000) * 1000000);
        if (i <= -1000000000 || i >= 1000000000) {
            jZza = zzlt.zza(jZza, i / 1000000000);
            i %= 1000000000;
        }
        if (i < 0) {
            i += 1000000000;
            jZza = zzlt.zzb(jZza, 1L);
        }
        zzqr zzqrVarZzi = zzqt.zzi();
        zzqrVarZzi.zzf(jZza);
        zzqrVarZzi.zze(i);
        zzqt zzqtVar = (zzqt) zzqrVarZzi.zzk();
        zza(zzqtVar);
        return zzqtVar;
    }

    public static String zzc(zzqt zzqtVar) {
        String str;
        zza(zzqtVar);
        long jZzg = zzqtVar.zzg();
        int iZzf = zzqtVar.zzf();
        StringBuilder sb = new StringBuilder();
        sb.append(((SimpleDateFormat) zzb.get()).format(new Date(jZzg * 1000)));
        if (iZzf != 0) {
            sb.append(".");
            if (iZzf % 1000000 == 0) {
                str = String.format(Locale.ENGLISH, "%1$03d", Integer.valueOf(iZzf / 1000000));
            } else {
                str = iZzf % 1000 == 0 ? String.format(Locale.ENGLISH, "%1$06d", Integer.valueOf(iZzf / 1000)) : String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(iZzf));
            }
            sb.append(str);
        }
        sb.append("Z");
        return sb.toString();
    }

    private static Method zzd(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, null);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean zze(long j) {
        return j >= -62135596800L && j <= 253402300799L;
    }
}
