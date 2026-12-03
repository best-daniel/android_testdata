package com.google.android.recaptcha.internal;

import com.stytch.sdk.common.ConstantsKt;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.g8a;
import defpackage.hc7;
import defpackage.omc;
import defpackage.oq3;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzpv<T> implements zzqg<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzrc.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzps zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzqv zzm;
    private final zznz zzn;

    private zzpv(int[] iArr, Object[] objArr, int i, int i2, zzps zzpsVar, boolean z, int[] iArr2, int i3, int i4, zzpy zzpyVar, zzpf zzpfVar, zzqv zzqvVar, zznz zznzVar, zzpn zzpnVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzpsVar instanceof zzon;
        boolean z2 = false;
        if (zznzVar != null && (zzpsVar instanceof zzok)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zzqvVar;
        this.zzn = zznzVar;
        this.zzg = zzpsVar;
    }

    private final Object zzA(Object obj, int i) {
        zzqg zzqgVarZzx = zzx(i);
        int iZzu = zzu(i) & 1048575;
        if (!zzN(obj, i)) {
            return zzqgVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzqgVarZzx.zze();
        if (object != null) {
            zzqgVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i, int i2) {
        zzqg zzqgVarZzx = zzx(i2);
        if (!zzR(obj, i, i2)) {
            return zzqgVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i2) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzqgVarZzx.zze();
        if (object != null) {
            zzqgVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbO = ch0.o("Field ", str, " for ", name, " not found. Known fields are ");
            sbO.append(string);
            throw new RuntimeException(sbO.toString());
        }
    }

    private static void zzD(Object obj) {
        if (zzQ(obj)) {
            return;
        }
        oq3.n("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private final void zzE(Object obj, Object obj2, int i) {
        if (zzN(obj2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                omc.g(this.zzc[i], obj2);
                return;
            }
            zzqg zzqgVarZzx = zzx(i);
            if (!zzN(obj, i)) {
                if (zzQ(object)) {
                    Object objZze = zzqgVarZzx.zze();
                    zzqgVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzqgVarZzx.zze();
                zzqgVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzqgVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzR(obj2, i2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                omc.g(this.zzc[i], obj2);
                return;
            }
            zzqg zzqgVarZzx = zzx(i);
            if (!zzR(obj, i2, i)) {
                if (zzQ(object)) {
                    Object objZze = zzqgVarZzx.zze();
                    zzqgVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzqgVarZzx.zze();
                zzqgVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzqgVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i, zzqf zzqfVar) {
        long j = i & 1048575;
        if (zzM(i)) {
            zzrc.zzs(obj, j, zzqfVar.zzs());
        } else if (this.zzi) {
            zzrc.zzs(obj, j, zzqfVar.zzr());
        } else {
            zzrc.zzs(obj, j, zzqfVar.zzp());
        }
    }

    private final void zzH(Object obj, int i) {
        int iZzr = zzr(i);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzrc.zzq(obj, j, (1 << (iZzr >>> 20)) | zzrc.zzc(obj, j));
    }

    private final void zzI(Object obj, int i, int i2) {
        zzrc.zzq(obj, zzr(i2) & 1048575, i);
    }

    private final void zzJ(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzu(i) & 1048575, obj2);
        zzH(obj, i);
    }

    private final void zzK(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzI(obj, i, i2);
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        return zzN(obj, i) == zzN(obj2, i);
    }

    private static boolean zzM(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i) {
        int iZzr = zzr(i);
        long j = iZzr & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzr >>> 20)) & zzrc.zzc(obj, j)) != 0;
        }
        int iZzu = zzu(i);
        long j2 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzrc.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzrc.zzb(obj, j2)) != 0;
            case 2:
                return zzrc.zzd(obj, j2) != 0;
            case 3:
                return zzrc.zzd(obj, j2) != 0;
            case 4:
                return zzrc.zzc(obj, j2) != 0;
            case 5:
                return zzrc.zzd(obj, j2) != 0;
            case 6:
                return zzrc.zzc(obj, j2) != 0;
            case 7:
                return zzrc.zzw(obj, j2);
            case 8:
                Object objZzf = zzrc.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzmn) {
                    return !zzmn.zzb.equals(objZzf);
                }
                g8a.b();
                return false;
            case 9:
                return zzrc.zzf(obj, j2) != null;
            case 10:
                return !zzmn.zzb.equals(zzrc.zzf(obj, j2));
            case 11:
                return zzrc.zzc(obj, j2) != 0;
            case 12:
                return zzrc.zzc(obj, j2) != 0;
            case 13:
                return zzrc.zzc(obj, j2) != 0;
            case 14:
                return zzrc.zzd(obj, j2) != 0;
            case 15:
                return zzrc.zzc(obj, j2) != 0;
            case 16:
                return zzrc.zzd(obj, j2) != 0;
            case 17:
                return zzrc.zzf(obj, j2) != null;
            default:
                g8a.b();
                return false;
        }
    }

    private final boolean zzO(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzN(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzP(Object obj, int i, zzqg zzqgVar) {
        return zzqgVar.zzl(zzrc.zzf(obj, i & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzon) {
            return ((zzon) obj).zzL();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i, int i2) {
        return zzrc.zzc(obj, (long) (zzr(i2) & 1048575)) == i;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzrc.zzf(obj, j)).booleanValue();
    }

    private static final void zzT(int i, Object obj, zzri zzriVar) {
        if (obj instanceof String) {
            zzriVar.zzG(i, (String) obj);
        } else {
            zzriVar.zzd(i, (zzmn) obj);
        }
    }

    public static zzqw zzd(Object obj) {
        zzon zzonVar = (zzon) obj;
        zzqw zzqwVar = zzonVar.zzc;
        if (zzqwVar != zzqw.zzc()) {
            return zzqwVar;
        }
        zzqw zzqwVarZzf = zzqw.zzf();
        zzonVar.zzc = zzqwVarZzf;
        return zzqwVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e2  */
    public static zzpv zzm(Class cls, zzpp zzppVar, zzpy zzpyVar, zzpf zzpfVar, zzqv zzqvVar, zznz zznzVar, zzpn zzpnVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        zzqe zzqeVar;
        int i17;
        Object[] objArr;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Field fieldZzC;
        char cCharAt9;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Field fieldZzC2;
        Field fieldZzC3;
        int i30;
        char cCharAt10;
        int i31;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        if (!(zzppVar instanceof zzqe)) {
            throw null;
        }
        zzqe zzqeVar2 = (zzqe) zzppVar;
        String strZzd = zzqeVar2.zzd();
        int length = strZzd.length();
        char c2 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i = i35 + 1;
                if (strZzd.charAt(i35) < 55296) {
                    break;
                }
                i35 = i;
            }
        } else {
            i = 1;
        }
        int i36 = i + 1;
        int iCharAt2 = strZzd.charAt(i);
        if (iCharAt2 >= 55296) {
            int i37 = iCharAt2 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                cCharAt13 = strZzd.charAt(i36);
                if (cCharAt13 < 55296) {
                    break;
                }
                i37 |= (cCharAt13 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            iCharAt2 = i37 | (cCharAt13 << i38);
            i36 = i34;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i4 = 0;
            i5 = 0;
            iArr = zza;
            i7 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt3 = strZzd.charAt(i36);
            if (iCharAt3 >= 55296) {
                int i40 = iCharAt3 & 8191;
                int i41 = 13;
                while (true) {
                    i15 = i39 + 1;
                    cCharAt8 = strZzd.charAt(i39);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i15;
                }
                iCharAt3 = i40 | (cCharAt8 << i41);
                i39 = i15;
            }
            int i42 = i39 + 1;
            int iCharAt4 = strZzd.charAt(i39);
            if (iCharAt4 >= 55296) {
                int i43 = iCharAt4 & 8191;
                int i44 = 13;
                while (true) {
                    i14 = i42 + 1;
                    cCharAt7 = strZzd.charAt(i42);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i14;
                }
                iCharAt4 = i43 | (cCharAt7 << i44);
                i42 = i14;
            }
            int i45 = i42 + 1;
            int iCharAt5 = strZzd.charAt(i42);
            if (iCharAt5 >= 55296) {
                int i46 = iCharAt5 & 8191;
                int i47 = 13;
                while (true) {
                    i13 = i45 + 1;
                    cCharAt6 = strZzd.charAt(i45);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i13;
                }
                iCharAt5 = i46 | (cCharAt6 << i47);
                i45 = i13;
            }
            int i48 = i45 + 1;
            int iCharAt6 = strZzd.charAt(i45);
            if (iCharAt6 >= 55296) {
                int i49 = iCharAt6 & 8191;
                int i50 = 13;
                while (true) {
                    i12 = i48 + 1;
                    cCharAt5 = strZzd.charAt(i48);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i12;
                }
                iCharAt6 = i49 | (cCharAt5 << i50);
                i48 = i12;
            }
            int i51 = i48 + 1;
            iCharAt = strZzd.charAt(i48);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i11 = i51 + 1;
                    cCharAt4 = strZzd.charAt(i51);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i11;
                }
                iCharAt = i52 | (cCharAt4 << i53);
                i51 = i11;
            }
            int i54 = i51 + 1;
            int iCharAt7 = strZzd.charAt(i51);
            if (iCharAt7 >= 55296) {
                int i55 = iCharAt7 & 8191;
                int i56 = 13;
                while (true) {
                    i10 = i54 + 1;
                    cCharAt3 = strZzd.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i10;
                }
                iCharAt7 = i55 | (cCharAt3 << i56);
                i54 = i10;
            }
            int i57 = i54 + 1;
            int iCharAt8 = strZzd.charAt(i54);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i9 = i57 + 1;
                    cCharAt2 = strZzd.charAt(i57);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i9;
                }
                iCharAt8 = i58 | (cCharAt2 << i59);
                i57 = i9;
            }
            int i60 = i57 + 1;
            int iCharAt9 = strZzd.charAt(i57);
            if (iCharAt9 >= 55296) {
                int i61 = iCharAt9 & 8191;
                int i62 = 13;
                while (true) {
                    i8 = i60 + 1;
                    cCharAt = strZzd.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i8;
                }
                iCharAt9 = i61 | (cCharAt << i62);
                i60 = i8;
            }
            int i63 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i64 = iCharAt7;
            i2 = iCharAt5;
            i3 = i64;
            i4 = iCharAt6;
            i5 = iCharAt9;
            i6 = i63;
            iArr = iArr2;
            i7 = iCharAt3;
            i36 = i60;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzqeVar2.zze();
        Class<?> cls2 = zzqeVar2.zza().getClass();
        int i65 = i5 + i3;
        int i66 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i66];
        int i67 = i5;
        int i68 = i65;
        int i69 = 0;
        int i70 = 0;
        while (i36 < length) {
            int i71 = i36 + 1;
            int iCharAt10 = strZzd.charAt(i36);
            if (iCharAt10 >= c2) {
                int i72 = iCharAt10 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i33 = i73 + 1;
                    cCharAt12 = strZzd.charAt(i73);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i72 |= (cCharAt12 & 8191) << i74;
                    i74 += 13;
                    i73 = i33;
                }
                iCharAt10 = i72 | (cCharAt12 << i74);
                i16 = i33;
            } else {
                i16 = i71;
            }
            int i75 = i16 + 1;
            int iCharAt11 = strZzd.charAt(i16);
            if (iCharAt11 >= c2) {
                int i76 = iCharAt11 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i32 = i77 + 1;
                    cCharAt11 = strZzd.charAt(i77);
                    zzqeVar = zzqeVar2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i76 |= (cCharAt11 & 8191) << i78;
                    i78 += 13;
                    i77 = i32;
                    zzqeVar2 = zzqeVar;
                }
                iCharAt11 = i76 | (cCharAt11 << i78);
                i17 = i32;
            } else {
                zzqeVar = zzqeVar2;
                i17 = i75;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i70] = i69;
                i70++;
            }
            int i79 = iCharAt11 & 255;
            int i80 = length;
            int i81 = iCharAt11 & 2048;
            if (i79 >= 51) {
                int i82 = i17 + 1;
                int iCharAt12 = strZzd.charAt(i17);
                if (iCharAt12 >= 55296) {
                    int i83 = iCharAt12 & 8191;
                    int i84 = i82;
                    int i85 = 13;
                    while (true) {
                        i30 = i84 + 1;
                        cCharAt10 = strZzd.charAt(i84);
                        i31 = i83;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i83 = i31 | ((cCharAt10 & 8191) << i85);
                        i85 += 13;
                        i84 = i30;
                    }
                    iCharAt12 = i31 | (cCharAt10 << i85);
                    i28 = i30;
                } else {
                    i28 = i82;
                }
                int i86 = iCharAt12;
                int i87 = i79 - 51;
                int i88 = i28;
                if (i87 == 9 || i87 == 17) {
                    objArr2[dwd.m(i69, 3, 1)] = objArrZze[i6];
                    i29 = i81;
                    i6++;
                } else if (i87 != 12) {
                    i29 = i81;
                } else if (zzqeVar.zzc() == 1 || i81 != 0) {
                    objArr2[dwd.m(i69, 3, 1)] = objArrZze[i6];
                    i6++;
                    i29 = i81;
                } else {
                    i29 = 0;
                }
                int i89 = i86 + i86;
                Object obj = objArrZze[i89];
                int i90 = i29;
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i89] = fieldZzC2;
                }
                Object[] objArr3 = objArr2;
                int i91 = i6;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                int i92 = i89 + 1;
                Object obj2 = objArrZze[i92];
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i92] = fieldZzC3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzC3);
                i7 = i7;
                i23 = i91;
                i69 = i69;
                c = 55296;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i22 = iObjectFieldOffset3;
                i81 = i90;
                i18 = iCharAt10;
                i36 = i88;
                objArr = objArr3;
                i21 = 0;
            } else {
                Object[] objArr4 = objArr2;
                int i93 = i6 + 1;
                objArr = objArr4;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i6]);
                i18 = iCharAt10;
                if (i79 == 9 || i79 == 17) {
                    i7 = i7;
                    objArr[dwd.m(i69, 3, 1)] = fieldZzC4.getType();
                } else {
                    if (i79 != 27) {
                        if (i79 == 49) {
                            i27 = i6 + 2;
                            i25 = 3;
                            i26 = 1;
                        } else if (i79 == 12 || i79 == 30 || i79 == 44) {
                            i7 = i7;
                            if (zzqeVar.zzc() == 1 || i81 != 0) {
                                i27 = i6 + 2;
                                objArr[dwd.m(i69, 3, 1)] = objArrZze[i93];
                                i93 = i27;
                            } else {
                                i69 = i69;
                                i81 = 0;
                            }
                        } else if (i79 == 50) {
                            int i94 = i6 + 2;
                            i67++;
                            iArr[i67] = i69;
                            int i95 = i69 / 3;
                            int i96 = i95 + i95;
                            objArr[i96] = objArrZze[i93];
                            if (i81 != 0) {
                                i93 = i6 + 3;
                                objArr[i96 + 1] = objArrZze[i94];
                            } else {
                                i93 = i94;
                                i81 = 0;
                            }
                            i7 = i7;
                        } else {
                            i7 = i7;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i79 > 17) {
                            c = 55296;
                            i19 = i17;
                            i20 = 0;
                        } else {
                            int i97 = i17 + 1;
                            int iCharAt13 = strZzd.charAt(i17);
                            if (iCharAt13 >= 55296) {
                                int i98 = iCharAt13 & 8191;
                                int i99 = 13;
                                while (true) {
                                    i24 = i97 + 1;
                                    cCharAt9 = strZzd.charAt(i97);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i98 |= (cCharAt9 & 8191) << i99;
                                    i99 += 13;
                                    i97 = i24;
                                }
                                iCharAt13 = i98 | (cCharAt9 << i99);
                            } else {
                                i24 = i97;
                            }
                            int i100 = (iCharAt13 / 32) + i7 + i7;
                            Object obj3 = objArrZze[i100];
                            if (obj3 instanceof Field) {
                                fieldZzC = (Field) obj3;
                            } else {
                                fieldZzC = zzC(cls2, (String) obj3);
                                objArrZze[i100] = fieldZzC;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
                            i19 = i24;
                            c = 55296;
                        }
                        if (i79 >= 18 || i79 > 49) {
                            i21 = i20;
                            i22 = iObjectFieldOffset;
                            int i101 = i19;
                            i23 = i93;
                            i36 = i101;
                        } else {
                            int i102 = i68 + 1;
                            iArr[i68] = iObjectFieldOffset;
                            i21 = i20;
                            i22 = iObjectFieldOffset;
                            int i103 = i19;
                            i23 = i93;
                            i36 = i103;
                            i68 = i102;
                        }
                    } else {
                        i25 = 3;
                        i26 = 1;
                        i27 = i6 + 2;
                    }
                    objArr[dwd.m(i69, i25, i26)] = objArrZze[i93];
                    i93 = i27;
                }
                i69 = i69;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    c = 55296;
                    i19 = i17;
                    i20 = 0;
                } else {
                    c = 55296;
                    i19 = i17;
                    i20 = 0;
                }
                if (i79 >= 18) {
                    i21 = i20;
                    i22 = iObjectFieldOffset;
                    int i104 = i19;
                    i23 = i93;
                    i36 = i104;
                } else {
                    i21 = i20;
                    i22 = iObjectFieldOffset;
                    int i105 = i19;
                    i23 = i93;
                    i36 = i105;
                }
            }
            int i106 = i69 + 1;
            iArr3[i69] = i18;
            int i107 = i69 + 2;
            iArr3[i106] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i81 != 0 ? Integer.MIN_VALUE : 0) | (i79 << 20) | i22;
            iArr3[i107] = (i21 << 20) | iObjectFieldOffset2;
            i69 += 3;
            i6 = i23;
            length = i80;
            c2 = c;
            zzqeVar2 = zzqeVar;
            i7 = i7;
            objArr2 = objArr;
        }
        return new zzpv(iArr3, objArr2, i2, i4, zzqeVar2.zza(), false, iArr, i5, i65, zzpyVar, zzpfVar, zzqvVar, zznzVar, zzpnVar);
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzrc.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzrc.zzf(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzrc.zzf(obj, j)).intValue();
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final int zzr(int i) {
        return this.zzc[i + 2];
    }

    private final int zzs(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzt(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzu(int i) {
        return this.zzc[i + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzrc.zzf(obj, j)).longValue();
    }

    private final zzor zzw(int i) {
        int i2 = i / 3;
        return (zzor) this.zzd[i2 + i2 + 1];
    }

    private final zzqg zzx(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzqg zzqgVar = (zzqg) objArr[i3];
        if (zzqgVar != null) {
            return zzqgVar;
        }
        zzqg zzqgVarZzb = zzqc.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzqgVarZzb;
        return zzqgVarZzb;
    }

    private final Object zzy(Object obj, int i, Object obj2, zzqv zzqvVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzf = zzrc.zzf(obj, zzu(i) & 1048575);
        if (objZzf == null || zzw(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x03df  */
    /* JADX WARN: Code duplicated, block: B:206:0x0522  */
    /* JADX WARN: Code duplicated, block: B:90:0x0211  */
    @Override // com.google.android.recaptcha.internal.zzqg
    public final int zza(Object obj) {
        int i;
        int iZzA;
        int iZzB;
        int iZzA2;
        int iZzd;
        int iZzA3;
        int iZzh;
        int iZzA4;
        int size;
        int iZzl;
        int iZzA5;
        int iZzd2;
        boolean z;
        int iZzb;
        int iZzz;
        int iZzA6;
        int iZzA7;
        int size2;
        int iZzk;
        int iZzA8;
        int size3;
        int iZzi;
        int iZzA9;
        int i2;
        int iZze;
        int iZzA10;
        int iZzA11;
        int iZzA12;
        int iZzB2;
        zzpv<T> zzpvVar = this;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int iP = 0;
        while (i5 < zzpvVar.zzc.length) {
            int iZzu = zzpvVar.zzu(i5);
            int iZzt = zzt(iZzu);
            int[] iArr = zzpvVar.zzc;
            int i7 = iArr[i5];
            int i8 = iArr[i5 + 2];
            int i9 = i8 & i3;
            if (iZzt <= 17) {
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            int i10 = iZzu & i3;
            if (iZzt >= zzoe.zzJ.zza()) {
                zzoe.zzW.zza();
            }
            long j = i10;
            switch (iZzt) {
                case 0:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(i7 << 3, 8, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(i7 << 3, 4, iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 2:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzA = zzmw.zzA(i7 << 3);
                        iZzB = zzmw.zzB(j2);
                        iP += iZzB + iZzA;
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzA = zzmw.zzA(i7 << 3);
                        iZzB = zzmw.zzB(j3);
                        iP += iZzB + iZzA;
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 4:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzA = zzmw.zzA(i7 << 3);
                        iZzB = zzmw.zzB(j4);
                        iP += iZzB + iZzA;
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 5:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(i7 << 3, 8, iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(i7 << 3, 4, iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(i7 << 3, 1, iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzmn) {
                            iZzA2 = zzmw.zzA(i11);
                            iZzd = ((zzmn) object).zzd();
                            iZzA3 = zzmw.zzA(iZzd);
                            iP += iZzA3 + iZzd + iZzA2;
                        } else {
                            iZzA = zzmw.zzA(i11);
                            iZzB = zzmw.zzz((String) object);
                            iP += iZzB + iZzA;
                        }
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iZzh = zzqi.zzh(i7, unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                        iP += iZzh;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        zzmn zzmnVar = (zzmn) unsafe.getObject(obj, j);
                        iZzA2 = zzmw.zzA(i7 << 3);
                        iZzd = zzmnVar.zzd();
                        iZzA3 = zzmw.zzA(iZzd);
                        iP += iZzA3 + iZzd + iZzA2;
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(unsafe.getInt(obj, j), zzmw.zzA(i7 << 3), iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzA = zzmw.zzA(i7 << 3);
                        iZzB = zzmw.zzB(j5);
                        iP += iZzB + iZzA;
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(i7 << 3, 4, iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 14:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP = dwd.p(i7 << 3, 8, iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 15:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        int i12 = unsafe.getInt(obj, j);
                        iP = dwd.p((i12 >> 31) ^ (i12 + i12), zzmw.zzA(i7 << 3), iP);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzA = zzmw.zzA(i7 << 3);
                        iZzB = zzmw.zzB((j6 >> 63) ^ (j6 + j6));
                        iP += iZzB + iZzA;
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if (zzpvVar.zzO(obj, i5, i4, i6, i)) {
                        iP += zzmw.zzw(i7, (zzps) unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    iZzh = zzqi.zzd(i7, (List) unsafe.getObject(obj, j), false);
                    iP += iZzh;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 19:
                    iZzh = zzqi.zzb(i7, (List) unsafe.getObject(obj, j), false);
                    iP += iZzh;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zzqi.zza;
                    if (list.size() == 0) {
                        iZzA4 = 0;
                    } else {
                        iZzA4 = (zzmw.zzA(i7 << 3) * list.size()) + zzqi.zzg(list);
                    }
                    iP += iZzA4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i14 = zzqi.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzA4 = 0;
                    } else {
                        iZzl = zzqi.zzl(list2);
                        iZzA5 = zzmw.zzA(i7 << 3);
                        iZzA4 = (iZzA5 * size) + iZzl;
                    }
                    iP += iZzA4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i15 = zzqi.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzA4 = 0;
                    } else {
                        iZzl = zzqi.zzf(list3);
                        iZzA5 = zzmw.zzA(i7 << 3);
                        iZzA4 = (iZzA5 * size) + iZzl;
                    }
                    iP += iZzA4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    iZzd2 = zzqi.zzd(i7, (List) unsafe.getObject(obj, j), false);
                    iP += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    z = false;
                    iZzb = zzqi.zzb(i7, (List) unsafe.getObject(obj, j), false);
                    iP += iZzb;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i16 = zzqi.zza;
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzd2 = size4 * (zzmw.zzA(i7 << 3) + 1);
                    }
                    iP += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i17 = zzqi.zza;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iZzz = 0;
                    } else {
                        int iZzA13 = zzmw.zzA(i7 << 3) * size5;
                        if (list5 instanceof zzpe) {
                            zzpe zzpeVar = (zzpe) list5;
                            iZzz = iZzA13;
                            for (int i18 = 0; i18 < size5; i18++) {
                                Object objZzc = zzpeVar.zzc();
                                if (objZzc instanceof zzmn) {
                                    int iZzd3 = ((zzmn) objZzc).zzd();
                                    iZzz = dwd.p(iZzd3, iZzd3, iZzz);
                                } else {
                                    iZzz = zzmw.zzz((String) objZzc) + iZzz;
                                }
                            }
                        } else {
                            iZzz = iZzA13;
                            for (int i19 = 0; i19 < size5; i19++) {
                                Object obj2 = list5.get(i19);
                                if (obj2 instanceof zzmn) {
                                    int iZzd4 = ((zzmn) obj2).zzd();
                                    iZzz = dwd.p(iZzd4, iZzd4, iZzz);
                                } else {
                                    iZzz = zzmw.zzz((String) obj2) + iZzz;
                                }
                            }
                        }
                    }
                    iP += iZzz;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzqg zzqgVarZzx = zzpvVar.zzx(i5);
                    int i20 = zzqi.zza;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iZzA6 = 0;
                    } else {
                        iZzA6 = zzmw.zzA(i7 << 3) * size6;
                        for (int i21 = 0; i21 < size6; i21++) {
                            Object obj3 = list6.get(i21);
                            if (obj3 instanceof zzpd) {
                                int iZza = ((zzpd) obj3).zza();
                                iZzA6 = dwd.p(iZza, iZza, iZzA6);
                            } else {
                                iZzA6 = zzmw.zzy((zzps) obj3, zzqgVarZzx) + iZzA6;
                            }
                        }
                    }
                    iP += iZzA6;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i22 = zzqi.zza;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iZzA7 = 0;
                    } else {
                        iZzA7 = zzmw.zzA(i7 << 3) * size7;
                        for (int i23 = 0; i23 < list7.size(); i23++) {
                            int iZzd5 = ((zzmn) list7.get(i23)).zzd();
                            iZzA7 = dwd.p(iZzd5, iZzd5, iZzA7);
                        }
                    }
                    iP += iZzA7;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzqi.zza;
                    size2 = list8.size();
                    if (size2 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzk = zzqi.zzk(list8);
                        iZzA8 = zzmw.zzA(i7 << 3);
                        iZzd2 = iZzk + (iZzA8 * size2);
                    }
                    iP += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzqi.zza;
                    size2 = list9.size();
                    if (size2 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzk = zzqi.zza(list9);
                        iZzA8 = zzmw.zzA(i7 << 3);
                        iZzd2 = iZzk + (iZzA8 * size2);
                    }
                    iP += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 31:
                    iZzd2 = zzqi.zzb(i7, (List) unsafe.getObject(obj, j), false);
                    iP += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    z = false;
                    iZzb = zzqi.zzd(i7, (List) unsafe.getObject(obj, j), false);
                    iP += iZzb;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i26 = zzqi.zza;
                    size3 = list10.size();
                    if (size3 == 0) {
                        i2 = 0;
                    } else {
                        iZzi = zzqi.zzi(list10);
                        iZzA9 = zzmw.zzA(i7 << 3);
                        i2 = (iZzA9 * size3) + iZzi;
                    }
                    iP += i2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i27 = zzqi.zza;
                    size3 = list11.size();
                    if (size3 == 0) {
                        i2 = 0;
                    } else {
                        iZzi = zzqi.zzj(list11);
                        iZzA9 = zzmw.zzA(i7 << 3);
                        i2 = (iZzA9 * size3) + iZzi;
                    }
                    iP += i2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 35:
                    iZze = zzqi.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 36:
                    iZze = zzqi.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 37:
                    iZze = zzqi.zzg((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    iZze = zzqi.zzl((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 39:
                    iZze = zzqi.zzf((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 40:
                    iZze = zzqi.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 41:
                    iZze = zzqi.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i28 = zzqi.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    iZze = zzqi.zzk((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 44:
                    iZze = zzqi.zza((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 45:
                    iZze = zzqi.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    iZze = zzqi.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    iZze = zzqi.zzi((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 48:
                    iZze = zzqi.zzj((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzmw.zzA(i7 << 3);
                        iZzA11 = zzmw.zzA(iZze);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    zzqg zzqgVarZzx2 = zzpvVar.zzx(i5);
                    int i29 = zzqi.zza;
                    int size8 = list13.size();
                    if (size8 == 0) {
                        i2 = 0;
                    } else {
                        int iZzw = 0;
                        for (int i30 = 0; i30 < size8; i30++) {
                            iZzw += zzmw.zzw(i7, (zzps) list13.get(i30), zzqgVarZzx2);
                        }
                        i2 = iZzw;
                    }
                    iP += i2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 50:
                    zzpm zzpmVar = (zzpm) unsafe.getObject(obj, j);
                    if (!zzpmVar.isEmpty()) {
                        Iterator it = zzpmVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 51:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(i7 << 3, 8, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 52:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(i7 << 3, 4, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        long jZzv = zzv(obj, j);
                        iZzA12 = zzmw.zzA(i7 << 3);
                        iZzB2 = zzmw.zzB(jZzv);
                        iP += iZzB2 + iZzA12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 54:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        long jZzv2 = zzv(obj, j);
                        iZzA12 = zzmw.zzA(i7 << 3);
                        iZzB2 = zzmw.zzB(jZzv2);
                        iP += iZzB2 + iZzA12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 55:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        long jZzp = zzp(obj, j);
                        iZzA12 = zzmw.zzA(i7 << 3);
                        iZzB2 = zzmw.zzB(jZzp);
                        iP += iZzB2 + iZzA12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(i7 << 3, 8, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 57:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(i7 << 3, 4, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(i7 << 3, 1, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 59:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        int i31 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzmn) {
                            iZze = zzmw.zzA(i31);
                            iZzA10 = ((zzmn) object2).zzd();
                            iZzA11 = zzmw.zzA(iZzA10);
                            iP += iZzA11 + iZzA10 + iZze;
                        } else {
                            iZzA12 = zzmw.zzA(i31);
                            iZzB2 = zzmw.zzz((String) object2);
                            iP += iZzB2 + iZzA12;
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 60:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iZzd2 = zzqi.zzh(i7, unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                        iP += iZzd2;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 61:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        zzmn zzmnVar2 = (zzmn) unsafe.getObject(obj, j);
                        iZze = zzmw.zzA(i7 << 3);
                        iZzA10 = zzmnVar2.zzd();
                        iZzA11 = zzmw.zzA(iZzA10);
                        iP += iZzA11 + iZzA10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(zzp(obj, j), zzmw.zzA(i7 << 3), iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 63:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        long jZzp2 = zzp(obj, j);
                        iZzA12 = zzmw.zzA(i7 << 3);
                        iZzB2 = zzmw.zzB(jZzp2);
                        iP += iZzB2 + iZzA12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(i7 << 3, 4, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 65:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP = dwd.p(i7 << 3, 8, iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 66:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        int iZzp = zzp(obj, j);
                        iP = dwd.p((iZzp >> 31) ^ (iZzp + iZzp), zzmw.zzA(i7 << 3), iP);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 67:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        long jZzv3 = zzv(obj, j);
                        iZzA12 = zzmw.zzA(i7 << 3);
                        iZzB2 = zzmw.zzB((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        iP += iZzB2 + iZzA12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 68:
                    if (zzpvVar.zzR(obj, i7, i5)) {
                        iP += zzmw.zzw(i7, (zzps) unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                default:
                    i5 += 3;
                    i3 = 1048575;
                    break;
            }
        }
        int iZza2 = 0;
        int iZza3 = ((zzon) obj).zzc.zza() + iP;
        if (!zzpvVar.zzh) {
            return iZza3;
        }
        zzod zzodVar = ((zzok) obj).zzb;
        int iZzc = zzodVar.zza.zzc();
        int i32 = 0;
        while (true) {
            zzqo zzqoVar = zzodVar.zza;
            if (i32 >= iZzc) {
                for (Map.Entry entry2 : zzqoVar.zzd()) {
                    iZza2 += zzod.zza((zzoc) entry2.getKey(), entry2.getValue());
                }
                return iZza3 + iZza2;
            }
            Map.Entry entryZzg = zzqoVar.zzg(i32);
            iZza2 += zzod.zza((zzoc) ((zzqk) entryZzg).zza(), entryZzg.getValue());
            i32++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int iZzc;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int iZzu = zzu(i5);
            int[] iArr = this.zzc;
            int i6 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i7 = iArr[i5];
            long j = i6;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzrc.zza(obj, j));
                    byte[] bArr = zzov.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzrc.zzb(obj, j));
                    i4 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzrc.zzd(obj, j);
                    byte[] bArr2 = zzov.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzrc.zzd(obj, j);
                    byte[] bArr3 = zzov.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 4:
                    i = i4 * 53;
                    iZzc = zzrc.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzrc.zzd(obj, j);
                    byte[] bArr4 = zzov.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 6:
                    i = i4 * 53;
                    iZzc = zzrc.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzov.zza(zzrc.zzw(obj, j));
                    i4 = iFloatToIntBits + i2;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iFloatToIntBits = ((String) zzrc.zzf(obj, j)).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i3 = i4 * 53;
                    Object objZzf = zzrc.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i4 = i3 + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzrc.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i = i4 * 53;
                    iZzc = zzrc.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 12:
                    i = i4 * 53;
                    iZzc = zzrc.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 13:
                    i = i4 * 53;
                    iZzc = zzrc.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzrc.zzd(obj, j);
                    byte[] bArr5 = zzov.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 15:
                    i = i4 * 53;
                    iZzc = zzrc.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzrc.zzd(obj, j);
                    byte[] bArr6 = zzov.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 17:
                    i3 = i4 * 53;
                    Object objZzf2 = zzrc.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i4 = i3 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case 30:
                case 31:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzrc.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzrc.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        byte[] bArr7 = zzov.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 52:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr8 = zzov.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 54:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr9 = zzov.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 55:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 56:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr10 = zzov.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 57:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 58:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzov.zza(zzS(obj, j));
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 59:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = ((String) zzrc.zzf(obj, j)).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzrc.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzrc.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 63:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 64:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 65:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr11 = zzov.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 66:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 67:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr12 = zzov.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 68:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzrc.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
            }
        }
        int iHashCode2 = ((zzon) obj).zzc.hashCode() + (i4 * 53);
        return this.zzh ? (iHashCode2 * 53) + ((zzok) obj).zzb.zza.hashCode() : iHashCode2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36981. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, com.google.android.recaptcha.internal.zzmc r38) {
        /*
            Method dump skipped, instruction units count: 3698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzpv.zzc(java.lang.Object, byte[], int, int, int, com.google.android.recaptcha.internal.zzmc):int");
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final Object zze() {
        return ((zzon) this.zzg).zzv();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzon) {
                zzon zzonVar = (zzon) obj;
                zzonVar.zzJ(Integer.MAX_VALUE);
                zzonVar.zza = 0;
                zzonVar.zzH();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzu = zzu(i);
                int i2 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j = i2;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i)) {
                                    zzx(i).zzf(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                            case 30:
                            case 31:
                            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzou) zzrc.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzpm) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i], i)) {
                        zzx(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i)) {
                    zzx(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            int i2 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i)) {
                        zzrc.zzo(obj, j, zzrc.zza(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i)) {
                        zzrc.zzp(obj, j, zzrc.zzb(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i)) {
                        zzrc.zzr(obj, j, zzrc.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i)) {
                        zzrc.zzr(obj, j, zzrc.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i)) {
                        zzrc.zzq(obj, j, zzrc.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i)) {
                        zzrc.zzr(obj, j, zzrc.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i)) {
                        zzrc.zzq(obj, j, zzrc.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i)) {
                        zzrc.zzm(obj, j, zzrc.zzw(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i)) {
                        zzrc.zzs(obj, j, zzrc.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i);
                    break;
                case 10:
                    if (zzN(obj2, i)) {
                        zzrc.zzs(obj, j, zzrc.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i)) {
                        zzrc.zzq(obj, j, zzrc.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i)) {
                        zzrc.zzq(obj, j, zzrc.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i)) {
                        zzrc.zzq(obj, j, zzrc.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i)) {
                        zzrc.zzr(obj, j, zzrc.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i)) {
                        zzrc.zzq(obj, j, zzrc.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i)) {
                        zzrc.zzr(obj, j, zzrc.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case 30:
                case 31:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzou zzouVarZzd = (zzou) zzrc.zzf(obj, j);
                    zzou zzouVar = (zzou) zzrc.zzf(obj2, j);
                    int size = zzouVarZzd.size();
                    int size2 = zzouVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzouVarZzd.zzc()) {
                            zzouVarZzd = zzouVarZzd.zzd(size2 + size);
                        }
                        zzouVarZzd.addAll(zzouVar);
                    }
                    if (size > 0) {
                        zzouVar = zzouVarZzd;
                    }
                    zzrc.zzs(obj, j, zzouVar);
                    break;
                case 50:
                    int i4 = zzqi.zza;
                    zzrc.zzs(obj, j, zzpn.zzb(zzrc.zzf(obj, j), zzrc.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzR(obj2, i3, i)) {
                        zzrc.zzs(obj, j, zzrc.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 60:
                    zzF(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i3, i)) {
                        zzrc.zzs(obj, j, zzrc.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i);
                    break;
            }
        }
        zzqi.zzq(this.zzm, obj, obj2);
        if (this.zzh) {
            zzqi.zzp(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:229:0x0833 A[LOOP:2: B:227:0x082f->B:229:0x0833, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x0842  */
    /* JADX WARN: Code duplicated, block: B:239:0x0853 A[LOOP:3: B:237:0x084f->B:239:0x0853, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:241:0x0864  */
    /* JADX WARN: Code duplicated, block: B:244:0x0820 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x082d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0172  */
    /* JADX WARN: Code duplicated, block: B:65:0x0177 A[Catch: all -> 0x005d, TryCatch #12 {all -> 0x005d, blocks: (B:20:0x0054, B:24:0x0064, B:26:0x006c, B:27:0x0070, B:60:0x0166, B:68:0x0191, B:65:0x0177, B:67:0x017f, B:29:0x0076, B:30:0x0080, B:31:0x008a, B:32:0x0094, B:33:0x009e, B:34:0x00a5, B:35:0x00a6, B:36:0x00b0, B:37:0x00b6, B:39:0x00c0, B:41:0x00d5, B:42:0x00e2, B:43:0x00e7, B:44:0x00e8, B:46:0x00f2, B:48:0x0107, B:49:0x0114, B:50:0x0119, B:51:0x011a, B:52:0x011f, B:53:0x0128, B:54:0x0131, B:55:0x013a, B:56:0x0143, B:57:0x014c, B:58:0x0155, B:59:0x015e, B:70:0x019a, B:71:0x019d, B:73:0x01a0), top: B:255:0x0054 }] */
    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzh(Object obj, zzqf zzqfVar, zzny zznyVar) throws Throwable {
        Object obj2;
        zzpv<T> zzpvVar;
        Object obj3;
        int i;
        zzqv zzqvVar;
        Object obj4;
        zzqv zzqvVar2;
        Object obj5;
        Object objValueOf;
        int iOrdinal;
        Object objZze;
        int i2;
        Object obj6;
        zzpv<T> zzpvVar2 = this;
        zznyVar.getClass();
        zzD(obj);
        zzqv zzqvVar3 = zzpvVar2.zzm;
        Object objZza = null;
        zzod zzodVarZzi = null;
        while (true) {
            try {
                int iZzc = zzqfVar.zzc();
                int iZzq = zzpvVar2.zzq(iZzc);
                if (iZzq >= 0) {
                    obj5 = obj;
                    zzqvVar2 = zzqvVar3;
                    obj4 = objZza;
                    try {
                        int iZzu = zzpvVar2.zzu(iZzq);
                        try {
                            switch (zzt(iZzu)) {
                                case 0:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzo(obj5, iZzu & 1048575, zzqfVar.zza());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 1:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzp(obj5, iZzu & 1048575, zzqfVar.zzb());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 2:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzr(obj5, iZzu & 1048575, zzqfVar.zzl());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 3:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzr(obj5, iZzu & 1048575, zzqfVar.zzo());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 4:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzq(obj5, iZzu & 1048575, zzqfVar.zzg());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 5:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzr(obj5, iZzu & 1048575, zzqfVar.zzk());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 6:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzq(obj5, iZzu & 1048575, zzqfVar.zzf());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 7:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzm(obj5, iZzu & 1048575, zzqfVar.zzN());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 8:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzpvVar.zzG(obj5, iZzu, zzqfVar);
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 9:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzps zzpsVar = (zzps) zzpvVar.zzA(obj5, iZzq);
                                    zzqfVar.zzu(zzpsVar, zzpvVar.zzx(iZzq), zznyVar);
                                    zzpvVar.zzJ(obj5, iZzq, zzpsVar);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 10:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzs(obj5, iZzu & 1048575, zzqfVar.zzp());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 11:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzq(obj5, iZzu & 1048575, zzqfVar.zzj());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 12:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    int iZze = zzqfVar.zze();
                                    zzor zzorVarZzw = zzpvVar.zzw(iZzq);
                                    if (zzorVarZzw == null || zzorVarZzw.zza(iZze)) {
                                        zzrc.zzq(obj5, iZzu & 1048575, iZze);
                                        zzpvVar.zzH(obj5, iZzq);
                                        objZza = obj3;
                                    } else {
                                        objZza = zzqi.zzo(obj5, iZzc, iZze, obj3, zzqvVar3);
                                    }
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 13:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzq(obj5, iZzu & 1048575, zzqfVar.zzh());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 14:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzr(obj5, iZzu & 1048575, zzqfVar.zzm());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 15:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzq(obj5, iZzu & 1048575, zzqfVar.zzi());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 16:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzrc.zzr(obj5, iZzu & 1048575, zzqfVar.zzn());
                                    zzpvVar.zzH(obj5, iZzq);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 17:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzps zzpsVar2 = (zzps) zzpvVar.zzA(obj5, iZzq);
                                    zzqfVar.zzt(zzpsVar2, zzpvVar.zzx(iZzq), zznyVar);
                                    zzpvVar.zzJ(obj5, iZzq, zzpsVar2);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 18:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzx(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 19:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzB(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 20:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzE(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 21:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzM(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzD(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzA(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzz(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzv(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    if (zzM(iZzu)) {
                                        ((zzms) zzqfVar).zzK(zzpf.zza(obj5, iZzu & 1048575), true);
                                    } else {
                                        ((zzms) zzqfVar).zzK(zzpf.zza(obj5, iZzu & 1048575), false);
                                    }
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzF(zzpf.zza(obj5, iZzu & 1048575), zzpvVar.zzx(iZzq), zznyVar);
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzw(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzL(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 30:
                                    zzpvVar = zzpvVar2;
                                    List listZza = zzpf.zza(obj5, iZzu & 1048575);
                                    zzqfVar.zzy(listZza);
                                    objZza = zzqi.zzn(obj5, iZzc, listZza, zzpvVar.zzw(iZzq), obj4, zzqvVar2);
                                    zzqvVar3 = zzqvVar2;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 31:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzG(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzH(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 33:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzI(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 34:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzJ(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 35:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzx(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 36:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzB(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 37:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzE(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 38:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzM(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 39:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzD(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 40:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzA(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 41:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzz(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 42:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    zzqfVar.zzv(zzpf.zza(obj5, iZzu & 1048575));
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 43:
                                    zzpvVar = zzpvVar2;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar2;
                                    obj2 = obj5;
                                    try {
                                        zzqfVar.zzL(zzpf.zza(obj2, iZzu & 1048575));
                                        objZza = obj3;
                                    } catch (zzow unused) {
                                        objZza = obj3;
                                        if (objZza == null) {
                                            try {
                                                objZza = zzqvVar3.zza(obj2);
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        }
                                        if (!zzqvVar3.zzk(objZza, zzqfVar, 0)) {
                                            for (i2 = zzpvVar.zzk; i2 < zzpvVar.zzl; i2++) {
                                                zzpvVar.zzy(obj2, zzpvVar.zzj[i2], objZza, zzqvVar3, obj);
                                            }
                                            if (objZza != null) {
                                                zzqvVar3.zzj(obj2, objZza);
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objZza = obj3;
                                        i = zzpvVar.zzk;
                                        while (i < zzpvVar.zzl) {
                                            zzpvVar.zzy(obj2, zzpvVar.zzj[i], objZza, zzqvVar3, obj);
                                            i++;
                                            zzpvVar = this;
                                        }
                                        if (objZza != null) {
                                            zzqvVar3.zzj(obj2, objZza);
                                        }
                                        throw th;
                                    }
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 44:
                                    zzpvVar = zzpvVar2;
                                    List listZza2 = zzpf.zza(obj5, iZzu & 1048575);
                                    zzqfVar.zzy(listZza2);
                                    objZza = zzqi.zzn(obj5, iZzc, listZza2, zzpvVar.zzw(iZzq), obj4, zzqvVar2);
                                    zzqvVar3 = zzqvVar2;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 45:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzqfVar.zzG(zzpf.zza(obj6, iZzu & 1048575));
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 46:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzqfVar.zzH(zzpf.zza(obj6, iZzu & 1048575));
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 47:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzqfVar.zzI(zzpf.zza(obj6, iZzu & 1048575));
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 48:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzqfVar.zzJ(zzpf.zza(obj6, iZzu & 1048575));
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 49:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzqfVar.zzC(zzpf.zza(obj6, iZzu & 1048575), zzpvVar.zzx(iZzq), zznyVar);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 50:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    Object objZzz = zzpvVar.zzz(iZzq);
                                    long jZzu = zzpvVar.zzu(iZzq) & 1048575;
                                    Object objZzf = zzrc.zzf(obj6, jZzu);
                                    if (objZzf == null) {
                                        objZzf = zzpm.zza().zzb();
                                        zzrc.zzs(obj6, jZzu, objZzf);
                                    } else if (zzpn.zza(objZzf)) {
                                        Object objZzb = zzpm.zza().zzb();
                                        zzpn.zzb(objZzb, objZzf);
                                        zzrc.zzs(obj6, jZzu, objZzb);
                                        objZzf = objZzb;
                                    }
                                    throw null;
                                case 51:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Double.valueOf(zzqfVar.zza()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 52:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Float.valueOf(zzqfVar.zzb()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 53:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Long.valueOf(zzqfVar.zzl()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 54:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Long.valueOf(zzqfVar.zzo()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 55:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Integer.valueOf(zzqfVar.zzg()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 56:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Long.valueOf(zzqfVar.zzk()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 57:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Integer.valueOf(zzqfVar.zzf()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 58:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Boolean.valueOf(zzqfVar.zzN()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 59:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzpvVar.zzG(obj6, iZzu, zzqfVar);
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 60:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzps zzpsVar3 = (zzps) zzpvVar.zzB(obj6, iZzc, iZzq);
                                    zzqfVar.zzu(zzpsVar3, zzpvVar.zzx(iZzq), zznyVar);
                                    zzpvVar.zzK(obj6, iZzc, iZzq, zzpsVar3);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 61:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, zzqfVar.zzp());
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 62:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Integer.valueOf(zzqfVar.zzj()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 63:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    int iZze2 = zzqfVar.zze();
                                    zzor zzorVarZzw2 = zzpvVar.zzw(iZzq);
                                    if (zzorVarZzw2 != null && !zzorVarZzw2.zza(iZze2)) {
                                        objZza = zzqi.zzo(obj6, iZzc, iZze2, obj4, zzqvVar);
                                        zzqvVar3 = zzqvVar;
                                        zzpvVar2 = zzpvVar;
                                    }
                                    zzrc.zzs(obj6, iZzu & 1048575, Integer.valueOf(iZze2));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 64:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Integer.valueOf(zzqfVar.zzh()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 65:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Long.valueOf(zzqfVar.zzm()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 66:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Integer.valueOf(zzqfVar.zzi()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 67:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    zzrc.zzs(obj6, iZzu & 1048575, Long.valueOf(zzqfVar.zzn()));
                                    zzpvVar.zzI(obj6, iZzc, iZzq);
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    zzpvVar2 = zzpvVar;
                                    break;
                                case 68:
                                    zzpvVar = zzpvVar2;
                                    obj6 = obj5;
                                    zzqvVar = zzqvVar2;
                                    try {
                                        zzps zzpsVar4 = (zzps) zzpvVar.zzB(obj6, iZzc, iZzq);
                                        zzqfVar.zzt(zzpsVar4, zzpvVar.zzx(iZzq), zznyVar);
                                        zzpvVar.zzK(obj6, iZzc, iZzq, zzpsVar4);
                                        obj3 = obj4;
                                        zzqvVar3 = zzqvVar;
                                        objZza = obj3;
                                    } catch (zzow unused2) {
                                        obj2 = obj6;
                                        obj3 = obj4;
                                        zzqvVar3 = zzqvVar;
                                        objZza = obj3;
                                        if (objZza == null) {
                                            objZza = zzqvVar3.zza(obj2);
                                        }
                                        if (!zzqvVar3.zzk(objZza, zzqfVar, 0)) {
                                            while (i2 < zzpvVar.zzl) {
                                                zzpvVar.zzy(obj2, zzpvVar.zzj[i2], objZza, zzqvVar3, obj);
                                            }
                                            if (objZza != null) {
                                                zzqvVar3.zzj(obj2, objZza);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = obj6;
                                        obj3 = obj4;
                                        zzqvVar3 = zzqvVar;
                                        objZza = obj3;
                                        i = zzpvVar.zzk;
                                        while (i < zzpvVar.zzl) {
                                            zzpvVar.zzy(obj2, zzpvVar.zzj[i], objZza, zzqvVar3, obj);
                                            i++;
                                            zzpvVar = this;
                                        }
                                        if (objZza != null) {
                                            zzqvVar3.zzj(obj2, objZza);
                                        }
                                        throw th;
                                    }
                                    zzpvVar2 = zzpvVar;
                                    break;
                                default:
                                    objZza = obj4 == null ? zzqvVar2.zza(obj5) : obj4;
                                    try {
                                        if (zzqvVar2.zzk(objZza, zzqfVar, 0)) {
                                            zzpvVar = zzpvVar2;
                                            zzqvVar = zzqvVar2;
                                            zzqvVar3 = zzqvVar;
                                            zzpvVar2 = zzpvVar;
                                        } else {
                                            int i3 = zzpvVar2.zzk;
                                            while (i3 < zzpvVar2.zzl) {
                                                zzqv zzqvVar4 = zzqvVar2;
                                                zzpvVar2.zzy(obj, zzpvVar2.zzj[i3], objZza, zzqvVar4, obj);
                                                i3++;
                                                obj5 = obj;
                                                zzpvVar2 = zzpvVar2;
                                                zzqvVar2 = zzqvVar4;
                                            }
                                            obj2 = obj5;
                                            zzqvVar3 = zzqvVar2;
                                        }
                                    } catch (zzow unused3) {
                                        zzpvVar = zzpvVar2;
                                        obj2 = obj5;
                                        zzqvVar3 = zzqvVar2;
                                        if (objZza == null) {
                                            objZza = zzqvVar3.zza(obj2);
                                        }
                                        if (!zzqvVar3.zzk(objZza, zzqfVar, 0)) {
                                            while (i2 < zzpvVar.zzl) {
                                                zzpvVar.zzy(obj2, zzpvVar.zzj[i2], objZza, zzqvVar3, obj);
                                            }
                                            if (objZza != null) {
                                                zzqvVar3.zzj(obj2, objZza);
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        zzpvVar = zzpvVar2;
                                        obj2 = obj5;
                                        zzqvVar3 = zzqvVar2;
                                    }
                                    break;
                            }
                        } catch (zzow unused4) {
                            zzpvVar = zzpvVar2;
                            obj3 = obj4;
                            zzqvVar3 = zzqvVar2;
                            obj2 = obj5;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        zzqv zzqvVar5 = zzqvVar2;
                        zzpvVar = zzpvVar2;
                        obj3 = obj4;
                        zzqvVar3 = zzqvVar5;
                        obj2 = obj5;
                        objZza = obj3;
                        i = zzpvVar.zzk;
                        while (i < zzpvVar.zzl) {
                            zzpvVar.zzy(obj2, zzpvVar.zzj[i], objZza, zzqvVar3, obj);
                            i++;
                            zzpvVar = this;
                        }
                        if (objZza != null) {
                            zzqvVar3.zzj(obj2, objZza);
                        }
                        throw th;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    int i4 = zzpvVar2.zzk;
                    while (i4 < zzpvVar2.zzl) {
                        zzpvVar2.zzy(obj, zzpvVar2.zzj[i4], objZza, zzqvVar3, obj);
                        i4++;
                        zzqvVar3 = zzqvVar3;
                    }
                    obj2 = obj;
                    zzqvVar3 = zzqvVar3;
                } else {
                    Object obj7 = obj;
                    zzqvVar = zzqvVar3;
                    obj4 = objZza;
                    try {
                        zzom zzomVarZza = !zzpvVar2.zzh ? null : zznyVar.zza(zzpvVar2.zzg, iZzc);
                        if (zzomVarZza != null) {
                            if (zzodVarZzi == null) {
                                try {
                                    zzodVarZzi = ((zzok) obj7).zzi();
                                } catch (Throwable th6) {
                                    th = th6;
                                    zzpvVar = zzpvVar2;
                                    obj2 = obj7;
                                    obj3 = obj4;
                                    zzqvVar3 = zzqvVar;
                                    objZza = obj3;
                                    i = zzpvVar.zzk;
                                    while (i < zzpvVar.zzl) {
                                        zzpvVar.zzy(obj2, zzpvVar.zzj[i], objZza, zzqvVar3, obj);
                                        i++;
                                        zzpvVar = this;
                                    }
                                    if (objZza != null) {
                                        zzqvVar3.zzj(obj2, objZza);
                                    }
                                    throw th;
                                }
                            }
                            zzol zzolVar = zzomVarZza.zza;
                            zzrg zzrgVar = zzrg.zzn;
                            zzrg zzrgVar2 = zzolVar.zzb;
                            if (zzrgVar2 == zzrgVar) {
                                zzqfVar.zzg();
                                throw null;
                            }
                            switch (zzrgVar2.ordinal()) {
                                case 0:
                                    objValueOf = Double.valueOf(zzqfVar.zza());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if ((iOrdinal != 9 || iOrdinal == 10) && (objZze = zzodVarZzi.zze(zzomVarZza.zza)) != null) {
                                        byte[] bArr = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 1:
                                    objValueOf = Float.valueOf(zzqfVar.zzb());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr2 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr3 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 2:
                                    objValueOf = Long.valueOf(zzqfVar.zzl());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr4 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr5 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 3:
                                    objValueOf = Long.valueOf(zzqfVar.zzo());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr6 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr7 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 4:
                                    objValueOf = Integer.valueOf(zzqfVar.zzg());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr8 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr9 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 5:
                                    objValueOf = Long.valueOf(zzqfVar.zzk());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr10 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr11 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 6:
                                    objValueOf = Integer.valueOf(zzqfVar.zzf());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr12 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr13 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 7:
                                    objValueOf = Boolean.valueOf(zzqfVar.zzN());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr14 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr15 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 8:
                                    objValueOf = zzqfVar.zzr();
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr16 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr17 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 9:
                                    Object objZze2 = zzodVarZzi.zze(zzomVarZza.zza);
                                    if (!(objZze2 instanceof zzon)) {
                                        throw null;
                                    }
                                    zzqg zzqgVarZzb = zzqc.zza().zzb(objZze2.getClass());
                                    if (!((zzon) objZze2).zzL()) {
                                        Object objZze3 = zzqgVarZzb.zze();
                                        zzqgVarZzb.zzg(objZze3, objZze2);
                                        zzodVarZzi.zzi(zzomVarZza.zza, objZze3);
                                        objZze2 = objZze3;
                                    }
                                    zzqfVar.zzt(objZze2, zzqgVarZzb, zznyVar);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                    break;
                                case 10:
                                    Object objZze4 = zzodVarZzi.zze(zzomVarZza.zza);
                                    if (!(objZze4 instanceof zzon)) {
                                        throw null;
                                    }
                                    zzqg zzqgVarZzb2 = zzqc.zza().zzb(objZze4.getClass());
                                    if (!((zzon) objZze4).zzL()) {
                                        Object objZze5 = zzqgVarZzb2.zze();
                                        zzqgVarZzb2.zzg(objZze5, objZze4);
                                        zzodVarZzi.zzi(zzomVarZza.zza, objZze5);
                                        objZze4 = objZze5;
                                    }
                                    zzqfVar.zzu(objZze4, zzqgVarZzb2, zznyVar);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                    break;
                                case 11:
                                    objValueOf = zzqfVar.zzp();
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr18 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr19 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 12:
                                    objValueOf = Integer.valueOf(zzqfVar.zzj());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr110 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr111 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 13:
                                    throw new IllegalStateException("Shouldn't reach here.");
                                case 14:
                                    objValueOf = Integer.valueOf(zzqfVar.zzh());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr112 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr113 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 15:
                                    objValueOf = Long.valueOf(zzqfVar.zzm());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr114 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr115 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 16:
                                    objValueOf = Integer.valueOf(zzqfVar.zzi());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr116 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr117 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                case 17:
                                    objValueOf = Long.valueOf(zzqfVar.zzn());
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr118 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr119 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                                default:
                                    objValueOf = null;
                                    iOrdinal = zzomVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr1110 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    } else {
                                        byte[] bArr1111 = zzov.zzb;
                                        objValueOf = ((zzps) objZze).zzae().zzc((zzps) objValueOf).zzl();
                                    }
                                    zzodVarZzi.zzi(zzomVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    zzqvVar3 = zzqvVar;
                                    break;
                            }
                        } else {
                            objZza = obj4 == null ? zzqvVar.zza(obj7) : obj4;
                            try {
                                if (zzqvVar.zzk(objZza, zzqfVar, 0)) {
                                    zzqvVar3 = zzqvVar;
                                } else {
                                    int i5 = zzpvVar2.zzk;
                                    while (i5 < zzpvVar2.zzl) {
                                        zzqv zzqvVar6 = zzqvVar;
                                        Object obj8 = obj7;
                                        zzpvVar2.zzy(obj8, zzpvVar2.zzj[i5], objZza, zzqvVar6, obj);
                                        i5++;
                                        obj7 = obj8;
                                        zzqvVar = zzqvVar6;
                                    }
                                    zzqvVar2 = zzqvVar;
                                    obj2 = obj7;
                                    zzqvVar3 = zzqvVar2;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                obj2 = obj7;
                                zzqvVar3 = zzqvVar;
                                zzpvVar = zzpvVar2;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        zzqvVar2 = zzqvVar;
                        obj5 = obj7;
                        zzqv zzqvVar7 = zzqvVar2;
                        zzpvVar = zzpvVar2;
                        obj3 = obj4;
                        zzqvVar3 = zzqvVar7;
                        obj2 = obj5;
                        objZza = obj3;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                obj2 = obj;
                zzpvVar = zzpvVar2;
                obj3 = objZza;
            }
            i = zzpvVar.zzk;
            while (i < zzpvVar.zzl) {
                zzpvVar.zzy(obj2, zzpvVar.zzj[i], objZza, zzqvVar3, obj);
                i++;
                zzpvVar = this;
            }
            if (objZza != null) {
                zzqvVar3.zzj(obj2, objZza);
            }
            throw th;
        }
        if (objZza != null) {
            zzqvVar3.zzj(obj2, objZza);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzmc zzmcVar) {
        zzc(obj, bArr, i, i2, 0, zzmcVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzj(Object obj, zzri zzriVar) {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        int i4;
        zzpv<T> zzpvVar = this;
        if (zzpvVar.zzh) {
            zzod zzodVar = ((zzok) obj).zzb;
            if (zzodVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzodVar.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = zzpvVar.zzc;
        Unsafe unsafe = zzb;
        int i5 = 0;
        int i6 = 1048575;
        int i7 = 0;
        while (i5 < iArr.length) {
            int iZzu = zzpvVar.zzu(i5);
            int[] iArr2 = zzpvVar.zzc;
            int iZzt = zzt(iZzu);
            int i8 = iArr2[i5];
            if (iZzt <= 17) {
                int i9 = iArr2[i5 + 2];
                int i10 = i9 & 1048575;
                if (i10 != i6) {
                    i = 1;
                    i7 = i10 == 1048575 ? 0 : unsafe.getInt(obj, i10);
                    i6 = i10;
                } else {
                    i = 1;
                }
                i2 = i6;
                i3 = i7;
                i4 = i << (i9 >>> 20);
            } else {
                i = 1;
                i2 = i6;
                i3 = i7;
                i4 = 0;
            }
            while (entry != null && ((zzol) entry.getKey()).zza <= i8) {
                zzpvVar.zzn.zzb(zzriVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzf(i8, zzrc.zza(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 1:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzo(i8, zzrc.zzb(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 2:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzt(i8, unsafe.getLong(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 3:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzK(i8, unsafe.getLong(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 4:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzr(i8, unsafe.getInt(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 5:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzm(i8, unsafe.getLong(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 6:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzk(i8, unsafe.getInt(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 7:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzb(i8, zzrc.zzw(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 8:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzT(i8, unsafe.getObject(obj, j), zzriVar);
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 9:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzv(i8, unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 10:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzd(i8, (zzmn) unsafe.getObject(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 11:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzI(i8, unsafe.getInt(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 12:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzi(i8, unsafe.getInt(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 13:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzx(i8, unsafe.getInt(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 14:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzz(i8, unsafe.getLong(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 15:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzB(i8, unsafe.getInt(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 16:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzD(i8, unsafe.getLong(obj, j));
                    }
                    zzpvVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 17:
                    if (zzpvVar.zzO(obj, i5, i2, i3, i4)) {
                        zzriVar.zzq(i8, unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 18:
                    zzqi.zzs(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 19:
                    zzqi.zzw(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 20:
                    zzqi.zzy(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 21:
                    zzqi.zzE(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    zzqi.zzx(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    zzqi.zzv(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    zzqi.zzu(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    zzqi.zzr(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    int i11 = zzpvVar.zzc[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zzqi.zza;
                    if (list != null && !list.isEmpty()) {
                        zzriVar.zzH(i11, list);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    int i13 = zzpvVar.zzc[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzqg zzqgVarZzx = zzpvVar.zzx(i5);
                    int i14 = zzqi.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzmx) zzriVar).zzv(i13, list2.get(i15), zzqgVarZzx);
                        }
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    int i16 = zzpvVar.zzc[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zzqi.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzriVar.zze(i16, list3);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    zzqi.zzD(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 30:
                    zzqi.zzt(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 31:
                    zzqi.zzz(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    zzqi.zzA(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 33:
                    zzqi.zzB(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 34:
                    zzqi.zzC(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 35:
                    zzqi.zzs(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 36:
                    zzqi.zzw(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 37:
                    zzqi.zzy(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 38:
                    zzqi.zzE(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 39:
                    zzqi.zzx(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 40:
                    zzqi.zzv(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 41:
                    zzqi.zzu(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 42:
                    zzqi.zzr(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 43:
                    zzqi.zzD(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 44:
                    zzqi.zzt(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 45:
                    zzqi.zzz(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 46:
                    zzqi.zzA(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 47:
                    zzqi.zzB(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 48:
                    zzqi.zzC(zzpvVar.zzc[i5], (List) unsafe.getObject(obj, j), zzriVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 49:
                    int i18 = zzpvVar.zzc[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzqg zzqgVarZzx2 = zzpvVar.zzx(i5);
                    int i19 = zzqi.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzmx) zzriVar).zzq(i18, list4.get(i20), zzqgVarZzx2);
                        }
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 51:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzf(i8, zzn(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 52:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzo(i8, zzo(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 53:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzt(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 54:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzK(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 55:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzr(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 56:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzm(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 57:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzk(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 58:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzb(i8, zzS(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 59:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzT(i8, unsafe.getObject(obj, j), zzriVar);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 60:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzv(i8, unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 61:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzd(i8, (zzmn) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 62:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzI(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 63:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzi(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 64:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzx(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 65:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzz(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 66:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzB(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 67:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzD(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 68:
                    if (zzpvVar.zzR(obj, i8, i5)) {
                        zzriVar.zzq(i8, unsafe.getObject(obj, j), zzpvVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                default:
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            zzpvVar.zzn.zzb(zzriVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((zzon) obj).zzc.zzl(zzriVar);
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzF;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i) || Double.doubleToLongBits(zzrc.zza(obj, j)) != Double.doubleToLongBits(zzrc.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i) || Float.floatToIntBits(zzrc.zzb(obj, j)) != Float.floatToIntBits(zzrc.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i) || zzrc.zzd(obj, j) != zzrc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i) || zzrc.zzd(obj, j) != zzrc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i) || zzrc.zzc(obj, j) != zzrc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i) || zzrc.zzd(obj, j) != zzrc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i) || zzrc.zzc(obj, j) != zzrc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i) || zzrc.zzw(obj, j) != zzrc.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i) || !zzqi.zzF(zzrc.zzf(obj, j), zzrc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i) || !zzqi.zzF(zzrc.zzf(obj, j), zzrc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i) || !zzqi.zzF(zzrc.zzf(obj, j), zzrc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i) || zzrc.zzc(obj, j) != zzrc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i) || zzrc.zzc(obj, j) != zzrc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i) || zzrc.zzc(obj, j) != zzrc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i) || zzrc.zzd(obj, j) != zzrc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i) || zzrc.zzc(obj, j) != zzrc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i) || zzrc.zzd(obj, j) != zzrc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i) || !zzqi.zzF(zzrc.zzf(obj, j), zzrc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case 30:
                case 31:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzF = zzqi.zzF(zzrc.zzf(obj, j), zzrc.zzf(obj2, j));
                    break;
                case 50:
                    zZzF = zzqi.zzF(zzrc.zzf(obj, j), zzrc.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzr = zzr(i) & 1048575;
                    if (zzrc.zzc(obj, jZzr) != zzrc.zzc(obj2, jZzr) || !zzqi.zzF(zzrc.zzf(obj, j), zzrc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzF) {
                return false;
            }
        }
        if (!((zzon) obj).zzc.equals(((zzon) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzok) obj).zzb.equals(((zzok) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzqg
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzqg zzqgVarZzx;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i4];
            int i8 = iArr2[i7];
            int iZzu = this.zzu(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i6;
                i2 = i5;
            }
            zzpv<T> zzpvVar = this;
            Object obj2 = obj;
            if ((268435456 & iZzu) != 0 && !zzpvVar.zzO(obj2, i7, i, i2, i11)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzpvVar.zzO(obj2, i7, i, i2, i11) && !zzP(obj2, iZzu, zzpvVar.zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzrc.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzqgVarZzx = zzpvVar.zzx(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzqgVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzpvVar.zzR(obj2, i8, i7) && !zzP(obj2, iZzu, zzpvVar.zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzrc.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzqgVarZzx = zzpvVar.zzx(i7);
                    while (i3 < list.size()) {
                        if (!zzqgVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzpm) zzrc.zzf(obj2, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i4++;
            this = zzpvVar;
            obj = obj2;
            i6 = i;
            i5 = i2;
        }
        return !this.zzh || ((zzok) obj).zzb.zzk();
    }
}
