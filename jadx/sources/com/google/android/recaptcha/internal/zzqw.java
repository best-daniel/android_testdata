package com.google.android.recaptcha.internal;

import defpackage.dwd;
import defpackage.hh3;
import defpackage.ms4;
import defpackage.s16;
import defpackage.x21;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqw {
    private static final zzqw zza = new zzqw(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzqw(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzqw zzc() {
        return zza;
    }

    public static zzqw zze(zzqw zzqwVar, zzqw zzqwVar2) {
        int i = zzqwVar.zzb + zzqwVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzqwVar.zzc, i);
        System.arraycopy(zzqwVar2.zzc, 0, iArrCopyOf, zzqwVar.zzb, zzqwVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzqwVar.zzd, i);
        System.arraycopy(zzqwVar2.zzd, 0, objArrCopyOf, zzqwVar.zzb, zzqwVar2.zzb);
        return new zzqw(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzqw zzf() {
        return new zzqw(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzqw)) {
            return false;
        }
        zzqw zzqwVar = (zzqw) obj;
        int i = this.zzb;
        if (i == zzqwVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzqwVar.zzc;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzqwVar.zzd;
            int i3 = this.zzb;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int zza() {
        int iZzA;
        int iZzB;
        int iZzA2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzA3 = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        zzmn zzmnVar = (zzmn) this.zzd[i2];
                        int iZzA4 = zzmw.zzA(i6);
                        int iZzd = zzmnVar.zzd();
                        iZzA3 = zzmw.zzA(iZzd) + iZzd + iZzA4 + iZzA3;
                    } else if (i5 == 3) {
                        int iZzA5 = zzmw.zzA(i4 << 3);
                        iZzA = iZzA5 + iZzA5;
                        iZzB = ((zzqw) this.zzd[i2]).zza();
                    } else {
                        if (i5 != 5) {
                            x21.q(new zzow("Protocol message tag had invalid wire type."));
                            return 0;
                        }
                        ((Integer) this.zzd[i2]).getClass();
                        iZzA2 = zzmw.zzA(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.zzd[i2]).getClass();
                    iZzA2 = zzmw.zzA(i4 << 3) + 8;
                }
                iZzA3 = iZzA2 + iZzA3;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.zzd[i2]).longValue();
                iZzA = zzmw.zzA(i7);
                iZzB = zzmw.zzB(jLongValue);
            }
            iZzA3 = iZzB + iZzA + iZzA3;
        }
        this.zze = iZzA3;
        return iZzA3;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iD = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2] >>> 3;
            zzmn zzmnVar = (zzmn) this.zzd[i2];
            int iZzA = zzmw.zzA(8);
            int iZzA2 = zzmw.zzA(i3) + zzmw.zzA(16);
            int iZzA3 = zzmw.zzA(24);
            int iZzd = zzmnVar.zzd();
            iD = hh3.d(iZzA + iZzA, iZzA2, dwd.p(iZzd, iZzd, iZzA3), iD);
        }
        this.zze = iD;
        return iD;
    }

    public final zzqw zzd(zzqw zzqwVar) {
        if (zzqwVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzqwVar.zzb;
        zzm(i);
        System.arraycopy(zzqwVar.zzc, 0, this.zzc, this.zzb, zzqwVar.zzb);
        System.arraycopy(zzqwVar.zzd, 0, this.zzd, this.zzb, zzqwVar.zzb);
        this.zzb = i;
        return this;
    }

    public final void zzg() {
        if (this.zzf) {
            return;
        }
        s16.e();
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzpu.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final void zzk(zzri zzriVar) {
        for (int i = 0; i < this.zzb; i++) {
            zzriVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzri zzriVar) {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzriVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzriVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzriVar.zzd(i4, (zzmn) obj);
                } else if (i3 == 3) {
                    zzriVar.zzF(i4);
                    ((zzqw) obj).zzl(zzriVar);
                    zzriVar.zzh(i4);
                } else {
                    if (i3 != 5) {
                        ms4.l(new zzow("Protocol message tag had invalid wire type."));
                        return;
                    }
                    zzriVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzqw() {
        this(0, new int[8], new Object[8], true);
    }
}
