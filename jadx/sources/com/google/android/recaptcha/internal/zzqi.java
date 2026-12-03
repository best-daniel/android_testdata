package com.google.android.recaptcha.internal;

import defpackage.dwd;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzqi {
    public static final /* synthetic */ int zza = 0;
    private static final zzqv zzb;

    static {
        int i = zzqc.zza;
        zzb = new zzqx();
    }

    public static void zzA(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzA(i, list, z);
    }

    public static void zzB(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzC(i, list, z);
    }

    public static void zzC(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzE(i, list, z);
    }

    public static void zzD(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzJ(i, list, z);
    }

    public static void zzE(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzL(i, list, z);
    }

    public static boolean zzF(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzoo)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzmw.zzB(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzB;
        }
        zzoo zzooVar = (zzoo) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzmw.zzB(zzooVar.zze(i));
            i++;
        }
        return iZzB2;
    }

    public static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzmw.zzA(i << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzmw.zzA(i << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzoo)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzmw.zzB(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzB;
        }
        zzoo zzooVar = (zzoo) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzmw.zzB(zzooVar.zze(i));
            i++;
        }
        return iZzB2;
    }

    public static int zzg(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzph)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzmw.zzB(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzB;
        }
        zzph zzphVar = (zzph) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzmw.zzB(zzphVar.zze(i));
            i++;
        }
        return iZzB2;
    }

    public static int zzh(int i, Object obj, zzqg zzqgVar) {
        int i2 = i << 3;
        if (!(obj instanceof zzpd)) {
            return zzmw.zzy((zzps) obj, zzqgVar) + zzmw.zzA(i2);
        }
        int iZzA = zzmw.zzA(i2);
        int iZza = ((zzpd) obj).zza();
        return dwd.p(iZza, iZza, iZzA);
    }

    public static int zzi(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzoo)) {
            int iZzA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iZzA += zzmw.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iZzA;
        }
        zzoo zzooVar = (zzoo) list;
        int iZzA2 = 0;
        while (i < size) {
            int iZze = zzooVar.zze(i);
            iZzA2 += zzmw.zzA((iZze >> 31) ^ (iZze + iZze));
            i++;
        }
        return iZzA2;
    }

    public static int zzj(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzph)) {
            int iZzB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZzB += zzmw.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iZzB;
        }
        zzph zzphVar = (zzph) list;
        int iZzB2 = 0;
        while (i < size) {
            long jZze = zzphVar.zze(i);
            iZzB2 += zzmw.zzB((jZze >> 63) ^ (jZze + jZze));
            i++;
        }
        return iZzB2;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzoo)) {
            int iZzA = 0;
            while (i < size) {
                iZzA += zzmw.zzA(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzA;
        }
        zzoo zzooVar = (zzoo) list;
        int iZzA2 = 0;
        while (i < size) {
            iZzA2 += zzmw.zzA(zzooVar.zze(i));
            i++;
        }
        return iZzA2;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzph)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzmw.zzB(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzB;
        }
        zzph zzphVar = (zzph) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzmw.zzB(zzphVar.zze(i));
            i++;
        }
        return iZzB2;
    }

    public static zzqv zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i, List list, zzor zzorVar, Object obj2, zzqv zzqvVar) {
        if (zzorVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzorVar.zza(iIntValue)) {
                    obj2 = zzo(obj, i, iIntValue, obj2, zzqvVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (zzorVar.zza(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = zzo(obj, i, iIntValue2, obj2, zzqvVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object zzo(Object obj, int i, int i2, Object obj2, zzqv zzqvVar) {
        if (obj2 == null) {
            obj2 = zzqvVar.zza(obj);
        }
        zzqvVar.zzh(obj2, i, i2);
        return obj2;
    }

    public static void zzp(zznz zznzVar, Object obj, Object obj2) {
        zzod zzodVar = ((zzok) obj2).zzb;
        if (zzodVar.zza.isEmpty()) {
            return;
        }
        ((zzok) obj).zzi().zzh(zzodVar);
    }

    public static void zzq(zzqv zzqvVar, Object obj, Object obj2) {
        zzon zzonVar = (zzon) obj;
        zzqw zzqwVarZze = zzonVar.zzc;
        zzqw zzqwVar = ((zzon) obj2).zzc;
        if (!zzqw.zzc().equals(zzqwVar)) {
            if (zzqw.zzc().equals(zzqwVarZze)) {
                zzqwVarZze = zzqw.zze(zzqwVarZze, zzqwVar);
            } else {
                zzqwVarZze.zzd(zzqwVar);
            }
        }
        zzonVar.zzc = zzqwVarZze;
    }

    public static void zzr(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzc(i, list, z);
    }

    public static void zzs(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzg(i, list, z);
    }

    public static void zzt(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzj(i, list, z);
    }

    public static void zzu(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzl(i, list, z);
    }

    public static void zzv(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzn(i, list, z);
    }

    public static void zzw(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzp(i, list, z);
    }

    public static void zzx(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzs(i, list, z);
    }

    public static void zzy(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzu(i, list, z);
    }

    public static void zzz(int i, List list, zzri zzriVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzriVar.zzy(i, list, z);
    }
}
