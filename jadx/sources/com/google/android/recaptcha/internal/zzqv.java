package com.google.android.recaptcha.internal;

import defpackage.omc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzqv {
    private static volatile int zza = 100;

    public abstract Object zza(Object obj);

    public abstract Object zzb();

    public abstract Object zzc(Object obj);

    public abstract void zzd(Object obj, int i, int i2);

    public abstract void zze(Object obj, int i, long j);

    public abstract void zzf(Object obj, int i, Object obj2);

    public abstract void zzg(Object obj, int i, zzmn zzmnVar);

    public abstract void zzh(Object obj, int i, long j);

    public abstract void zzi(Object obj);

    public abstract void zzj(Object obj, Object obj2);

    public final boolean zzk(Object obj, zzqf zzqfVar, int i) throws zzox {
        int iZzd = zzqfVar.zzd();
        int i2 = iZzd >>> 3;
        int i3 = iZzd & 7;
        if (i3 == 0) {
            zzh(obj, i2, zzqfVar.zzl());
            return true;
        }
        if (i3 == 1) {
            zze(obj, i2, zzqfVar.zzk());
            return true;
        }
        if (i3 == 2) {
            zzg(obj, i2, zzqfVar.zzp());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                if (i != 0) {
                    return false;
                }
                omc.p("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i3 == 5) {
                zzd(obj, i2, zzqfVar.zzf());
                return true;
            }
            omc.m();
            return false;
        }
        Object objZzb = zzb();
        int i4 = i2 << 3;
        int i5 = i + 1;
        if (i5 >= zza) {
            omc.p("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (zzqfVar.zzc() != Integer.MAX_VALUE && zzk(objZzb, zzqfVar, i5)) {
        }
        if ((i4 | 4) == zzqfVar.zzd()) {
            zzf(obj, i2, zzc(objZzb));
            return true;
        }
        omc.p("Protocol message end-group tag did not match expected tag.");
        return false;
    }
}
