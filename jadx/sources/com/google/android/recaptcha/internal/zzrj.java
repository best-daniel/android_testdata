package com.google.android.recaptcha.internal;

import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzrj {
    static {
        zznt zzntVarZzi = zznv.zzi();
        zzntVarZzi.zzf(-315576000000L);
        zzntVarZzi.zze(-999999999);
        zznt zzntVarZzi2 = zznv.zzi();
        zzntVarZzi2.zzf(315576000000L);
        zzntVarZzi2.zze(999999999);
        zznt zzntVarZzi3 = zznv.zzi();
        zzntVarZzi3.zzf(0L);
        zzntVarZzi3.zze(0);
    }

    public static zznv zza(long j) {
        int i = (int) (j % 1000000000);
        long jZza = j / 1000000000;
        if (i <= -1000000000 || i >= 1000000000) {
            jZza = zzlt.zza(jZza, i / 1000000000);
            i %= 1000000000;
        }
        if (jZza > 0 && i < 0) {
            i += 1000000000;
            jZza--;
        }
        if (jZza < 0 && i > 0) {
            i -= 1000000000;
            jZza++;
        }
        zznt zzntVarZzi = zznv.zzi();
        zzntVarZzi.zzf(jZza);
        zzntVarZzi.zze(i);
        zznv zznvVar = (zznv) zzntVarZzi.zzk();
        long jZzg = zznvVar.zzg();
        int iZzf = zznvVar.zzf();
        if (jZzg >= -315576000000L && jZzg <= 315576000000L && iZzf >= -999999999 && iZzf < 1000000000 && ((jZzg >= 0 && iZzf >= 0) || (jZzg <= 0 && iZzf <= 0))) {
            return zznvVar;
        }
        oq3.n(zzko.zza("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(jZzg), Integer.valueOf(iZzf)));
        return null;
    }
}
