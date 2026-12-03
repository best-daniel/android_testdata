package com.google.android.recaptcha.internal;

import defpackage.ih1;
import defpackage.oq3;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzmw extends zzmf {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = Logger.getLogger(zzmw.class.getName());
    private static final boolean zzd = zzrc.zzx();
    zzmx zza;

    public /* synthetic */ zzmw(zzmv zzmvVar) {
    }

    public static int zzA(int i) {
        return ih1.b(i, 9, 352) >>> 6;
    }

    public static int zzB(long j) {
        return ih1.c(9, j, 640) >>> 6;
    }

    @Deprecated
    public static int zzw(int i, zzps zzpsVar, zzqg zzqgVar) {
        int iZzA = zzA(i << 3);
        return ((zzlx) zzpsVar).zza(zzqgVar) + iZzA + iZzA;
    }

    public static int zzx(zzps zzpsVar) {
        int iZzo = zzpsVar.zzo();
        return zzA(iZzo) + iZzo;
    }

    public static int zzy(zzps zzpsVar, zzqg zzqgVar) {
        int iZza = ((zzlx) zzpsVar).zza(zzqgVar);
        return zzA(iZza) + iZza;
    }

    public static int zzz(String str) {
        int length;
        try {
            length = zzrf.zzc(str);
        } catch (zzre unused) {
            length = str.getBytes(zzov.zza).length;
        }
        return zzA(length) + length;
    }

    public final void zzC() {
        if (zza() == 0) {
            return;
        }
        oq3.j("Did not write as much data as expected.");
    }

    public final void zzD(String str, zzre zzreVar) throws zzmu {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzreVar);
        byte[] bytes = str.getBytes(zzov.zza);
        try {
            int length = bytes.length;
            zzt(length);
            zzl(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzmu(e);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b);

    public abstract void zzd(int i, boolean z);

    public abstract void zze(int i, zzmn zzmnVar);

    public abstract void zzf(int i, int i2);

    public abstract void zzg(int i);

    public abstract void zzh(int i, long j);

    public abstract void zzi(long j);

    public abstract void zzj(int i, int i2);

    public abstract void zzk(int i);

    public abstract void zzl(byte[] bArr, int i, int i2);

    public abstract void zzm(int i, zzps zzpsVar, zzqg zzqgVar);

    public abstract void zzn(int i, zzps zzpsVar);

    public abstract void zzo(int i, zzmn zzmnVar);

    public abstract void zzp(int i, String str);

    public abstract void zzr(int i, int i2);

    public abstract void zzs(int i, int i2);

    public abstract void zzt(int i);

    public abstract void zzu(int i, long j);

    public abstract void zzv(long j);

    private zzmw() {
        throw null;
    }
}
