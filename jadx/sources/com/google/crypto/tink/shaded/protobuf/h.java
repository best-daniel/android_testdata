package com.google.crypto.tink.shaded.protobuf;

import com.stytch.sdk.common.ConstantsKt;
import defpackage.ax0;
import defpackage.c51;
import defpackage.cu2;
import defpackage.e40;
import defpackage.fjc;
import defpackage.fp7;
import defpackage.g8a;
import defpackage.gjc;
import defpackage.hc7;
import defpackage.hh3;
import defpackage.hy4;
import defpackage.ia6;
import defpackage.ih1;
import defpackage.ip7;
import defpackage.jv4;
import defpackage.ke9;
import defpackage.lb8;
import defpackage.m25;
import defpackage.mk7;
import defpackage.nv4;
import defpackage.oq3;
import defpackage.p2;
import defpackage.pl9;
import defpackage.qq6;
import defpackage.rb6;
import defpackage.s16;
import defpackage.tpd;
import defpackage.u57;
import defpackage.ub6;
import defpackage.w94;
import defpackage.y3;
import defpackage.yn7;
import defpackage.zaa;
import defpackage.zd8;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements zaa {
    public static final int[] o = new int[0];
    public static final Unsafe p;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final a e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final zd8 k;
    public final u57 l;
    public final k m;
    public final ip7 n;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new p2(1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        p = unsafe;
    }

    public h(int[] iArr, Object[] objArr, int i, int i2, a aVar, boolean z, int[] iArr2, int i3, int i4, zd8 zd8Var, u57 u57Var, k kVar, nv4 nv4Var, ip7 ip7Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = aVar instanceof f;
        this.g = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = zd8Var;
        this.l = u57Var;
        this.m = kVar;
        this.e = aVar;
        this.n = ip7Var;
    }

    public static int A(Object obj, long j) {
        return ((Integer) gjc.j(obj, j)).intValue();
    }

    public static long B(Object obj, long j) {
        return ((Long) gjc.j(obj, j)).longValue();
    }

    public static Field K(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbR = hh3.r("Field ", str, " for ");
            sbR.append(cls.getName());
            sbR.append(" not found. Known fields are ");
            sbR.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbR.toString());
        }
    }

    public static int Q(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void S(int i, Object obj, yn7 yn7Var) throws CodedOutputStream$OutOfSpaceException {
        if (!(obj instanceof String)) {
            yn7Var.N(i, (c51) obj);
            return;
        }
        String str = (String) obj;
        e eVar = (e) yn7Var.b;
        eVar.p(i, 2);
        int i2 = eVar.c;
        byte[] bArr = eVar.b;
        int i3 = eVar.d;
        try {
            int i4 = e.i(str.length() * 3);
            int i5 = e.i(str.length());
            if (i5 != i4) {
                eVar.q(o.a(str));
                int i6 = eVar.d;
                eVar.d = o.a.b(str, bArr, i6, i2 - i6);
                return;
            }
            int i7 = i3 + i5;
            eVar.d = i7;
            int iB = o.a.b(str, bArr, i7, i2 - i7);
            eVar.d = i3;
            eVar.q((iB - i3) - i5);
            eVar.d = iB;
        } catch (Utf8$UnpairedSurrogateException e) {
            eVar.d = i3;
            e.e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(ub6.a);
            try {
                eVar.q(bytes.length);
                eVar.l(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (IndexOutOfBoundsException e3) {
            throw new CodedOutputStream$OutOfSpaceException(e3);
        }
    }

    public static void l(Object obj) {
        if (r(obj)) {
            return;
        }
        oq3.n(ih1.h(obj, "Mutating immutable message: "));
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof f) {
            return ((f) obj).o();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0321  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a8  */
    public static h y(pl9 pl9Var, zd8 zd8Var, u57 u57Var, k kVar, nv4 nv4Var, ip7 ip7Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        Object[] objArr;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i15;
        int i16;
        int i17;
        Field fieldK;
        int i18;
        char cCharAt9;
        int i19;
        Field fieldK2;
        Field fieldK3;
        int i20;
        char cCharAt10;
        int i21;
        int i22;
        char cCharAt11;
        int i23;
        int i24;
        char cCharAt12;
        int i25;
        int i26;
        char cCharAt13;
        if (!(pl9Var instanceof pl9)) {
            lb8.a();
            return null;
        }
        int i27 = 0;
        boolean z = (pl9Var.d & 1) != 1;
        String str = pl9Var.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (str.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt4 = str.charAt(i);
        if (iCharAt4 >= 55296) {
            int i30 = iCharAt4 & 8191;
            int i31 = 13;
            while (true) {
                i26 = i29 + 1;
                cCharAt13 = str.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i26;
            }
            iCharAt4 = i30 | (cCharAt13 << i31);
            i29 = i26;
        }
        if (iCharAt4 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            iCharAt3 = 0;
            iArr = o;
            i3 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt5 = str.charAt(i29);
            if (iCharAt5 >= 55296) {
                int i33 = iCharAt5 & 8191;
                int i34 = 13;
                while (true) {
                    i12 = i32 + 1;
                    cCharAt8 = str.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i12;
                }
                iCharAt5 = i33 | (cCharAt8 << i34);
                i32 = i12;
            }
            int i35 = i32 + 1;
            int iCharAt6 = str.charAt(i32);
            if (iCharAt6 >= 55296) {
                int i36 = iCharAt6 & 8191;
                int i37 = 13;
                while (true) {
                    i11 = i35 + 1;
                    cCharAt7 = str.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i11;
                }
                iCharAt6 = i36 | (cCharAt7 << i37);
                i35 = i11;
            }
            int i38 = i35 + 1;
            int iCharAt7 = str.charAt(i35);
            if (iCharAt7 >= 55296) {
                int i39 = iCharAt7 & 8191;
                int i40 = 13;
                while (true) {
                    i10 = i38 + 1;
                    cCharAt6 = str.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i10;
                }
                iCharAt7 = i39 | (cCharAt6 << i40);
                i38 = i10;
            }
            int i41 = i38 + 1;
            int iCharAt8 = str.charAt(i38);
            if (iCharAt8 >= 55296) {
                int i42 = iCharAt8 & 8191;
                int i43 = 13;
                while (true) {
                    i9 = i41 + 1;
                    cCharAt5 = str.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i9;
                }
                iCharAt8 = i42 | (cCharAt5 << i43);
                i41 = i9;
            }
            int i44 = i41 + 1;
            iCharAt = str.charAt(i41);
            if (iCharAt >= 55296) {
                int i45 = iCharAt & 8191;
                int i46 = 13;
                while (true) {
                    i8 = i44 + 1;
                    cCharAt4 = str.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i8;
                }
                iCharAt = i45 | (cCharAt4 << i46);
                i44 = i8;
            }
            int i47 = i44 + 1;
            iCharAt2 = str.charAt(i44);
            if (iCharAt2 >= 55296) {
                int i48 = iCharAt2 & 8191;
                int i49 = 13;
                while (true) {
                    i7 = i47 + 1;
                    cCharAt3 = str.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i7;
                }
                iCharAt2 = i48 | (cCharAt3 << i49);
                i47 = i7;
            }
            int i50 = i47 + 1;
            int iCharAt9 = str.charAt(i47);
            if (iCharAt9 >= 55296) {
                int i51 = iCharAt9 & 8191;
                int i52 = 13;
                while (true) {
                    i6 = i50 + 1;
                    cCharAt2 = str.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i6;
                }
                iCharAt9 = i51 | (cCharAt2 << i52);
                i50 = i6;
            }
            int i53 = i50 + 1;
            iCharAt3 = str.charAt(i50);
            if (iCharAt3 >= 55296) {
                int i54 = iCharAt3 & 8191;
                int i55 = i53;
                int i56 = 13;
                while (true) {
                    i5 = i55 + 1;
                    cCharAt = str.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i56;
                    i56 += 13;
                    i55 = i5;
                }
                iCharAt3 = i54 | (cCharAt << i56);
                i53 = i5;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt9];
            i2 = (iCharAt5 * 2) + iCharAt6;
            i3 = iCharAt7;
            i4 = iCharAt8;
            iArr = iArr2;
            i27 = iCharAt5;
            i29 = i53;
        }
        Object[] objArr2 = pl9Var.c;
        Class<?> cls = pl9Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        int i57 = i27;
        Object[] objArr3 = new Object[iCharAt * 2];
        int i58 = iCharAt2 + iCharAt3;
        int i59 = i58;
        int i60 = iCharAt3;
        int i61 = 0;
        int i62 = 0;
        while (i29 < length) {
            int i63 = i29 + 1;
            int iCharAt10 = str.charAt(i29);
            int i64 = length;
            if (iCharAt10 >= 55296) {
                int i65 = iCharAt10 & 8191;
                int i66 = i63;
                int i67 = 13;
                while (true) {
                    i24 = i66 + 1;
                    cCharAt12 = str.charAt(i66);
                    i25 = i65;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i65 = i25 | ((cCharAt12 & 8191) << i67);
                    i67 += 13;
                    i66 = i24;
                }
                iCharAt10 = i25 | (cCharAt12 << i67);
                i13 = i24;
            } else {
                i13 = i63;
            }
            int i68 = i13 + 1;
            int iCharAt11 = str.charAt(i13);
            int i69 = iCharAt10;
            if (iCharAt11 >= 55296) {
                int i70 = iCharAt11 & 8191;
                int i71 = i68;
                int i72 = 13;
                while (true) {
                    i22 = i71 + 1;
                    cCharAt11 = str.charAt(i71);
                    i23 = i70;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i70 = i23 | ((cCharAt11 & 8191) << i72);
                    i72 += 13;
                    i71 = i22;
                }
                iCharAt11 = i23 | (cCharAt11 << i72);
                i14 = i22;
            } else {
                i14 = i68;
            }
            int[] iArr4 = iArr3;
            int i73 = iCharAt11 & 255;
            int i74 = i3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i62] = i61;
                i62++;
            }
            Unsafe unsafe = p;
            int i75 = i4;
            if (i73 >= 51) {
                int i76 = i14 + 1;
                int iCharAt12 = str.charAt(i14);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i20 = i78 + 1;
                        cCharAt10 = str.charAt(i78);
                        i21 = i77;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 = i21 | ((cCharAt10 & 8191) << i79);
                        i79 += 13;
                        i78 = i20;
                    }
                    iCharAt12 = i21 | (cCharAt10 << i79);
                    i19 = i20;
                } else {
                    i19 = i76;
                }
                int i80 = iCharAt12;
                int i81 = i73 - 51;
                int i82 = i19;
                if (i81 == 9 || i81 == 17) {
                    objArr = objArr2;
                    objArr3[qq6.q(i61, 3, 2, 1)] = objArr[i2];
                    i2++;
                } else if (i81 != 12 || z) {
                    objArr = objArr2;
                } else {
                    objArr = objArr2;
                    objArr3[qq6.q(i61, 3, 2, 1)] = objArr[i2];
                    i2++;
                }
                int i83 = i80 * 2;
                Object obj = objArr[i83];
                if (obj instanceof Field) {
                    fieldK2 = (Field) obj;
                } else {
                    fieldK2 = K(cls, (String) obj);
                    objArr[i83] = fieldK2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldK2);
                int i84 = i83 + 1;
                Object obj2 = objArr[i84];
                if (obj2 instanceof Field) {
                    fieldK3 = (Field) obj2;
                } else {
                    fieldK3 = K(cls, (String) obj2);
                    objArr[i84] = fieldK3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldK3);
                i17 = iObjectFieldOffset3;
                z = z;
                iArr = iArr;
                i15 = i82;
                i16 = 0;
            } else {
                objArr = objArr2;
                int i85 = i2 + 1;
                Field fieldK4 = K(cls, (String) objArr[i2]);
                if (i73 == 9 || i73 == 17) {
                    objArr3[qq6.q(i61, 3, 2, 1)] = fieldK4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        z = z;
                        iArr = iArr;
                        i2 += 2;
                        objArr3[qq6.q(i61, 3, 2, 1)] = objArr[i85];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        if (!z) {
                            z = z;
                            iArr = iArr;
                            i2 += 2;
                            objArr3[qq6.q(i61, 3, 2, 1)] = objArr[i85];
                        }
                    } else if (i73 == 50) {
                        int i86 = i60 + 1;
                        iArr[i60] = i61;
                        int i87 = (i61 / 3) * 2;
                        int i88 = i2 + 2;
                        objArr3[i87] = objArr[i85];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr3[i87 + 1] = objArr[i88];
                            i2 += 3;
                            z = z;
                            iArr = iArr;
                            i60 = i86;
                        } else {
                            z = z;
                            i2 = i88;
                            i60 = i86;
                            iArr = iArr;
                        }
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                    if ((iCharAt11 & 4096) == 4096 || i73 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i15 = i14;
                        i16 = 0;
                    } else {
                        i15 = i14 + 1;
                        int iCharAt13 = str.charAt(i14);
                        if (iCharAt13 >= 55296) {
                            int i89 = iCharAt13 & 8191;
                            int i90 = 13;
                            while (true) {
                                i18 = i15 + 1;
                                cCharAt9 = str.charAt(i15);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i89 |= (cCharAt9 & 8191) << i90;
                                i90 += 13;
                                i15 = i18;
                            }
                            iCharAt13 = i89 | (cCharAt9 << i90);
                            i15 = i18;
                        }
                        int i91 = (iCharAt13 / 32) + (i57 * 2);
                        Object obj3 = objArr[i91];
                        if (obj3 instanceof Field) {
                            fieldK = (Field) obj3;
                        } else {
                            fieldK = K(cls, (String) obj3);
                            objArr[i91] = fieldK;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldK);
                        i16 = iCharAt13 % 32;
                    }
                    if (i73 >= 18 && i73 <= 49) {
                        iArr[i59] = iObjectFieldOffset;
                        i59++;
                    }
                    i17 = iObjectFieldOffset;
                }
                i2 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i15 = i14;
                    i16 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i15 = i14;
                    i16 = 0;
                }
                if (i73 >= 18) {
                    iArr[i59] = iObjectFieldOffset;
                    i59++;
                }
                i17 = iObjectFieldOffset;
            }
            int i92 = i61 + 1;
            iArr4[i61] = i69;
            int i93 = i61 + 2;
            String str2 = str;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i73 << 20) | i17;
            i61 += 3;
            iArr4[i93] = (i16 << 20) | iObjectFieldOffset2;
            i29 = i15;
            z = z;
            iArr3 = iArr4;
            length = i64;
            str = str2;
            i3 = i74;
            iArr = iArr;
            i4 = i75;
            objArr2 = objArr;
        }
        return new h(iArr3, objArr3, i3, i4, pl9Var.a, z, iArr, iCharAt3, i58, zd8Var, u57Var, kVar, nv4Var, ip7Var);
    }

    public static long z(int i) {
        return i & 1048575;
    }

    public final void C(long j, Object obj, int i) {
        Object objO = o(i);
        Unsafe unsafe = p;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((fp7) object).a) {
            fp7 fp7VarE = fp7.b.e();
            ip7.b(fp7VarE, object);
            unsafe.putObject(obj, j, fp7VarE);
        }
        hh3.y(objO);
        throw null;
    }

    public final int D(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, e40 e40Var) throws InvalidProtocolBufferException {
        int i9;
        long j2 = this.a[i8 + 2] & 1048575;
        Unsafe unsafe = p;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(tpd.f(bArr, i))));
                int i10 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(tpd.e(bArr, i))));
                int i11 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iN = tpd.n(bArr, i, e40Var);
                unsafe.putObject(obj, j, Long.valueOf(e40Var.b));
                unsafe.putInt(obj, j2, i4);
                return iN;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iL = tpd.l(bArr, i, e40Var);
                unsafe.putObject(obj, j, Integer.valueOf(e40Var.a));
                unsafe.putInt(obj, j2, i4);
                return iL;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(tpd.f(bArr, i)));
                int i12 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(tpd.e(bArr, i)));
                int i13 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i13;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iN2 = tpd.n(bArr, i, e40Var);
                unsafe.putObject(obj, j, Boolean.valueOf(e40Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iN2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iL2 = tpd.l(bArr, i, e40Var);
                int i14 = e40Var.a;
                if (i14 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!o.a.d(bArr, iL2, iL2 + i14)) {
                            throw InvalidProtocolBufferException.b();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iL2, i14, ub6.a));
                    iL2 += i14;
                }
                unsafe.putInt(obj, j2, i4);
                return iL2;
            case 60:
                i9 = i;
                if (i5 == 2) {
                    Object objX = x(i4, obj, i8);
                    int iO = tpd.o(objX, p(i8), bArr, i9, i2, e40Var);
                    P(i4, obj, objX, i8);
                    return iO;
                }
                return i9;
            case 61:
                i9 = i;
                if (i5 == 2) {
                    int iD = tpd.d(bArr, i9, e40Var);
                    unsafe.putObject(obj, j, e40Var.c);
                    unsafe.putInt(obj, j2, i4);
                    return iD;
                }
                return i9;
            case 63:
                i9 = i;
                if (i5 == 0) {
                    int iL3 = tpd.l(bArr, i9, e40Var);
                    int i15 = e40Var.a;
                    n(i8);
                    unsafe.putObject(obj, j, Integer.valueOf(i15));
                    unsafe.putInt(obj, j2, i4);
                    return iL3;
                }
                return i9;
            case 66:
                i9 = i;
                if (i5 == 0) {
                    int iL4 = tpd.l(bArr, i9, e40Var);
                    unsafe.putObject(obj, j, Integer.valueOf(cu2.g(e40Var.a)));
                    unsafe.putInt(obj, j2, i4);
                    return iL4;
                }
                return i9;
            case 67:
                i9 = i;
                if (i5 == 0) {
                    int iN3 = tpd.n(bArr, i9, e40Var);
                    unsafe.putObject(obj, j, Long.valueOf(cu2.i(e40Var.b)));
                    unsafe.putInt(obj, j2, i4);
                    return iN3;
                }
                return i9;
            case 68:
                if (i5 == 3) {
                    Object objX2 = x(i4, obj, i8);
                    int iE = ((h) p(i8)).E(objX2, bArr, i, i2, (i3 & (-8)) | 4, e40Var);
                    e40Var.c = objX2;
                    P(i4, obj, objX2, i8);
                    return iE;
                }
            default:
                return i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    public final int E(Object obj, byte[] bArr, int i, int i2, int i3, e40 e40Var) throws InvalidProtocolBufferException {
        h hVar;
        Unsafe unsafe;
        Object obj2;
        Object obj3;
        int i4;
        int iN;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Unsafe unsafe2;
        int i10;
        byte[] bArr2;
        Unsafe unsafe3;
        Object obj4;
        Object obj5;
        Unsafe unsafe4;
        Object obj6;
        int i11;
        Unsafe unsafe5;
        Object obj7;
        int i12;
        int i13;
        h hVar2 = this;
        Object obj8 = obj;
        byte[] bArr3 = bArr;
        i2 = i2;
        e40 e40Var2 = e40Var;
        l(obj8);
        int i14 = 0;
        int iJ = i;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = -1;
        int i19 = 1048575;
        while (true) {
            Unsafe unsafe6 = p;
            if (iJ < i2) {
                int iK = iJ + 1;
                int i20 = bArr3[iJ];
                if (i20 < 0) {
                    iK = tpd.k(i20, bArr3, iK, e40Var2);
                    i20 = e40Var2.a;
                }
                int i21 = i20;
                int i22 = (i21 == true ? 1 : 0) >>> 3;
                int i23 = i15;
                int i24 = (i21 == true ? 1 : 0) & 7;
                int i25 = hVar2.d;
                int i26 = hVar2.c;
                if (i22 > i18) {
                    int i27 = i23 / 3;
                    if (i22 < i26 || i22 > i25) {
                        iN = -1;
                    } else {
                        iN = hVar2.N(i22, i27);
                    }
                } else if (i22 < i26 || i22 > i25) {
                    iN = -1;
                } else {
                    iN = hVar2.N(i22, i14);
                }
                int i28 = iN;
                if (i28 == -1) {
                    hVar = hVar2;
                    i5 = i22;
                    iJ = iK;
                    i6 = i17;
                    i7 = i14;
                    obj3 = obj8;
                    unsafe = unsafe6;
                    i8 = i21 == true ? 1 : 0;
                    obj2 = null;
                    i9 = i7;
                } else {
                    int[] iArr = hVar2.a;
                    int i29 = iArr[i28 + 1];
                    int iQ = Q(i29);
                    long j = i29 & 1048575;
                    i5 = i22;
                    if (iQ <= 17) {
                        int i30 = iArr[i28 + 2];
                        int i31 = 1 << (i30 >>> 20);
                        int i32 = i30 & 1048575;
                        if (i32 != i19) {
                            if (i19 != 1048575) {
                                unsafe6.putInt(obj8, i19, i17);
                            }
                            i17 = unsafe6.getInt(obj8, i32);
                        } else {
                            i32 = i19;
                        }
                        i6 = i17;
                        switch (iQ) {
                            case 0:
                                unsafe2 = unsafe6;
                                i10 = iK;
                                bArr2 = bArr;
                                if (i24 == 1) {
                                    gjc.c.g(obj8, j, Double.longBitsToDouble(tpd.f(bArr2, i10)));
                                    i17 = i6 | i31;
                                    obj8 = obj8;
                                    iJ = i10 + 8;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    obj4 = obj8;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 1:
                                unsafe2 = unsafe6;
                                i10 = iK;
                                bArr2 = bArr;
                                if (i24 == 5) {
                                    gjc.c.h(obj8, j, Float.intBitsToFloat(tpd.e(bArr2, i10)));
                                    iJ = i10 + 4;
                                    i17 = i6 | i31;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    obj4 = obj8;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe6;
                                i10 = iK;
                                if (i24 == 0) {
                                    int iN2 = tpd.n(bArr, i10, e40Var2);
                                    unsafe3.putLong(obj8, j, e40Var2.b);
                                    i17 = i6 | i31;
                                    i2 = i2;
                                    bArr3 = bArr;
                                    iJ = iN2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj4 = obj8;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe6;
                                i10 = iK;
                                bArr2 = bArr;
                                if (i24 == 0) {
                                    int iL = tpd.l(bArr2, i10, e40Var2);
                                    unsafe3.putInt(obj8, j, e40Var2.a);
                                    i17 = i6 | i31;
                                    iJ = iL;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj4 = obj8;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 5:
                            case 14:
                                obj5 = obj8;
                                unsafe4 = unsafe6;
                                i10 = iK;
                                bArr2 = bArr;
                                if (i24 == 1) {
                                    obj8 = obj5;
                                    unsafe4.putLong(obj8, j, tpd.f(bArr2, i10));
                                    iJ = i10 + 8;
                                    i17 = i6 | i31;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    unsafe2 = unsafe4;
                                    obj4 = obj5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 6:
                            case 13:
                                obj5 = obj8;
                                unsafe4 = unsafe6;
                                i10 = iK;
                                bArr2 = bArr;
                                if (i24 == 5) {
                                    unsafe4.putInt(obj5, j, tpd.e(bArr2, i10));
                                    iJ = i10 + 4;
                                    obj6 = obj5;
                                    i17 = i6 | i31;
                                    obj8 = obj6;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    unsafe2 = unsafe4;
                                    obj4 = obj5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 7:
                                obj5 = obj8;
                                unsafe4 = unsafe6;
                                i10 = iK;
                                bArr2 = bArr;
                                if (i24 == 0) {
                                    iJ = tpd.n(bArr2, i10, e40Var2);
                                    gjc.c.e(obj5, j, e40Var2.b != 0);
                                    obj6 = obj5;
                                    i17 = i6 | i31;
                                    obj8 = obj6;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    unsafe2 = unsafe4;
                                    obj4 = obj5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 8:
                                obj5 = obj8;
                                unsafe4 = unsafe6;
                                i10 = iK;
                                bArr2 = bArr;
                                if (i24 == 2) {
                                    iJ = (536870912 & i29) == 0 ? tpd.h(bArr2, i10, e40Var2) : tpd.i(bArr2, i10, e40Var2);
                                    unsafe4.putObject(obj5, j, e40Var2.c);
                                    obj6 = obj5;
                                    i17 = i6 | i31;
                                    obj8 = obj6;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    unsafe2 = unsafe4;
                                    obj4 = obj5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 9:
                                obj5 = obj8;
                                int i33 = iK;
                                unsafe4 = unsafe6;
                                bArr2 = bArr;
                                if (i24 == 2) {
                                    Object objW = hVar2.w(i28, obj5);
                                    int iO = tpd.o(objW, hVar2.p(i28), bArr2, i33, i2, e40Var2);
                                    hVar2.O(i28, obj5, objW);
                                    obj6 = obj5;
                                    i17 = i6 | i31;
                                    iJ = iO;
                                    obj8 = obj6;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    i10 = i33;
                                    unsafe2 = unsafe4;
                                    obj4 = obj5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 10:
                                obj5 = obj8;
                                i11 = iK;
                                unsafe5 = unsafe6;
                                bArr2 = bArr;
                                if (i24 == 2) {
                                    iJ = tpd.d(bArr2, i11, e40Var2);
                                    unsafe5.putObject(obj5, j, e40Var2.c);
                                    obj6 = obj5;
                                    i17 = i6 | i31;
                                    obj8 = obj6;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    i10 = i11;
                                    obj4 = obj5;
                                    unsafe2 = unsafe5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 12:
                                obj5 = obj8;
                                i11 = iK;
                                unsafe5 = unsafe6;
                                bArr2 = bArr;
                                if (i24 == 0) {
                                    iJ = tpd.l(bArr2, i11, e40Var2);
                                    int i34 = e40Var2.a;
                                    hVar2.n(i28);
                                    unsafe5.putInt(obj5, j, i34);
                                    obj6 = obj5;
                                    i17 = i6 | i31;
                                    obj8 = obj6;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    i10 = i11;
                                    obj4 = obj5;
                                    unsafe2 = unsafe5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 15:
                                obj5 = obj8;
                                i11 = iK;
                                unsafe5 = unsafe6;
                                bArr2 = bArr;
                                if (i24 == 0) {
                                    iJ = tpd.l(bArr2, i11, e40Var2);
                                    unsafe5.putInt(obj5, j, cu2.g(e40Var2.a));
                                    obj6 = obj5;
                                    i17 = i6 | i31;
                                    obj8 = obj6;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    i10 = i11;
                                    obj4 = obj5;
                                    unsafe2 = unsafe5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 16:
                                int i35 = iK;
                                if (i24 == 0) {
                                    int iN3 = tpd.n(bArr, i35, e40Var2);
                                    unsafe6.putLong(obj8, j, cu2.i(e40Var2.b));
                                    i2 = i2;
                                    bArr3 = bArr;
                                    i15 = i28;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                    i17 = i6 | i31;
                                    iJ = iN3;
                                    i19 = i32;
                                } else {
                                    obj5 = obj8;
                                    i10 = i35;
                                    unsafe2 = unsafe6;
                                    obj4 = obj5;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            case 17:
                                if (i24 == 3) {
                                    Object objW2 = hVar2.w(i28, obj8);
                                    iJ = ((h) hVar2.p(i28)).E(objW2, bArr, iK, i2, (i5 << 3) | 4, e40Var2);
                                    bArr2 = bArr;
                                    e40Var2.c = objW2;
                                    hVar2.O(i28, obj8, objW2);
                                    i17 = i6 | i31;
                                    bArr3 = bArr2;
                                    i15 = i28;
                                    i19 = i32;
                                    i16 = i21 == true ? 1 : 0;
                                    i18 = i5;
                                    i14 = 0;
                                } else {
                                    obj4 = obj8;
                                    unsafe2 = unsafe6;
                                    i10 = iK;
                                    hVar = hVar2;
                                    obj3 = obj4;
                                    iJ = i10;
                                    i19 = i32;
                                    i8 = i21 == true ? 1 : 0;
                                    obj2 = null;
                                    i7 = 0;
                                    unsafe = unsafe2;
                                    i9 = i28;
                                }
                                break;
                            default:
                                obj4 = obj8;
                                unsafe2 = unsafe6;
                                i10 = iK;
                                hVar = hVar2;
                                obj3 = obj4;
                                iJ = i10;
                                i19 = i32;
                                i8 = i21 == true ? 1 : 0;
                                obj2 = null;
                                i7 = 0;
                                unsafe = unsafe2;
                                i9 = i28;
                                break;
                        }
                    } else {
                        Object obj9 = obj8;
                        int i36 = i19;
                        int i37 = iK;
                        if (iQ != 27) {
                            i8 = i21 == true ? 1 : 0;
                            if (iQ <= 49) {
                                int i38 = i17;
                                unsafe = unsafe6;
                                obj2 = null;
                                i7 = 0;
                                int iF = hVar2.F(obj, bArr, i37, i2, i8 == true ? 1 : 0, i24, i28, i29, iQ, j, e40Var);
                                i8 = i8 == true ? 1 : 0;
                                i9 = i28;
                                if (iF != i37) {
                                    bArr3 = bArr;
                                    i17 = i38;
                                    i2 = i2;
                                    e40Var2 = e40Var;
                                    i16 = i8 == true ? 1 : 0;
                                    i14 = 0;
                                    i19 = i36;
                                    i18 = i5;
                                    obj8 = obj;
                                    iJ = iF;
                                    i15 = i9;
                                } else {
                                    i6 = i38;
                                    obj3 = obj;
                                    iJ = iF;
                                    i19 = i36;
                                    hVar = hVar2;
                                }
                            } else {
                                obj7 = obj;
                                unsafe = unsafe6;
                                i13 = i37;
                                i12 = i17;
                                i9 = i28;
                                obj2 = null;
                                i7 = 0;
                                if (iQ == 50) {
                                    if (i24 == 2) {
                                        hVar2.C(j, obj7, i9);
                                        throw null;
                                    }
                                    i6 = i12;
                                    hVar = hVar2;
                                    obj3 = obj7;
                                    iJ = i13;
                                    i19 = i36;
                                } else {
                                    int iD = hVar2.D(obj7, bArr, i13, i2, i8 == true ? 1 : 0, i5, i24, i29, iQ, j, i9, e40Var);
                                    obj3 = obj7;
                                    int i39 = i8 == true ? 1 : 0;
                                    hVar = hVar2;
                                    if (iD != i13) {
                                        i8 = i39;
                                        bArr3 = bArr;
                                        i2 = i2;
                                        e40Var2 = e40Var;
                                        hVar2 = hVar;
                                        iJ = iD;
                                        i15 = i9;
                                        i14 = 0;
                                        i19 = i36;
                                        i18 = i5;
                                        i16 = i8 == true ? 1 : 0;
                                        obj8 = obj3;
                                        i17 = i12;
                                    } else {
                                        i8 = i39;
                                        i6 = i12;
                                        iJ = iD;
                                        i19 = i36;
                                    }
                                }
                            }
                        } else if (i24 == 2) {
                            rb6 rb6VarD = (rb6) unsafe6.getObject(obj9, j);
                            if (!((y3) rb6VarD).a) {
                                int size = rb6VarD.size();
                                rb6VarD = rb6VarD.d(size == 0 ? 10 : size * 2);
                                unsafe6.putObject(obj9, j, rb6VarD);
                            }
                            bArr3 = bArr;
                            iJ = tpd.g(hVar2.p(i28), i21 == true ? 1 : 0, bArr3, i37, i2, rb6VarD, e40Var2);
                            i2 = i2;
                            e40Var2 = e40Var;
                            i16 = i21 == true ? 1 : 0;
                            i15 = i28;
                            i19 = i36;
                            i18 = i5;
                            i14 = 0;
                            obj8 = obj;
                        } else {
                            obj7 = obj;
                            unsafe = unsafe6;
                            i12 = i17;
                            i13 = i37;
                            i8 = i21 == true ? 1 : 0;
                            obj2 = null;
                            i7 = 0;
                            i9 = i28;
                            i6 = i12;
                            hVar = hVar2;
                            obj3 = obj7;
                            iJ = i13;
                            i19 = i36;
                        }
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    f fVar = (f) obj3;
                    l lVarC = fVar.unknownFields;
                    if (lVarC == l.f) {
                        lVarC = l.c();
                        fVar.unknownFields = lVarC;
                    }
                    int i40 = i8;
                    e40Var2 = e40Var;
                    iJ = tpd.j(i40 == true ? 1 : 0, bArr, iJ, i2, lVarC, e40Var);
                    i2 = i2;
                    i16 = i40 == true ? 1 : 0;
                    hVar2 = hVar;
                    obj8 = obj3;
                    i15 = i9;
                    i14 = i7;
                    i18 = i5;
                    i17 = i6;
                    bArr3 = bArr;
                } else {
                    i2 = i2;
                    i16 = i8;
                    i4 = i6;
                }
            } else {
                hVar = hVar2;
                int i41 = i17;
                unsafe = unsafe6;
                obj2 = null;
                obj3 = obj8;
                i4 = i41;
            }
        }
        if (i19 != 1048575) {
            unsafe.putInt(obj3, i19, i4);
        }
        for (int i42 = hVar.i; i42 < hVar.j; i42++) {
            hVar.m(hVar.h[i42], obj3, obj2);
        }
        if (i3 == 0) {
            if (iJ != i2) {
                throw InvalidProtocolBufferException.f();
            }
        } else if (iJ > i2 || i16 != i3) {
            throw InvalidProtocolBufferException.f();
        }
        return iJ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int F(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, long j, int i6, long j2, e40 e40Var) throws InvalidProtocolBufferException {
        int iM;
        Unsafe unsafe = p;
        rb6 rb6VarD = (rb6) unsafe.getObject(obj, j2);
        if (!((y3) rb6VarD).a) {
            int size = rb6VarD.size();
            rb6VarD = rb6VarD.d(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, rb6VarD);
        }
        rb6 rb6Var = rb6VarD;
        switch (i6) {
            case 18:
            case 35:
                if (i4 == 2) {
                    w94 w94Var = (w94) rb6Var;
                    int iL = tpd.l(bArr, i, e40Var);
                    int i7 = e40Var.a + iL;
                    while (iL < i7) {
                        w94Var.c(Double.longBitsToDouble(tpd.f(bArr, iL)));
                        iL += 8;
                    }
                    if (iL == i7) {
                        return iL;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 1) {
                    w94 w94Var2 = (w94) rb6Var;
                    w94Var2.c(Double.longBitsToDouble(tpd.f(bArr, i)));
                    i += 8;
                    while (i < i2) {
                        int iL2 = tpd.l(bArr, i, e40Var);
                        if (i3 == e40Var.a) {
                            w94Var2.c(Double.longBitsToDouble(tpd.f(bArr, iL2)));
                            i = iL2 + 8;
                        }
                    }
                }
                return i;
            case 19:
            case 36:
                if (i4 == 2) {
                    m25 m25Var = (m25) rb6Var;
                    int iL3 = tpd.l(bArr, i, e40Var);
                    int i8 = e40Var.a + iL3;
                    while (iL3 < i8) {
                        m25Var.c(Float.intBitsToFloat(tpd.e(bArr, iL3)));
                        iL3 += 4;
                    }
                    if (iL3 == i8) {
                        return iL3;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 5) {
                    m25 m25Var2 = (m25) rb6Var;
                    m25Var2.c(Float.intBitsToFloat(tpd.e(bArr, i)));
                    int i9 = i + 4;
                    while (i9 < i2) {
                        int iL4 = tpd.l(bArr, i9, e40Var);
                        if (i3 != e40Var.a) {
                            return i9;
                        }
                        m25Var2.c(Float.intBitsToFloat(tpd.e(bArr, iL4)));
                        i9 = iL4 + 4;
                    }
                    return i9;
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i4 == 2) {
                    mk7 mk7Var = (mk7) rb6Var;
                    int iL5 = tpd.l(bArr, i, e40Var);
                    int i10 = e40Var.a + iL5;
                    while (iL5 < i10) {
                        iL5 = tpd.n(bArr, iL5, e40Var);
                        mk7Var.c(e40Var.b);
                    }
                    if (iL5 == i10) {
                        return iL5;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 0) {
                    mk7 mk7Var2 = (mk7) rb6Var;
                    int iN = tpd.n(bArr, i, e40Var);
                    mk7Var2.c(e40Var.b);
                    while (iN < i2) {
                        int iL6 = tpd.l(bArr, iN, e40Var);
                        if (i3 != e40Var.a) {
                            return iN;
                        }
                        iN = tpd.n(bArr, iL6, e40Var);
                        mk7Var2.c(e40Var.b);
                    }
                    return iN;
                }
                return i;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
            case 39:
            case 43:
                if (i4 != 2) {
                    if (i4 == 0) {
                        return tpd.m(i3, bArr, i, i2, rb6Var, e40Var);
                    }
                    return i;
                }
                ia6 ia6Var = (ia6) rb6Var;
                int iL7 = tpd.l(bArr, i, e40Var);
                int i11 = e40Var.a + iL7;
                while (iL7 < i11) {
                    iL7 = tpd.l(bArr, iL7, e40Var);
                    ia6Var.c(e40Var.a);
                }
                if (iL7 == i11) {
                    return iL7;
                }
                throw InvalidProtocolBufferException.g();
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
            case 40:
            case 46:
                if (i4 == 2) {
                    mk7 mk7Var3 = (mk7) rb6Var;
                    int iL8 = tpd.l(bArr, i, e40Var);
                    int i12 = e40Var.a + iL8;
                    while (iL8 < i12) {
                        mk7Var3.c(tpd.f(bArr, iL8));
                        iL8 += 8;
                    }
                    if (iL8 == i12) {
                        return iL8;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 1) {
                    mk7 mk7Var4 = (mk7) rb6Var;
                    mk7Var4.c(tpd.f(bArr, i));
                    int i13 = i + 8;
                    while (i13 < i2) {
                        int iL9 = tpd.l(bArr, i13, e40Var);
                        if (i3 != e40Var.a) {
                            return i13;
                        }
                        mk7Var4.c(tpd.f(bArr, iL9));
                        i13 = iL9 + 8;
                    }
                    return i13;
                }
                return i;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
            case 31:
            case 41:
            case 45:
                if (i4 == 2) {
                    ia6 ia6Var2 = (ia6) rb6Var;
                    int iL10 = tpd.l(bArr, i, e40Var);
                    int i14 = e40Var.a + iL10;
                    while (iL10 < i14) {
                        ia6Var2.c(tpd.e(bArr, iL10));
                        iL10 += 4;
                    }
                    if (iL10 == i14) {
                        return iL10;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 5) {
                    ia6 ia6Var3 = (ia6) rb6Var;
                    ia6Var3.c(tpd.e(bArr, i));
                    int i15 = i + 4;
                    while (i15 < i2) {
                        int iL11 = tpd.l(bArr, i15, e40Var);
                        if (i3 != e40Var.a) {
                            return i15;
                        }
                        ia6Var3.c(tpd.e(bArr, iL11));
                        i15 = iL11 + 4;
                    }
                    return i15;
                }
                return i;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
            case 42:
                if (i4 == 2) {
                    ax0 ax0Var = (ax0) rb6Var;
                    int iL12 = tpd.l(bArr, i, e40Var);
                    int i16 = e40Var.a + iL12;
                    while (iL12 < i16) {
                        iL12 = tpd.n(bArr, iL12, e40Var);
                        ax0Var.c(e40Var.b != 0);
                    }
                    if (iL12 == i16) {
                        return iL12;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 0) {
                    ax0 ax0Var2 = (ax0) rb6Var;
                    int iN2 = tpd.n(bArr, i, e40Var);
                    ax0Var2.c(e40Var.b != 0);
                    while (iN2 < i2) {
                        int iL13 = tpd.l(bArr, iN2, e40Var);
                        if (i3 != e40Var.a) {
                            return iN2;
                        }
                        iN2 = tpd.n(bArr, iL13, e40Var);
                        ax0Var2.c(e40Var.b != 0);
                    }
                    return iN2;
                }
                return i;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                if (i4 == 2) {
                    if ((j & 536870912) == 0) {
                        int iL14 = tpd.l(bArr, i, e40Var);
                        int i17 = e40Var.a;
                        if (i17 < 0) {
                            throw InvalidProtocolBufferException.e();
                        }
                        if (i17 == 0) {
                            rb6Var.add("");
                        } else {
                            rb6Var.add(new String(bArr, iL14, i17, ub6.a));
                            iL14 += i17;
                        }
                        while (iL14 < i2) {
                            int iL15 = tpd.l(bArr, iL14, e40Var);
                            if (i3 != e40Var.a) {
                                return iL14;
                            }
                            iL14 = tpd.l(bArr, iL15, e40Var);
                            int i18 = e40Var.a;
                            if (i18 < 0) {
                                throw InvalidProtocolBufferException.e();
                            }
                            if (i18 == 0) {
                                rb6Var.add("");
                            } else {
                                rb6Var.add(new String(bArr, iL14, i18, ub6.a));
                                iL14 += i18;
                            }
                        }
                        return iL14;
                    }
                    int iL16 = tpd.l(bArr, i, e40Var);
                    int i19 = e40Var.a;
                    if (i19 < 0) {
                        throw InvalidProtocolBufferException.e();
                    }
                    if (i19 == 0) {
                        rb6Var.add("");
                    } else {
                        int i20 = iL16 + i19;
                        if (!o.a.d(bArr, iL16, i20)) {
                            throw InvalidProtocolBufferException.b();
                        }
                        rb6Var.add(new String(bArr, iL16, i19, ub6.a));
                        iL16 = i20;
                    }
                    while (iL16 < i2) {
                        int iL17 = tpd.l(bArr, iL16, e40Var);
                        if (i3 != e40Var.a) {
                            return iL16;
                        }
                        iL16 = tpd.l(bArr, iL17, e40Var);
                        int i21 = e40Var.a;
                        if (i21 < 0) {
                            throw InvalidProtocolBufferException.e();
                        }
                        if (i21 == 0) {
                            rb6Var.add("");
                        } else {
                            int i22 = iL16 + i21;
                            if (!o.a.d(bArr, iL16, i22)) {
                                throw InvalidProtocolBufferException.b();
                            }
                            rb6Var.add(new String(bArr, iL16, i21, ub6.a));
                            iL16 = i22;
                        }
                    }
                    return iL16;
                }
                return i;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                if (i4 == 2) {
                    return tpd.g(p(i5), i3, bArr, i, i2, rb6Var, e40Var);
                }
                return i;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                if (i4 == 2) {
                    int iL18 = tpd.l(bArr, i, e40Var);
                    int i23 = e40Var.a;
                    if (i23 < 0) {
                        throw InvalidProtocolBufferException.e();
                    }
                    if (i23 > bArr.length - iL18) {
                        throw InvalidProtocolBufferException.g();
                    }
                    if (i23 == 0) {
                        rb6Var.add(c51.b);
                    } else {
                        rb6Var.add(c51.f(bArr, iL18, i23));
                        iL18 += i23;
                    }
                    while (iL18 < i2) {
                        int iL19 = tpd.l(bArr, iL18, e40Var);
                        if (i3 != e40Var.a) {
                            return iL18;
                        }
                        iL18 = tpd.l(bArr, iL19, e40Var);
                        int i24 = e40Var.a;
                        if (i24 < 0) {
                            throw InvalidProtocolBufferException.e();
                        }
                        if (i24 > bArr.length - iL18) {
                            throw InvalidProtocolBufferException.g();
                        }
                        if (i24 == 0) {
                            rb6Var.add(c51.b);
                        } else {
                            rb6Var.add(c51.f(bArr, iL18, i24));
                            iL18 += i24;
                        }
                    }
                    return iL18;
                }
                return i;
            case 30:
            case 44:
                if (i4 != 2) {
                    if (i4 == 0) {
                        iM = tpd.m(i3, bArr, i, i2, rb6Var, e40Var);
                    }
                    return i;
                }
                ia6 ia6Var4 = (ia6) rb6Var;
                iM = tpd.l(bArr, i, e40Var);
                int i25 = e40Var.a + iM;
                while (iM < i25) {
                    iM = tpd.l(bArr, iM, e40Var);
                    ia6Var4.c(e40Var.a);
                }
                if (iM != i25) {
                    throw InvalidProtocolBufferException.g();
                }
                n(i5);
                Class cls = j.a;
                return iM;
            case 33:
            case 47:
                if (i4 == 2) {
                    ia6 ia6Var5 = (ia6) rb6Var;
                    int iL20 = tpd.l(bArr, i, e40Var);
                    int i26 = e40Var.a + iL20;
                    while (iL20 < i26) {
                        iL20 = tpd.l(bArr, iL20, e40Var);
                        ia6Var5.c(cu2.g(e40Var.a));
                    }
                    if (iL20 == i26) {
                        return iL20;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 0) {
                    ia6 ia6Var6 = (ia6) rb6Var;
                    int iL21 = tpd.l(bArr, i, e40Var);
                    ia6Var6.c(cu2.g(e40Var.a));
                    while (iL21 < i2) {
                        int iL22 = tpd.l(bArr, iL21, e40Var);
                        if (i3 != e40Var.a) {
                            return iL21;
                        }
                        iL21 = tpd.l(bArr, iL22, e40Var);
                        ia6Var6.c(cu2.g(e40Var.a));
                    }
                    return iL21;
                }
                return i;
            case 34:
            case 48:
                if (i4 == 2) {
                    mk7 mk7Var5 = (mk7) rb6Var;
                    int iL23 = tpd.l(bArr, i, e40Var);
                    int i27 = e40Var.a + iL23;
                    while (iL23 < i27) {
                        iL23 = tpd.n(bArr, iL23, e40Var);
                        mk7Var5.c(cu2.i(e40Var.b));
                    }
                    if (iL23 == i27) {
                        return iL23;
                    }
                    throw InvalidProtocolBufferException.g();
                }
                if (i4 == 0) {
                    mk7 mk7Var6 = (mk7) rb6Var;
                    int iN3 = tpd.n(bArr, i, e40Var);
                    mk7Var6.c(cu2.i(e40Var.b));
                    while (iN3 < i2) {
                        int iL24 = tpd.l(bArr, iN3, e40Var);
                        if (i3 != e40Var.a) {
                            return iN3;
                        }
                        iN3 = tpd.n(bArr, iL24, e40Var);
                        mk7Var6.c(cu2.i(e40Var.b));
                    }
                    return iN3;
                }
                return i;
            case 49:
                if (i4 == 3) {
                    zaa zaaVarP = p(i5);
                    int i28 = (i3 & (-8)) | 4;
                    Object objD = zaaVarP.d();
                    h hVar = (h) zaaVarP;
                    int iE = hVar.E(objD, bArr, i, i2, i28, e40Var);
                    e40Var.c = objD;
                    zaaVarP.b(objD);
                    e40Var.c = objD;
                    rb6Var.add(objD);
                    while (iE < i2) {
                        int iL25 = tpd.l(bArr, iE, e40Var);
                        if (i3 != e40Var.a) {
                            return iE;
                        }
                        Object objD2 = zaaVarP.d();
                        iE = hVar.E(objD2, bArr, iL25, i2, i28, e40Var);
                        e40Var.c = objD2;
                        zaaVarP.b(objD2);
                        e40Var.c = objD2;
                        rb6Var.add(objD2);
                    }
                    return iE;
                }
                return i;
            default:
                return i;
        }
    }

    public final void G(Object obj, long j, d dVar, zaa zaaVar, jv4 jv4Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iL;
        List listC = this.l.c(obj, j);
        cu2 cu2Var = dVar.a;
        int i = dVar.b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            Object objD = zaaVar.d();
            dVar.b(objD, zaaVar, jv4Var);
            zaaVar.b(objD);
            listC.add(objD);
            if (cu2Var.l() || dVar.d != 0) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == i);
        dVar.d = iL;
    }

    public final void H(Object obj, int i, d dVar, zaa zaaVar, jv4 jv4Var) throws InvalidProtocolBufferException {
        int iL;
        List listC = this.l.c(obj, i & 1048575);
        cu2 cu2Var = dVar.a;
        int i2 = dVar.b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            Object objD = zaaVar.d();
            dVar.c(objD, zaaVar, jv4Var);
            zaaVar.b(objD);
            listC.add(objD);
            if (cu2Var.l() || dVar.d != 0) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == i2);
        dVar.d = iL;
    }

    public final void I(Object obj, int i, d dVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        cu2 cu2Var = dVar.a;
        if ((536870912 & i) != 0) {
            dVar.v(2);
            gjc.q(obj, i & 1048575, cu2Var.K());
        } else if (!this.f) {
            gjc.q(obj, i & 1048575, dVar.e());
        } else {
            dVar.v(2);
            gjc.q(obj, i & 1048575, cu2Var.J());
        }
    }

    public final void J(Object obj, int i, d dVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        boolean z = (536870912 & i) != 0;
        u57 u57Var = this.l;
        if (z) {
            dVar.r(u57Var.c(obj, i & 1048575), true);
        } else {
            dVar.r(u57Var.c(obj, i & 1048575), false);
        }
    }

    public final void L(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        gjc.o(j, obj, (1 << (i2 >>> 20)) | gjc.h(obj, j));
    }

    public final void M(int i, Object obj, int i2) {
        gjc.o(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int N(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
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

    public final void O(int i, Object obj, Object obj2) {
        p.putObject(obj, R(i) & 1048575, obj2);
        L(i, obj);
    }

    public final void P(int i, Object obj, Object obj2, int i2) {
        p.putObject(obj, R(i2) & 1048575, obj2);
        M(i, obj, i2);
    }

    public final int R(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.zaa
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                j.w(this.m, obj, obj2);
                return;
            }
            int iR = R(i);
            long j = 1048575 & iR;
            int i2 = iArr[i];
            switch (Q(iR)) {
                case 0:
                    if (!q(i, obj2)) {
                        obj3 = obj;
                    } else {
                        fjc fjcVar = gjc.c;
                        obj3 = obj;
                        fjcVar.g(obj3, j, fjcVar.c(obj2, j));
                        L(i, obj3);
                    }
                    break;
                case 1:
                    if (q(i, obj2)) {
                        fjc fjcVar2 = gjc.c;
                        fjcVar2.h(obj, j, fjcVar2.d(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (q(i, obj2)) {
                        gjc.p(j, gjc.i(obj2, j), obj);
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (q(i, obj2)) {
                        gjc.p(j, gjc.i(obj2, j), obj);
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (q(i, obj2)) {
                        gjc.o(j, obj, gjc.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (q(i, obj2)) {
                        gjc.p(j, gjc.i(obj2, j), obj);
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (q(i, obj2)) {
                        gjc.o(j, obj, gjc.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (q(i, obj2)) {
                        fjc fjcVar3 = gjc.c;
                        fjcVar3.e(obj, j, fjcVar3.a(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (q(i, obj2)) {
                        gjc.q(obj, j, gjc.j(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    u(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (q(i, obj2)) {
                        gjc.q(obj, j, gjc.j(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (q(i, obj2)) {
                        gjc.o(j, obj, gjc.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (q(i, obj2)) {
                        gjc.o(j, obj, gjc.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (q(i, obj2)) {
                        gjc.o(j, obj, gjc.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (q(i, obj2)) {
                        gjc.p(j, gjc.i(obj2, j), obj);
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (q(i, obj2)) {
                        gjc.o(j, obj, gjc.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (q(i, obj2)) {
                        gjc.p(j, gjc.i(obj2, j), obj);
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    u(i, obj, obj2);
                    obj3 = obj;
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
                    this.l.b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = j.a;
                    Object objJ = gjc.j(obj, j);
                    Object objJ2 = gjc.j(obj2, j);
                    this.n.getClass();
                    gjc.q(obj, j, ip7.b(objJ, objJ2));
                    obj3 = obj;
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
                    if (s(i2, obj2, i)) {
                        gjc.q(obj, j, gjc.j(obj2, j));
                        M(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    v(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(i2, obj2, i)) {
                        gjc.q(obj, j, gjc.j(obj2, j));
                        M(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    v(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[SYNTHETIC] */
    @Override // defpackage.zaa
    public final void b(Object obj) {
        if (r(obj)) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                fVar.v(Integer.MAX_VALUE);
                fVar.memoizedHashCode = 0;
                fVar.p();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iR = R(i);
                long j = 1048575 & iR;
                int iQ = Q(iR);
                Unsafe unsafe = p;
                if (iQ != 9) {
                    switch (iQ) {
                        case 17:
                            if (q(i, obj)) {
                                p(i).b(unsafe.getObject(obj, j));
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
                            this.l.a(obj, j);
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                this.n.getClass();
                                ((fp7) object).a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (q(i, obj)) {
                    p(i).b(unsafe.getObject(obj, j));
                }
            }
            ((m) this.m).getClass();
            ((f) obj).unknownFields.e = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    @Override // defpackage.zaa
    public final boolean c(Object obj) {
        int iQ;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean zQ = true;
            if (i2 >= this.i) {
                return true;
            }
            int i4 = this.h[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int iR = R(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i) {
                if (i7 != 1048575) {
                    i3 = p.getInt(obj, i7);
                }
                i = i7;
            }
            if ((268435456 & iR) == 0) {
                iQ = Q(iR);
                if (iQ != 9 || iQ == 17) {
                    if (i == 1048575) {
                        zQ = q(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zQ = false;
                    }
                    if (!zQ || p(i4).c(gjc.j(obj, iR & 1048575))) {
                        i2++;
                    }
                } else {
                    if (iQ != 27) {
                        if (iQ == 60 || iQ == 68) {
                            if (!s(i5, obj, i4) || p(i4).c(gjc.j(obj, iR & 1048575))) {
                            }
                        } else if (iQ != 49) {
                            if (iQ != 50) {
                                continue;
                            } else {
                                Object objJ = gjc.j(obj, iR & 1048575);
                                this.n.getClass();
                                if (!((fp7) objJ).isEmpty()) {
                                    hh3.y(o(i4));
                                    throw null;
                                }
                            }
                        }
                        i2++;
                    }
                    List list = (List) gjc.j(obj, iR & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        zaa zaaVarP = p(i4);
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (zaaVarP.c(list.get(i9))) {
                            }
                        }
                    }
                    i2++;
                }
            } else {
                if (i == 1048575 ? q(i4, obj) : (i3 & i8) != 0) {
                    iQ = Q(iR);
                    if (iQ != 9) {
                    }
                    if (i == 1048575) {
                        zQ = q(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zQ = false;
                    }
                    if (!zQ) {
                        continue;
                    }
                    i2++;
                }
            }
            return false;
        }
    }

    @Override // defpackage.zaa
    public final Object d() {
        this.k.getClass();
        return ((f) this.e).r();
    }

    /* JADX WARN: Code duplicated, block: B:146:0x05d3 A[Catch: all -> 0x0431, TryCatch #1 {all -> 0x0431, blocks: (B:144:0x05ce, B:146:0x05d3, B:147:0x05d8, B:116:0x0425, B:119:0x0434, B:120:0x044d, B:121:0x0467, B:122:0x0481, B:123:0x049d, B:124:0x04b6, B:125:0x04ca, B:126:0x04e4, B:127:0x04f0, B:128:0x050b, B:129:0x0525, B:130:0x053f, B:131:0x0558, B:132:0x0571, B:133:0x058a, B:134:0x05a5, B:138:0x05c0), top: B:167:0x05ce }] */
    /* JADX WARN: Code duplicated, block: B:151:0x05e1 A[LOOP:2: B:150:0x05df->B:151:0x05e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x05de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.zaa
    public final void e(Object obj, d dVar, jv4 jv4Var) throws Throwable {
        h hVar;
        int i;
        d dVar2;
        int i2;
        h hVar2 = this;
        Object obj2 = obj;
        d dVar3 = dVar;
        jv4 jv4Var2 = jv4Var;
        jv4Var2.getClass();
        l(obj2);
        k kVar = hVar2.m;
        int[] iArr = hVar2.h;
        int i3 = hVar2.j;
        int i4 = hVar2.i;
        l lVarA = null;
        while (true) {
            try {
                int iA = dVar3.a();
                int iN = (iA < hVar2.c || iA > hVar2.d) ? -1 : hVar2.N(iA, 0);
                if (iN >= 0) {
                    int iR = hVar2.R(iN);
                    try {
                        int iQ = Q(iR);
                        u57 u57Var = hVar2.l;
                        switch (iQ) {
                            case 0:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ = z(iR);
                                dVar2.v(1);
                                Object obj3 = obj2;
                                try {
                                    gjc.c.g(obj3, jZ, dVar2.a.x());
                                    obj2 = obj3;
                                    hVar.L(iN, obj2);
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                    obj2 = obj3;
                                    try {
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(lVarA, dVar2)) {
                                            for (i2 = i; i2 < i3; i2++) {
                                                hVar.m(iArr[i2], obj2, lVarA);
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj2 = obj3;
                                }
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 1:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ2 = z(iR);
                                dVar2.v(5);
                                gjc.c.h(obj2, jZ2, dVar2.a.C());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 2:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ3 = z(iR);
                                dVar2.v(0);
                                gjc.p(jZ3, dVar2.a.E(), obj2);
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 3:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ4 = z(iR);
                                dVar2.v(0);
                                gjc.p(jZ4, dVar2.a.N(), obj2);
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 4:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ5 = z(iR);
                                dVar2.v(0);
                                gjc.o(jZ5, obj2, dVar2.a.D());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 5:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ6 = z(iR);
                                dVar2.v(1);
                                gjc.p(jZ6, dVar2.a.B(), obj2);
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 6:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ7 = z(iR);
                                dVar2.v(5);
                                gjc.o(jZ7, obj2, dVar2.a.z());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 7:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ8 = z(iR);
                                dVar2.v(0);
                                gjc.c.e(obj2, jZ8, dVar2.a.u());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 8:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                hVar.I(obj2, iR, dVar2);
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 9:
                                dVar2 = dVar3;
                                jv4 jv4Var3 = jv4Var2;
                                i = i4;
                                hVar = hVar2;
                                a aVar = (a) hVar.w(iN, obj2);
                                zaa zaaVarP = hVar.p(iN);
                                dVar2.v(2);
                                dVar2.c(aVar, zaaVarP, jv4Var3);
                                hVar.O(iN, obj2, aVar);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 10:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                gjc.q(obj2, z(iR), dVar2.e());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 11:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ9 = z(iR);
                                dVar2.v(0);
                                gjc.o(jZ9, obj2, dVar2.a.M());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 12:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                dVar2.v(0);
                                int iY = dVar2.a.y();
                                hVar.n(iN);
                                gjc.o(z(iR), obj2, iY);
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 13:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ10 = z(iR);
                                dVar2.v(5);
                                gjc.o(jZ10, obj2, dVar2.a.F());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 14:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ11 = z(iR);
                                dVar2.v(1);
                                gjc.p(jZ11, dVar2.a.G(), obj2);
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 15:
                                dVar2 = dVar3;
                                i = i4;
                                hVar = hVar2;
                                long jZ12 = z(iR);
                                dVar2.v(0);
                                gjc.o(jZ12, obj2, dVar2.a.H());
                                hVar.L(iN, obj2);
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 16:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                long jZ13 = z(iR);
                                dVar2.v(0);
                                i = i4;
                                try {
                                    gjc.p(jZ13, dVar2.a.I(), obj2);
                                    hVar.L(iN, obj2);
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                    kVar.getClass();
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (!kVar.b(lVarA, dVar2)) {
                                        while (i2 < i3) {
                                            hVar.m(iArr[i2], obj2, lVarA);
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                        ((f) obj2).unknownFields = lVarA;
                                    }
                                }
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 17:
                                dVar2 = dVar3;
                                jv4 jv4Var4 = jv4Var2;
                                hVar = hVar2;
                                a aVar2 = (a) hVar.w(iN, obj2);
                                zaa zaaVarP2 = hVar.p(iN);
                                dVar2.v(3);
                                dVar2.b(aVar2, zaaVarP2, jv4Var4);
                                hVar.O(iN, obj2, aVar2);
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 18:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.g(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 19:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.k(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 20:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.m(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 21:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.t(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.l(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.j(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.i(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                dVar2.d(u57Var.c(obj2, z(iR)));
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                                dVar2 = dVar3;
                                hVar = hVar2;
                                try {
                                    hVar.J(obj2, iR, dVar2);
                                    i = i4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                    i = i4;
                                    kVar.getClass();
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (!kVar.b(lVarA, dVar2)) {
                                        while (i2 < i3) {
                                            hVar.m(iArr[i2], obj2, lVarA);
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                        ((f) obj2).unknownFields = lVarA;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                                try {
                                    try {
                                        hVar2.H(obj2, iR, dVar3, hVar2.p(iN), jv4Var);
                                        dVar2 = dVar3;
                                        hVar = hVar2;
                                        i = i4;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        dVar2 = dVar3;
                                        hVar = hVar2;
                                        i = i4;
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(lVarA, dVar2)) {
                                            while (i2 < i3) {
                                                hVar.m(iArr[i2], obj2, lVarA);
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                    hVar = hVar2;
                                    dVar2 = dVar3;
                                    i = i4;
                                    kVar.getClass();
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (!kVar.b(lVarA, dVar2)) {
                                        while (i2 < i3) {
                                            hVar.m(iArr[i2], obj2, lVarA);
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                        ((f) obj2).unknownFields = lVarA;
                                    }
                                    hVar2 = hVar;
                                    dVar3 = dVar2;
                                    i4 = i;
                                    jv4Var2 = jv4Var;
                                    break;
                                }
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                                dVar3.f(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                                dVar3.s(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 30:
                                dVar3.h(u57Var.c(obj2, iR & 1048575));
                                hVar2.n(iN);
                                Class cls = j.a;
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 31:
                                dVar3.n(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                                dVar3.o(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 33:
                                dVar3.p(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 34:
                                dVar3.q(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 35:
                                dVar3.g(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 36:
                                dVar3.k(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 37:
                                dVar3.m(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 38:
                                dVar3.t(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 39:
                                dVar3.l(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 40:
                                dVar3.j(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 41:
                                dVar3.i(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 42:
                                dVar3.d(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 43:
                                dVar3.s(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 44:
                                dVar3.h(u57Var.c(obj2, iR & 1048575));
                                hVar2.n(iN);
                                Class cls2 = j.a;
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 45:
                                dVar3.n(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 46:
                                dVar3.o(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 47:
                                dVar3.p(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 48:
                                dVar3.q(u57Var.c(obj2, iR & 1048575));
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 49:
                                d dVar4 = dVar3;
                                try {
                                    hVar2.G(obj2, iR & 1048575, dVar4, hVar2.p(iN), jv4Var);
                                    dVar3 = dVar4;
                                    hVar = hVar2;
                                    dVar2 = dVar3;
                                    i = i4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                    hVar = hVar2;
                                    dVar2 = dVar4;
                                    i = i4;
                                    kVar.getClass();
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (!kVar.b(lVarA, dVar2)) {
                                        while (i2 < i3) {
                                            hVar.m(iArr[i2], obj2, lVarA);
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                        ((f) obj2).unknownFields = lVarA;
                                    }
                                }
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 50:
                                hVar2.t(iN, obj2, hVar2.o(iN));
                                throw null;
                            case 51:
                                dVar3.v(1);
                                gjc.q(obj2, iR & 1048575, Double.valueOf(dVar3.a.x()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 52:
                                dVar3.v(5);
                                gjc.q(obj2, iR & 1048575, Float.valueOf(dVar3.a.C()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 53:
                                dVar3.v(0);
                                gjc.q(obj2, iR & 1048575, Long.valueOf(dVar3.a.E()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 54:
                                dVar3.v(0);
                                gjc.q(obj2, iR & 1048575, Long.valueOf(dVar3.a.N()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 55:
                                dVar3.v(0);
                                gjc.q(obj2, iR & 1048575, Integer.valueOf(dVar3.a.D()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 56:
                                dVar3.v(1);
                                gjc.q(obj2, iR & 1048575, Long.valueOf(dVar3.a.B()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 57:
                                dVar3.v(5);
                                gjc.q(obj2, iR & 1048575, Integer.valueOf(dVar3.a.z()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 58:
                                dVar3.v(0);
                                gjc.q(obj2, iR & 1048575, Boolean.valueOf(dVar3.a.u()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 59:
                                hVar2.I(obj2, iR, dVar3);
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 60:
                                a aVar3 = (a) hVar2.x(iA, obj2, iN);
                                zaa zaaVarP3 = hVar2.p(iN);
                                dVar3.v(2);
                                dVar3.c(aVar3, zaaVarP3, jv4Var2);
                                hVar2.P(iA, obj2, aVar3, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 61:
                                gjc.q(obj2, iR & 1048575, dVar3.e());
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 62:
                                dVar3.v(0);
                                gjc.q(obj2, iR & 1048575, Integer.valueOf(dVar3.a.M()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 63:
                                dVar3.v(0);
                                int iY2 = dVar3.a.y();
                                hVar2.n(iN);
                                gjc.q(obj2, iR & 1048575, Integer.valueOf(iY2));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 64:
                                dVar3.v(5);
                                gjc.q(obj2, iR & 1048575, Integer.valueOf(dVar3.a.F()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 65:
                                dVar3.v(1);
                                gjc.q(obj2, iR & 1048575, Long.valueOf(dVar3.a.G()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 66:
                                dVar3.v(0);
                                gjc.q(obj2, iR & 1048575, Integer.valueOf(dVar3.a.H()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 67:
                                dVar3.v(0);
                                gjc.q(obj2, iR & 1048575, Long.valueOf(dVar3.a.I()));
                                hVar2.M(iA, obj2, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            case 68:
                                a aVar4 = (a) hVar2.x(iA, obj2, iN);
                                zaa zaaVarP4 = hVar2.p(iN);
                                dVar3.v(3);
                                dVar3.b(aVar4, zaaVarP4, jv4Var2);
                                hVar2.P(iA, obj2, aVar4, iN);
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                            default:
                                if (lVarA == null) {
                                    try {
                                        lVarA = kVar.a(obj2);
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                        hVar = hVar2;
                                        dVar2 = dVar3;
                                        i = i4;
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(lVarA, dVar2)) {
                                            while (i2 < i3) {
                                                hVar.m(iArr[i2], obj2, lVarA);
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    }
                                }
                                if (!kVar.b(lVarA, dVar3)) {
                                    while (i4 < i3) {
                                        hVar2.m(iArr[i4], obj2, lVarA);
                                        i4++;
                                    }
                                    if (lVarA == null) {
                                        return;
                                    }
                                }
                                hVar = hVar2;
                                dVar2 = dVar3;
                                i = i4;
                                hVar2 = hVar;
                                dVar3 = dVar2;
                                i4 = i;
                                jv4Var2 = jv4Var;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                        hVar = hVar2;
                        dVar2 = dVar3;
                        i = i4;
                    }
                } else if (iA == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        hVar2.m(iArr[i4], obj2, lVarA);
                        i4++;
                    }
                    if (lVarA == null) {
                        return;
                    } else {
                        ((m) kVar).getClass();
                    }
                } else {
                    kVar.getClass();
                    if (lVarA == null) {
                        lVarA = kVar.a(obj2);
                    }
                    if (!kVar.b(lVarA, dVar3)) {
                        while (i4 < i3) {
                            hVar2.m(iArr[i4], obj2, lVarA);
                            i4++;
                        }
                        if (lVarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                hVar = hVar2;
            }
            i = i4;
            for (int i5 = i; i5 < i3; i5++) {
                hVar.m(iArr[i5], obj2, lVarA);
            }
            if (lVarA != null) {
                ((m) kVar).getClass();
                ((f) obj2).unknownFields = lVarA;
            }
            throw th;
        }
        ((f) obj2).unknownFields = lVarA;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // defpackage.zaa
    public final boolean f(f fVar, f fVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zX = true;
            if (i < length) {
                int iR = R(i);
                long j = iR & 1048575;
                switch (Q(iR)) {
                    case 0:
                        if (!k(fVar, fVar2, i)) {
                            zX = false;
                        } else {
                            fjc fjcVar = gjc.c;
                            if (Double.doubleToLongBits(fjcVar.c(fVar, j)) != Double.doubleToLongBits(fjcVar.c(fVar2, j))) {
                                zX = false;
                            }
                        }
                        break;
                    case 1:
                        if (!k(fVar, fVar2, i)) {
                            zX = false;
                        } else {
                            fjc fjcVar2 = gjc.c;
                            if (Float.floatToIntBits(fjcVar2.d(fVar, j)) != Float.floatToIntBits(fjcVar2.d(fVar2, j))) {
                                zX = false;
                            }
                        }
                        break;
                    case 2:
                        if (!k(fVar, fVar2, i) || gjc.i(fVar, j) != gjc.i(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 3:
                        if (!k(fVar, fVar2, i) || gjc.i(fVar, j) != gjc.i(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 4:
                        if (!k(fVar, fVar2, i) || gjc.h(fVar, j) != gjc.h(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 5:
                        if (!k(fVar, fVar2, i) || gjc.i(fVar, j) != gjc.i(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 6:
                        if (!k(fVar, fVar2, i) || gjc.h(fVar, j) != gjc.h(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 7:
                        if (!k(fVar, fVar2, i)) {
                            zX = false;
                        } else {
                            fjc fjcVar3 = gjc.c;
                            if (fjcVar3.a(fVar, j) != fjcVar3.a(fVar2, j)) {
                                zX = false;
                            }
                        }
                        break;
                    case 8:
                        if (!k(fVar, fVar2, i) || !j.x(gjc.j(fVar, j), gjc.j(fVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 9:
                        if (!k(fVar, fVar2, i) || !j.x(gjc.j(fVar, j), gjc.j(fVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 10:
                        if (!k(fVar, fVar2, i) || !j.x(gjc.j(fVar, j), gjc.j(fVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 11:
                        if (!k(fVar, fVar2, i) || gjc.h(fVar, j) != gjc.h(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 12:
                        if (!k(fVar, fVar2, i) || gjc.h(fVar, j) != gjc.h(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 13:
                        if (!k(fVar, fVar2, i) || gjc.h(fVar, j) != gjc.h(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 14:
                        if (!k(fVar, fVar2, i) || gjc.i(fVar, j) != gjc.i(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 15:
                        if (!k(fVar, fVar2, i) || gjc.h(fVar, j) != gjc.h(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 16:
                        if (!k(fVar, fVar2, i) || gjc.i(fVar, j) != gjc.i(fVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 17:
                        if (!k(fVar, fVar2, i) || !j.x(gjc.j(fVar, j), gjc.j(fVar2, j))) {
                            zX = false;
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
                        zX = j.x(gjc.j(fVar, j), gjc.j(fVar2, j));
                        break;
                    case 50:
                        zX = j.x(gjc.j(fVar, j), gjc.j(fVar2, j));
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
                        long j2 = iArr[i + 2] & 1048575;
                        if (gjc.h(fVar, j2) != gjc.h(fVar2, j2) || !j.x(gjc.j(fVar, j), gjc.j(fVar2, j))) {
                            zX = false;
                        }
                        break;
                }
                if (zX) {
                    i += 3;
                }
            } else {
                m mVar = (m) this.m;
                mVar.getClass();
                l lVar = fVar.unknownFields;
                mVar.getClass();
                if (lVar.equals(fVar2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[PHI: r3
      0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.zaa
    public final int g(f fVar) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iR = R(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iR;
            int i6 = 1237;
            int iHashCode = 37;
            switch (Q(iR)) {
                case 0:
                    i = i3 * 53;
                    iB = ub6.b(Double.doubleToLongBits(gjc.c.c(fVar, j)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(gjc.c.d(fVar, j));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = ub6.b(gjc.i(fVar, j));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = ub6.b(gjc.i(fVar, j));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = gjc.h(fVar, j);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = ub6.b(gjc.i(fVar, j));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = gjc.h(fVar, j);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zA = gjc.c.a(fVar, j);
                    Charset charset = ub6.a;
                    if (zA) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) gjc.j(fVar, j)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objJ = gjc.j(fVar, j);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = gjc.j(fVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = gjc.h(fVar, j);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = gjc.h(fVar, j);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = gjc.h(fVar, j);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = ub6.b(gjc.i(fVar, j));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = gjc.h(fVar, j);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = ub6.b(gjc.i(fVar, j));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objJ2 = gjc.j(fVar, j);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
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
                    i = i3 * 53;
                    iB = gjc.j(fVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = gjc.j(fVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ub6.b(Double.doubleToLongBits(((Double) gjc.j(fVar, j)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) gjc.j(fVar, j)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ub6.b(B(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ub6.b(B(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = A(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ub6.b(B(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = A(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (s(i5, fVar, i4)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) gjc.j(fVar, j)).booleanValue();
                        Charset charset2 = ub6.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ((String) gjc.j(fVar, j)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = gjc.j(fVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = gjc.j(fVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = A(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = A(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = A(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ub6.b(B(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = A(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ub6.b(B(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (s(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = gjc.j(fVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        ((m) this.m).getClass();
        return fVar.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:222:0x060c A[PHI: r7
      0x060c: PHI (r7v3 int) = 
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v8 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v11 int)
      (r7v2 int)
      (r7v12 int)
      (r7v2 int)
      (r7v13 int)
      (r7v2 int)
      (r7v14 int)
      (r7v2 int)
      (r7v15 int)
      (r7v2 int)
      (r7v16 int)
      (r7v2 int)
      (r7v17 int)
      (r7v2 int)
      (r7v18 int)
      (r7v2 int)
      (r7v19 int)
      (r7v2 int)
      (r7v20 int)
      (r7v2 int)
      (r7v21 int)
      (r7v2 int)
      (r7v22 int)
      (r7v2 int)
      (r7v23 int)
      (r7v2 int)
      (r7v24 int)
      (r7v2 int)
      (r7v25 int)
      (r7v26 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v32 int)
      (r7v2 int)
      (r7v2 int)
      (r7v33 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v2 int)
      (r7v40 int)
      (r7v2 int)
     binds: [B:216:0x05f3, B:384:0x0a63, B:381:0x0a45, B:382:0x0a47, B:378:0x0a35, B:375:0x0a23, B:372:0x0a11, B:369:0x0a06, B:366:0x09fa, B:363:0x09e3, B:360:0x09ca, B:357:0x09b6, B:348:0x095d, B:333:0x08c8, B:334:0x08ca, B:330:0x08b2, B:331:0x08b4, B:327:0x089c, B:328:0x089e, B:324:0x0886, B:325:0x0888, B:321:0x0870, B:322:0x0872, B:318:0x085a, B:319:0x085c, B:315:0x0844, B:316:0x0846, B:312:0x082e, B:313:0x0830, B:309:0x0816, B:310:0x0818, B:306:0x0800, B:307:0x0802, B:303:0x07ea, B:304:0x07ec, B:300:0x07d4, B:301:0x07d6, B:297:0x07be, B:298:0x07c0, B:294:0x07a8, B:295:0x07aa, B:292:0x079b, B:285:0x0765, B:283:0x075b, B:280:0x074e, B:277:0x073a, B:274:0x0726, B:271:0x0712, B:268:0x0706, B:265:0x06fa, B:260:0x06e9, B:257:0x06d5, B:253:0x06bd, B:250:0x069d, B:251:0x069f, B:247:0x068b, B:244:0x0678, B:241:0x0665, B:238:0x0659, B:234:0x064a, B:230:0x0631, B:226:0x0616, B:221:0x060b, B:219:0x05fb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.zaa
    public final int h(f fVar) {
        k kVar;
        int i;
        int iH;
        int iJ;
        int iF;
        int iG;
        int iA;
        int iH2;
        int i2;
        char c;
        int iH3;
        int iJ2;
        int iE;
        int iH4;
        int iJ3;
        int iD;
        int iH5;
        int iG2;
        int iR;
        int iE2;
        k kVar2 = this.m;
        ip7 ip7Var = this.n;
        int i3 = 1048575;
        Unsafe unsafe = p;
        int i4 = 1;
        boolean z = this.g;
        int[] iArr = this.a;
        if (!z) {
            int i5 = 1048575;
            int i6 = 0;
            int iA2 = 0;
            int i7 = 0;
            while (i6 < iArr.length) {
                int iR2 = R(i6);
                int i8 = iArr[i6];
                int iQ = Q(iR2);
                if (iQ <= 17) {
                    int i9 = iArr[i6 + 2];
                    int i10 = i9 & 1048575;
                    i = 1 << (i9 >>> 20);
                    kVar = kVar2;
                    if (i10 != i5) {
                        i7 = unsafe.getInt(fVar, i10);
                        i5 = i10;
                    }
                } else {
                    kVar = kVar2;
                    i = 0;
                }
                long j = iR2 & 1048575;
                switch (iQ) {
                    case 0:
                        if ((i7 & i) != 0) {
                            iA2 = qq6.a(i8, 8, iA2);
                        }
                        break;
                    case 1:
                        if ((i7 & i) != 0) {
                            iA2 = qq6.a(i8, 4, iA2);
                        }
                        break;
                    case 2:
                        if ((i7 & i) != 0) {
                            long j2 = unsafe.getLong(fVar, j);
                            iH = e.h(i8);
                            iJ = e.j(j2);
                            iF = iJ + iH;
                            iA2 += iF;
                        }
                        break;
                    case 3:
                        if ((i7 & i) != 0) {
                            long j3 = unsafe.getLong(fVar, j);
                            iH = e.h(i8);
                            iJ = e.j(j3);
                            iF = iJ + iH;
                            iA2 += iF;
                        }
                        break;
                    case 4:
                        if ((i7 & i) != 0) {
                            iF = e.f(unsafe.getInt(fVar, j)) + e.h(i8);
                            iA2 += iF;
                        }
                        break;
                    case 5:
                        if ((i7 & i) != 0) {
                            iF = e.d(i8);
                            iA2 += iF;
                        }
                        break;
                    case 6:
                        if ((i7 & i) != 0) {
                            iF = e.c(i8);
                            iA2 += iF;
                        }
                        break;
                    case 7:
                        if ((i7 & i) != 0) {
                            iA2 = qq6.a(i8, 1, iA2);
                        }
                        break;
                    case 8:
                        if ((i7 & i) != 0) {
                            Object object = unsafe.getObject(fVar, j);
                            if (object instanceof c51) {
                                int iH6 = e.h(i8);
                                int size = ((c51) object).size();
                                iG = qq6.r(size, size, iH6, iA2);
                            } else {
                                iG = e.g((String) object) + e.h(i8) + iA2;
                            }
                            iA2 = iG;
                        }
                        break;
                    case 9:
                        if ((i7 & i) != 0) {
                            Object object2 = unsafe.getObject(fVar, j);
                            zaa zaaVarP = p(i6);
                            Class cls = j.a;
                            int iH7 = e.h(i8);
                            int iA3 = ((a) object2).a(zaaVarP);
                            iA2 = qq6.r(iA3, iA3, iH7, iA2);
                        }
                        break;
                    case 10:
                        if ((i7 & i) != 0) {
                            iA = e.a(i8, (c51) unsafe.getObject(fVar, j));
                            iA2 += iA;
                        }
                        break;
                    case 11:
                        if ((i7 & i) != 0) {
                            int i11 = unsafe.getInt(fVar, j);
                            iH2 = e.h(i8);
                            i2 = e.i(i11);
                            iA = i2 + iH2;
                            iA2 += iA;
                        }
                        break;
                    case 12:
                        if ((i7 & i) != 0) {
                            int i12 = unsafe.getInt(fVar, j);
                            iH2 = e.h(i8);
                            i2 = e.f(i12);
                            iA = i2 + iH2;
                            iA2 += iA;
                        }
                        break;
                    case 13:
                        if ((i7 & i) != 0) {
                            iA2 = qq6.a(i8, 4, iA2);
                        }
                        break;
                    case 14:
                        if ((i7 & i) != 0) {
                            c = '\b';
                            iA2 = qq6.a(i8, 8, iA2);
                        }
                        break;
                    case 15:
                        if ((i7 & i) != 0) {
                            int i13 = unsafe.getInt(fVar, j);
                            iH2 = e.h(i8);
                            i2 = e.i((i13 >> 31) ^ (i13 << 1));
                            iA = i2 + iH2;
                            iA2 += iA;
                        }
                        break;
                    case 16:
                        if ((i7 & i) != 0) {
                            long j4 = unsafe.getLong(fVar, j);
                            iH3 = e.h(i8);
                            iJ2 = e.j((j4 >> 63) ^ (j4 << 1));
                            iA = iJ2 + iH3;
                            iA2 += iA;
                        }
                        break;
                    case 17:
                        if ((i7 & i) != 0) {
                            iA = e.e(i8, (a) unsafe.getObject(fVar, j), p(i6));
                            iA2 += iA;
                        }
                        break;
                    case 18:
                        iA = j.f(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 19:
                        iA = j.d(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 20:
                        iA = j.j(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 21:
                        iA = j.t(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        iA = j.h(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        iA = j.f(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        iA = j.d(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        List list = (List) unsafe.getObject(fVar, j);
                        Class cls2 = j.a;
                        int size2 = list.size();
                        iA2 += size2 == 0 ? 0 : (e.h(i8) + 1) * size2;
                        break;
                    case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        iA = j.q(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        iA = j.l(i8, (List) unsafe.getObject(fVar, j), p(i6));
                        iA2 += iA;
                        break;
                    case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        iA = j.a(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        iA = j.r(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 30:
                        iA = j.b(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 31:
                        iA = j.d(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        iA = j.f(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 33:
                        iA = j.m(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 34:
                        iA = j.o(i8, (List) unsafe.getObject(fVar, j));
                        iA2 += iA;
                        break;
                    case 35:
                        int iG3 = j.g((List) unsafe.getObject(fVar, j));
                        if (iG3 > 0) {
                            iA2 = qq6.r(iG3, e.h(i8), iG3, iA2);
                        }
                        break;
                    case 36:
                        int iE3 = j.e((List) unsafe.getObject(fVar, j));
                        if (iE3 > 0) {
                            iA2 = qq6.r(iE3, e.h(i8), iE3, iA2);
                        }
                        break;
                    case 37:
                        int iK = j.k((List) unsafe.getObject(fVar, j));
                        if (iK > 0) {
                            iA2 = qq6.r(iK, e.h(i8), iK, iA2);
                        }
                        break;
                    case 38:
                        int iU = j.u((List) unsafe.getObject(fVar, j));
                        if (iU > 0) {
                            iA2 = qq6.r(iU, e.h(i8), iU, iA2);
                        }
                        break;
                    case 39:
                        int i14 = j.i((List) unsafe.getObject(fVar, j));
                        if (i14 > 0) {
                            iA2 = qq6.r(i14, e.h(i8), i14, iA2);
                        }
                        break;
                    case 40:
                        int iG4 = j.g((List) unsafe.getObject(fVar, j));
                        if (iG4 > 0) {
                            iA2 = qq6.r(iG4, e.h(i8), iG4, iA2);
                        }
                        break;
                    case 41:
                        int iE4 = j.e((List) unsafe.getObject(fVar, j));
                        if (iE4 > 0) {
                            iA2 = qq6.r(iE4, e.h(i8), iE4, iA2);
                        }
                        break;
                    case 42:
                        List list2 = (List) unsafe.getObject(fVar, j);
                        Class cls3 = j.a;
                        int size3 = list2.size();
                        if (size3 > 0) {
                            iA2 = qq6.r(size3, e.h(i8), size3, iA2);
                        }
                        break;
                    case 43:
                        int iS = j.s((List) unsafe.getObject(fVar, j));
                        if (iS > 0) {
                            iA2 = qq6.r(iS, e.h(i8), iS, iA2);
                        }
                        break;
                    case 44:
                        int iC = j.c((List) unsafe.getObject(fVar, j));
                        if (iC > 0) {
                            iA2 = qq6.r(iC, e.h(i8), iC, iA2);
                        }
                        break;
                    case 45:
                        int iE5 = j.e((List) unsafe.getObject(fVar, j));
                        if (iE5 > 0) {
                            iA2 = qq6.r(iE5, e.h(i8), iE5, iA2);
                        }
                        break;
                    case 46:
                        int iG5 = j.g((List) unsafe.getObject(fVar, j));
                        if (iG5 > 0) {
                            iA2 = qq6.r(iG5, e.h(i8), iG5, iA2);
                        }
                        break;
                    case 47:
                        int iN = j.n((List) unsafe.getObject(fVar, j));
                        if (iN > 0) {
                            iA2 = qq6.r(iN, e.h(i8), iN, iA2);
                        }
                        break;
                    case 48:
                        int iP = j.p((List) unsafe.getObject(fVar, j));
                        if (iP > 0) {
                            iA2 = qq6.r(iP, e.h(i8), iP, iA2);
                        }
                        break;
                    case 49:
                        List list3 = (List) unsafe.getObject(fVar, j);
                        zaa zaaVarP2 = p(i6);
                        Class cls4 = j.a;
                        int size4 = list3.size();
                        if (size4 == 0) {
                            iE = 0;
                        } else {
                            iE = 0;
                            for (int i15 = 0; i15 < size4; i15++) {
                                iE += e.e(i8, (a) list3.get(i15), zaaVarP2);
                            }
                        }
                        iA2 += iE;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(fVar, j);
                        Object objO = o(i6);
                        ip7Var.getClass();
                        ip7.a(object3, objO);
                        break;
                    case 51:
                        if (s(i8, fVar, i6)) {
                            c = '\b';
                            iA2 = qq6.a(i8, 8, iA2);
                        }
                        break;
                    case 52:
                        if (s(i8, fVar, i6)) {
                            iA2 = qq6.a(i8, 4, iA2);
                        }
                        break;
                    case 53:
                        if (s(i8, fVar, i6)) {
                            long jB = B(fVar, j);
                            iH3 = e.h(i8);
                            iJ2 = e.j(jB);
                            iA = iJ2 + iH3;
                            iA2 += iA;
                        }
                        break;
                    case 54:
                        if (s(i8, fVar, i6)) {
                            long jB2 = B(fVar, j);
                            iH3 = e.h(i8);
                            iJ2 = e.j(jB2);
                            iA = iJ2 + iH3;
                            iA2 += iA;
                        }
                        break;
                    case 55:
                        if (s(i8, fVar, i6)) {
                            int iA4 = A(fVar, j);
                            iH2 = e.h(i8);
                            i2 = e.f(iA4);
                            iA = i2 + iH2;
                            iA2 += iA;
                        }
                        break;
                    case 56:
                        if (s(i8, fVar, i6)) {
                            iA = e.d(i8);
                            iA2 += iA;
                        }
                        break;
                    case 57:
                        if (s(i8, fVar, i6)) {
                            iA = e.c(i8);
                            iA2 += iA;
                        }
                        break;
                    case 58:
                        if (s(i8, fVar, i6)) {
                            iA2 = qq6.a(i8, 1, iA2);
                        }
                        break;
                    case 59:
                        if (s(i8, fVar, i6)) {
                            Object object4 = unsafe.getObject(fVar, j);
                            if (object4 instanceof c51) {
                                int iH8 = e.h(i8);
                                int size5 = ((c51) object4).size();
                                iG = qq6.r(size5, size5, iH8, iA2);
                            } else {
                                iG = e.g((String) object4) + e.h(i8) + iA2;
                            }
                            iA2 = iG;
                        }
                        break;
                    case 60:
                        if (s(i8, fVar, i6)) {
                            Object object5 = unsafe.getObject(fVar, j);
                            zaa zaaVarP3 = p(i6);
                            Class cls5 = j.a;
                            int iH9 = e.h(i8);
                            int iA5 = ((a) object5).a(zaaVarP3);
                            iA2 = qq6.r(iA5, iA5, iH9, iA2);
                        }
                        break;
                    case 61:
                        if (s(i8, fVar, i6)) {
                            iA = e.a(i8, (c51) unsafe.getObject(fVar, j));
                            iA2 += iA;
                        }
                        break;
                    case 62:
                        if (s(i8, fVar, i6)) {
                            int iA6 = A(fVar, j);
                            iH2 = e.h(i8);
                            i2 = e.i(iA6);
                            iA = i2 + iH2;
                            iA2 += iA;
                        }
                        break;
                    case 63:
                        if (s(i8, fVar, i6)) {
                            int iA7 = A(fVar, j);
                            iH2 = e.h(i8);
                            i2 = e.f(iA7);
                            iA = i2 + iH2;
                            iA2 += iA;
                        }
                        break;
                    case 64:
                        if (s(i8, fVar, i6)) {
                            iA2 = qq6.a(i8, 4, iA2);
                        }
                        break;
                    case 65:
                        if (s(i8, fVar, i6)) {
                            c = '\b';
                            iA2 = qq6.a(i8, 8, iA2);
                        }
                        break;
                    case 66:
                        if (s(i8, fVar, i6)) {
                            int iA8 = A(fVar, j);
                            iH2 = e.h(i8);
                            i2 = e.i((iA8 >> 31) ^ (iA8 << 1));
                            iA = i2 + iH2;
                            iA2 += iA;
                        }
                        break;
                    case 67:
                        if (s(i8, fVar, i6)) {
                            long jB3 = B(fVar, j);
                            iH3 = e.h(i8);
                            iJ2 = e.j((jB3 >> 63) ^ (jB3 << 1));
                            iA = iJ2 + iH3;
                            iA2 += iA;
                        }
                        break;
                    case 68:
                        if (s(i8, fVar, i6)) {
                            iA = e.e(i8, (a) unsafe.getObject(fVar, j), p(i6));
                            iA2 += iA;
                        }
                        break;
                    default:
                        break;
                }
                i6 += 3;
                kVar2 = kVar;
            }
            ((m) kVar2).getClass();
            return fVar.unknownFields.b() + iA2;
        }
        int i16 = 0;
        int iA9 = 0;
        while (i16 < iArr.length) {
            int iR3 = R(i16);
            int iQ2 = Q(iR3);
            int i17 = iArr[i16];
            int i18 = i3;
            long j5 = iR3 & i3;
            if (iQ2 >= hy4.b.a && iQ2 <= hy4.c.a) {
                int i19 = iArr[i16 + 2];
            }
            switch (iQ2) {
                case 0:
                    if (q(i16, fVar)) {
                        iA9 = qq6.a(i17, 8, iA9);
                    }
                    break;
                case 1:
                    if (q(i16, fVar)) {
                        iA9 = qq6.a(i17, 4, iA9);
                    }
                    break;
                case 2:
                    if (q(i16, fVar)) {
                        long jI = gjc.i(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.j(jI);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 3:
                    if (q(i16, fVar)) {
                        long jI2 = gjc.i(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.j(jI2);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 4:
                    if (q(i16, fVar)) {
                        int iH10 = gjc.h(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.f(iH10);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 5:
                    if (q(i16, fVar)) {
                        iD = e.d(i17);
                        iA9 += iD;
                    }
                    break;
                case 6:
                    if (q(i16, fVar)) {
                        iD = e.c(i17);
                        iA9 += iD;
                    }
                    break;
                case 7:
                    int i20 = i4;
                    if (q(i16, fVar)) {
                        iA9 = qq6.a(i17, i20, iA9);
                    }
                    break;
                case 8:
                    if (q(i16, fVar)) {
                        Object objJ = gjc.j(fVar, j5);
                        if (objJ instanceof c51) {
                            int iH11 = e.h(i17);
                            int size6 = ((c51) objJ).size();
                            iR = qq6.r(size6, size6, iH11, iA9);
                            iA9 = iR;
                        } else {
                            iH5 = e.h(i17);
                            iG2 = e.g((String) objJ);
                            iA9 = iG2 + iH5 + iA9;
                        }
                    }
                    break;
                case 9:
                    if (q(i16, fVar)) {
                        Object objJ2 = gjc.j(fVar, j5);
                        zaa zaaVarP4 = p(i16);
                        Class cls6 = j.a;
                        int iH12 = e.h(i17);
                        int iA10 = ((a) objJ2).a(zaaVarP4);
                        iA9 = qq6.r(iA10, iA10, iH12, iA9);
                    }
                    break;
                case 10:
                    if (q(i16, fVar)) {
                        iD = e.a(i17, (c51) gjc.j(fVar, j5));
                        iA9 += iD;
                    }
                    break;
                case 11:
                    if (q(i16, fVar)) {
                        int iH13 = gjc.h(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.i(iH13);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 12:
                    if (q(i16, fVar)) {
                        int iH14 = gjc.h(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.f(iH14);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 13:
                    if (q(i16, fVar)) {
                        iA9 = qq6.a(i17, 4, iA9);
                    }
                    break;
                case 14:
                    if (q(i16, fVar)) {
                        iA9 = qq6.a(i17, 8, iA9);
                    }
                    break;
                case 15:
                    if (q(i16, fVar)) {
                        int iH15 = gjc.h(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.i((iH15 >> 31) ^ (iH15 << 1));
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 16:
                    int i21 = i4;
                    if (q(i16, fVar)) {
                        long jI3 = gjc.i(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.j((jI3 >> 63) ^ (jI3 << i21));
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 17:
                    if (q(i16, fVar)) {
                        iD = e.e(i17, (a) gjc.j(fVar, j5), p(i16));
                        iA9 += iD;
                    }
                    break;
                case 18:
                    iD = j.f(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 19:
                    iD = j.d(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 20:
                    iD = j.j(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 21:
                    iD = j.t(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    iD = j.h(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    iD = j.f(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    iD = j.d(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    List list4 = (List) gjc.j(fVar, j5);
                    Class cls7 = j.a;
                    int size7 = list4.size();
                    iD = size7 == 0 ? 0 : (e.h(i17) + 1) * size7;
                    iA9 += iD;
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    iD = j.q(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    iD = j.l(i17, (List) gjc.j(fVar, j5), p(i16));
                    iA9 += iD;
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    iD = j.a(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    iD = j.r(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 30:
                    iD = j.b(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 31:
                    iD = j.d(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    iD = j.f(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 33:
                    iD = j.m(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 34:
                    iD = j.o(i17, (List) gjc.j(fVar, j5));
                    iA9 += iD;
                    break;
                case 35:
                    int iG6 = j.g((List) unsafe.getObject(fVar, j5));
                    if (iG6 > 0) {
                        iA9 = qq6.r(iG6, e.h(i17), iG6, iA9);
                    }
                    break;
                case 36:
                    int iE6 = j.e((List) unsafe.getObject(fVar, j5));
                    if (iE6 > 0) {
                        iA9 = qq6.r(iE6, e.h(i17), iE6, iA9);
                    }
                    break;
                case 37:
                    int iK2 = j.k((List) unsafe.getObject(fVar, j5));
                    if (iK2 > 0) {
                        iA9 = qq6.r(iK2, e.h(i17), iK2, iA9);
                    }
                    break;
                case 38:
                    int iU2 = j.u((List) unsafe.getObject(fVar, j5));
                    if (iU2 > 0) {
                        iA9 = qq6.r(iU2, e.h(i17), iU2, iA9);
                    }
                    break;
                case 39:
                    int i22 = j.i((List) unsafe.getObject(fVar, j5));
                    if (i22 > 0) {
                        iA9 = qq6.r(i22, e.h(i17), i22, iA9);
                    }
                    break;
                case 40:
                    int iG7 = j.g((List) unsafe.getObject(fVar, j5));
                    if (iG7 > 0) {
                        iA9 = qq6.r(iG7, e.h(i17), iG7, iA9);
                    }
                    break;
                case 41:
                    int iE7 = j.e((List) unsafe.getObject(fVar, j5));
                    if (iE7 > 0) {
                        iA9 = qq6.r(iE7, e.h(i17), iE7, iA9);
                    }
                    break;
                case 42:
                    List list5 = (List) unsafe.getObject(fVar, j5);
                    Class cls8 = j.a;
                    int size8 = list5.size();
                    if (size8 > 0) {
                        iA9 = qq6.r(size8, e.h(i17), size8, iA9);
                    }
                    break;
                case 43:
                    int iS2 = j.s((List) unsafe.getObject(fVar, j5));
                    if (iS2 > 0) {
                        iA9 = qq6.r(iS2, e.h(i17), iS2, iA9);
                    }
                    break;
                case 44:
                    int iC2 = j.c((List) unsafe.getObject(fVar, j5));
                    if (iC2 > 0) {
                        iA9 = qq6.r(iC2, e.h(i17), iC2, iA9);
                    }
                    break;
                case 45:
                    int iE8 = j.e((List) unsafe.getObject(fVar, j5));
                    if (iE8 > 0) {
                        iA9 = qq6.r(iE8, e.h(i17), iE8, iA9);
                    }
                    break;
                case 46:
                    int iG8 = j.g((List) unsafe.getObject(fVar, j5));
                    if (iG8 > 0) {
                        iA9 = qq6.r(iG8, e.h(i17), iG8, iA9);
                    }
                    break;
                case 47:
                    int iN2 = j.n((List) unsafe.getObject(fVar, j5));
                    if (iN2 > 0) {
                        iA9 = qq6.r(iN2, e.h(i17), iN2, iA9);
                    }
                    break;
                case 48:
                    int iP2 = j.p((List) unsafe.getObject(fVar, j5));
                    if (iP2 > 0) {
                        iA9 = qq6.r(iP2, e.h(i17), iP2, iA9);
                    }
                    break;
                case 49:
                    List list6 = (List) gjc.j(fVar, j5);
                    zaa zaaVarP5 = p(i16);
                    Class cls9 = j.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        iE2 = 0;
                    } else {
                        int i23 = 0;
                        iE2 = 0;
                        while (i23 < size9) {
                            iE2 = e.e(i17, (a) list6.get(i23), zaaVarP5) + iE2;
                            i23++;
                            i4 = i4;
                        }
                    }
                    iA9 = iE2 + iA9;
                    break;
                case 50:
                    Object objJ3 = gjc.j(fVar, j5);
                    Object objO2 = o(i16);
                    ip7Var.getClass();
                    ip7.a(objJ3, objO2);
                    break;
                case 51:
                    if (s(i17, fVar, i16)) {
                        iA9 = qq6.a(i17, 8, iA9);
                    }
                    break;
                case 52:
                    if (s(i17, fVar, i16)) {
                        iA9 = qq6.a(i17, 4, iA9);
                    }
                    break;
                case 53:
                    if (s(i17, fVar, i16)) {
                        long jB4 = B(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.j(jB4);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 54:
                    if (s(i17, fVar, i16)) {
                        long jB5 = B(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.j(jB5);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 55:
                    if (s(i17, fVar, i16)) {
                        int iA11 = A(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.f(iA11);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 56:
                    if (s(i17, fVar, i16)) {
                        iD = e.d(i17);
                        iA9 += iD;
                    }
                    break;
                case 57:
                    if (s(i17, fVar, i16)) {
                        iD = e.c(i17);
                        iA9 += iD;
                    }
                    break;
                case 58:
                    if (s(i17, fVar, i16)) {
                        iA9 = qq6.a(i17, i4, iA9);
                    }
                    break;
                case 59:
                    if (s(i17, fVar, i16)) {
                        Object objJ4 = gjc.j(fVar, j5);
                        if (objJ4 instanceof c51) {
                            int iH16 = e.h(i17);
                            int size10 = ((c51) objJ4).size();
                            iR = qq6.r(size10, size10, iH16, iA9);
                            iA9 = iR;
                        } else {
                            iH5 = e.h(i17);
                            iG2 = e.g((String) objJ4);
                            iA9 = iG2 + iH5 + iA9;
                        }
                    }
                    break;
                case 60:
                    if (s(i17, fVar, i16)) {
                        Object objJ5 = gjc.j(fVar, j5);
                        zaa zaaVarP6 = p(i16);
                        Class cls10 = j.a;
                        int iH17 = e.h(i17);
                        int iA12 = ((a) objJ5).a(zaaVarP6);
                        iA9 = qq6.r(iA12, iA12, iH17, iA9);
                    }
                    break;
                case 61:
                    if (s(i17, fVar, i16)) {
                        iD = e.a(i17, (c51) gjc.j(fVar, j5));
                        iA9 += iD;
                    }
                    break;
                case 62:
                    if (s(i17, fVar, i16)) {
                        int iA13 = A(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.i(iA13);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 63:
                    if (s(i17, fVar, i16)) {
                        int iA14 = A(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.f(iA14);
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 64:
                    if (s(i17, fVar, i16)) {
                        iA9 = qq6.a(i17, 4, iA9);
                    }
                    break;
                case 65:
                    if (s(i17, fVar, i16)) {
                        iA9 = qq6.a(i17, 8, iA9);
                    }
                    break;
                case 66:
                    if (s(i17, fVar, i16)) {
                        int iA15 = A(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.i((iA15 >> 31) ^ (iA15 << 1));
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 67:
                    if (s(i17, fVar, i16)) {
                        long jB6 = B(fVar, j5);
                        iH4 = e.h(i17);
                        iJ3 = e.j((jB6 >> 63) ^ (jB6 << i4));
                        iA9 += iJ3 + iH4;
                    }
                    break;
                case 68:
                    if (s(i17, fVar, i16)) {
                        iD = e.e(i17, (a) gjc.j(fVar, j5), p(i16));
                        iA9 += iD;
                    }
                    break;
            }
            i16 += 3;
            i3 = i18;
            i4 = 1;
        }
        ((m) kVar2).getClass();
        return fVar.unknownFields.b() + iA9;
    }

    @Override // defpackage.zaa
    public final void i(Object obj, byte[] bArr, int i, int i2, e40 e40Var) throws InvalidProtocolBufferException {
        int i3;
        int iN;
        Object obj2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Object obj3;
        Object obj4;
        Object obj5;
        int i9;
        int i10;
        int i11;
        h hVar = this;
        Object obj6 = obj;
        byte[] bArr2 = bArr;
        int i12 = i2;
        e40 e40Var2 = e40Var;
        if (!hVar.g) {
            E(obj6, bArr, i, i12, 0, e40Var);
            return;
        }
        l(obj6);
        int iJ = i;
        int i13 = -1;
        int i14 = 0;
        int i15 = 1048575;
        int i16 = 0;
        while (true) {
            Unsafe unsafe = p;
            if (iJ >= i12) {
                Object obj7 = obj6;
                int i17 = i12;
                int i18 = i15;
                int i19 = i16;
                if (i18 != 1048575) {
                    unsafe.putInt(obj7, i18, i19);
                }
                if (iJ != i17) {
                    throw InvalidProtocolBufferException.f();
                }
                return;
            }
            int iK = iJ + 1;
            int i20 = bArr2[iJ];
            if (i20 < 0) {
                iK = tpd.k(i20, bArr2, iK, e40Var2);
                i20 = e40Var2.a;
            }
            i13 = i20 >>> 3;
            int i21 = i20 & 7;
            int i22 = hVar.d;
            int i23 = hVar.c;
            if (i13 > i13) {
                iN = (i13 < i23 || i13 > i22) ? -1 : hVar.N(i13, i14 / 3);
                i3 = 0;
            } else if (i13 < i23 || i13 > i22) {
                i3 = 0;
                iN = -1;
            } else {
                i3 = 0;
                iN = hVar.N(i13, 0);
            }
            int i24 = iN;
            if (i24 == -1) {
                int i25 = iK;
                obj2 = obj6;
                i4 = i25;
                i5 = i20;
                i6 = i13;
                i7 = i3;
            } else {
                int[] iArr = hVar.a;
                int i26 = iArr[i24 + 1];
                int iQ = Q(i26);
                int i27 = i20;
                long j = i26 & 1048575;
                if (iQ <= 17) {
                    int i28 = iArr[i24 + 2];
                    int i29 = 1 << (i28 >>> 20);
                    int i30 = i28 & 1048575;
                    int i31 = 1048575;
                    if (i30 != i15) {
                        if (i15 != 1048575) {
                            unsafe.putInt(obj6, i15, i16);
                            i31 = 1048575;
                        }
                        if (i30 != i31) {
                            i16 = unsafe.getInt(obj6, i30);
                        }
                        i15 = i30;
                    }
                    switch (iQ) {
                        case 0:
                            i8 = iK;
                            if (i21 != 1) {
                                obj4 = obj6;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                gjc.c.g(obj6, j, Double.longBitsToDouble(tpd.f(bArr2, i8)));
                                i16 |= i29;
                                obj6 = obj6;
                                iJ = i8 + 8;
                                i12 = i2;
                                i14 = i24;
                            }
                            break;
                        case 1:
                            i8 = iK;
                            if (i21 != 5) {
                                obj4 = obj6;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                gjc.c.h(obj6, j, Float.intBitsToFloat(tpd.e(bArr2, i8)));
                                iJ = i8 + 4;
                                i16 |= i29;
                                i12 = i2;
                                i14 = i24;
                            }
                            break;
                        case 2:
                        case 3:
                            i8 = iK;
                            if (i21 != 0) {
                                obj4 = obj6;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                int iN2 = tpd.n(bArr2, i8, e40Var2);
                                unsafe.putLong(obj6, j, e40Var2.b);
                                i16 |= i29;
                                iJ = iN2;
                                i13 = i13;
                                i14 = i24;
                                i12 = i2;
                            }
                            break;
                        case 4:
                        case 11:
                            i8 = iK;
                            if (i21 != 0) {
                                obj4 = obj6;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                int iL = tpd.l(bArr2, i8, e40Var2);
                                unsafe.putInt(obj6, j, e40Var2.a);
                                i16 |= i29;
                                i12 = i2;
                                iJ = iL;
                                i14 = i24;
                            }
                            break;
                        case 5:
                        case 14:
                            obj3 = obj6;
                            i31 = i31;
                            i8 = iK;
                            if (i21 != 1) {
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                obj6 = obj3;
                                unsafe.putLong(obj6, j, tpd.f(bArr2, i8));
                                iJ = i8 + 8;
                                i16 |= i29;
                                i12 = i2;
                                i14 = i24;
                            }
                            break;
                        case 6:
                        case 13:
                            obj3 = obj6;
                            i31 = i31;
                            i8 = iK;
                            if (i21 != 5) {
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                unsafe.putInt(obj3, j, tpd.e(bArr2, i8));
                                iJ = i8 + 4;
                                i16 |= i29;
                                i12 = i2;
                                obj6 = obj3;
                                i14 = i24;
                            }
                            break;
                        case 7:
                            obj3 = obj6;
                            i31 = i31;
                            i8 = iK;
                            if (i21 != 0) {
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                iJ = tpd.n(bArr2, i8, e40Var2);
                                gjc.c.e(obj3, j, e40Var2.b != 0);
                                i16 |= i29;
                                i12 = i2;
                                obj6 = obj3;
                                i14 = i24;
                            }
                            break;
                        case 8:
                            obj3 = obj6;
                            i31 = i31;
                            i8 = iK;
                            if (i21 != 2) {
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                iJ = (i26 & 536870912) == 0 ? tpd.h(bArr2, i8, e40Var2) : tpd.i(bArr2, i8, e40Var2);
                                unsafe.putObject(obj3, j, e40Var2.c);
                                i16 |= i29;
                                i12 = i2;
                                obj6 = obj3;
                                i14 = i24;
                            }
                            break;
                        case 9:
                            obj3 = obj6;
                            if (i21 != 2) {
                                i8 = iK;
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                Object objW = hVar.w(i24, obj3);
                                int iO = tpd.o(objW, hVar.p(i24), bArr2, iK, i12, e40Var2);
                                hVar.O(i24, obj3, objW);
                                i16 |= i29;
                                i12 = i2;
                                iJ = iO;
                                obj6 = obj3;
                                i14 = i24;
                            }
                            break;
                        case 10:
                            obj3 = obj6;
                            if (i21 != 2) {
                                i8 = iK;
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                iJ = tpd.d(bArr2, iK, e40Var2);
                                unsafe.putObject(obj3, j, e40Var2.c);
                                i16 |= i29;
                                obj6 = obj3;
                                i14 = i24;
                            }
                            break;
                        case 12:
                            obj3 = obj6;
                            if (i21 != 0) {
                                i8 = iK;
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                iJ = tpd.l(bArr2, iK, e40Var2);
                                unsafe.putInt(obj3, j, e40Var2.a);
                                i16 |= i29;
                                obj6 = obj3;
                                i14 = i24;
                            }
                            break;
                        case 15:
                            obj3 = obj6;
                            if (i21 != 0) {
                                i8 = iK;
                                obj4 = obj3;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                iJ = tpd.l(bArr2, iK, e40Var2);
                                unsafe.putInt(obj3, j, cu2.g(e40Var2.a));
                                i16 |= i29;
                                obj6 = obj3;
                                i14 = i24;
                            }
                            break;
                        case 16:
                            if (i21 != 0) {
                                i31 = i31;
                                obj4 = obj6;
                                i8 = iK;
                                i5 = i27 == true ? 1 : 0;
                                obj2 = obj4;
                                i4 = i8;
                                i6 = i13;
                                i7 = i24;
                            } else {
                                int iN3 = tpd.n(bArr2, iK, e40Var2);
                                unsafe.putLong(obj6, j, cu2.i(e40Var2.b));
                                i16 |= i29;
                                iJ = iN3;
                                i14 = i24;
                            }
                            break;
                        default:
                            obj4 = obj6;
                            i31 = i31;
                            i8 = iK;
                            i5 = i27 == true ? 1 : 0;
                            obj2 = obj4;
                            i4 = i8;
                            i6 = i13;
                            i7 = i24;
                            break;
                    }
                } else {
                    Object obj8 = obj6;
                    int i32 = iK;
                    if (iQ != 27) {
                        i5 = i27 == true ? 1 : 0;
                        if (iQ <= 49) {
                            i10 = i15;
                            i11 = i16;
                            i6 = i13;
                            int iF = hVar.F(obj, bArr, i32, i2, i5 == true ? 1 : 0, i21, i24, i26, iQ, j, e40Var);
                            obj6 = obj;
                            i7 = i24;
                            if (iF != i32) {
                                bArr2 = bArr;
                                i12 = i2;
                                e40Var2 = e40Var;
                                iJ = iF;
                                i14 = i7;
                                i15 = i10;
                                i13 = i6;
                                i16 = i11;
                            } else {
                                obj2 = obj6;
                                i4 = iF;
                                i15 = i10;
                                i16 = i11;
                            }
                        } else {
                            i9 = i32;
                            i10 = i15;
                            obj5 = obj;
                            i6 = i13;
                            i7 = i24;
                            i11 = i16;
                            if (iQ != 50) {
                                int iD = hVar.D(obj5, bArr, i9, i2, i5 == true ? 1 : 0, i6, i21, i26, iQ, j, i7, e40Var);
                                obj2 = obj5;
                                if (iD != i9) {
                                    hVar = this;
                                    i12 = i2;
                                    e40Var2 = e40Var;
                                    obj6 = obj2;
                                    iJ = iD;
                                    i14 = i7;
                                    i15 = i10;
                                    i13 = i6;
                                    i16 = i11;
                                    bArr2 = bArr;
                                } else {
                                    i4 = iD;
                                    i15 = i10;
                                    i16 = i11;
                                }
                            } else if (i21 == 2) {
                                hVar.C(j, obj5, i7);
                                throw null;
                            }
                        }
                    } else if (i21 == 2) {
                        rb6 rb6VarD = (rb6) unsafe.getObject(obj8, j);
                        if (!((y3) rb6VarD).a) {
                            int size = rb6VarD.size();
                            rb6VarD = rb6VarD.d(size == 0 ? 10 : size * 2);
                            unsafe.putObject(obj8, j, rb6VarD);
                        }
                        iJ = tpd.g(hVar.p(i24), i27 == true ? 1 : 0, bArr2, i32, i2, rb6VarD, e40Var2);
                        obj6 = obj;
                        bArr2 = bArr;
                        i12 = i2;
                        e40Var2 = e40Var;
                        i14 = i24;
                    } else {
                        obj5 = obj;
                        i5 = i27 == true ? 1 : 0;
                        i9 = i32;
                        i10 = i15;
                        i11 = i16;
                        i6 = i13;
                        i7 = i24;
                    }
                    obj2 = obj5;
                    i4 = i9;
                    i15 = i10;
                    i16 = i11;
                }
            }
            f fVar = (f) obj2;
            l lVarC = fVar.unknownFields;
            if (lVarC == l.f) {
                lVarC = l.c();
                fVar.unknownFields = lVarC;
            }
            bArr2 = bArr;
            e40Var2 = e40Var;
            iJ = tpd.j(i5 == true ? 1 : 0, bArr, i4, i2, lVarC, e40Var);
            i12 = i2;
            obj6 = obj2;
            i14 = i7;
            i13 = i6;
            hVar = this;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:191:0x0769 A[PHI: r9
      0x0769: PHI (r9v49 boolean) = 
      (r9v5 boolean)
      (r9v5 boolean)
      (r9v6 boolean)
      (r9v6 boolean)
      (r9v7 boolean)
      (r9v8 boolean)
      (r9v10 boolean)
      (r9v11 boolean)
      (r9v12 boolean)
      (r9v14 boolean)
      (r9v15 boolean)
      (r9v16 boolean)
      (r9v17 boolean)
      (r9v18 boolean)
      (r9v19 boolean)
      (r9v20 boolean)
      (r9v21 boolean)
      (r9v22 boolean)
      (r9v23 boolean)
      (r9v24 boolean)
      (r9v25 boolean)
      (r9v26 boolean)
      (r9v27 boolean)
      (r9v28 boolean)
      (r9v44 boolean)
      (r9v45 boolean)
      (r9v45 boolean)
      (r9v46 boolean)
      (r9v48 boolean)
      (r9v50 boolean)
     binds: [B:313:0x0b3b, B:314:0x0b3d, B:310:0x0b2b, B:311:0x0b2d, B:308:0x0b26, B:307:0x0b19, B:285:0x0aab, B:283:0x0a9c, B:273:0x0a66, B:271:0x0a50, B:265:0x0a2f, B:264:0x0a21, B:263:0x0a13, B:262:0x0a05, B:261:0x09f7, B:260:0x09e9, B:259:0x09db, B:258:0x09cd, B:254:0x0994, B:253:0x0986, B:252:0x0978, B:251:0x096a, B:250:0x095c, B:249:0x094e, B:220:0x0818, B:217:0x0805, B:218:0x0807, B:215:0x07f3, B:193:0x0770, B:190:0x075e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.zaa
    public final void j(Object obj, yn7 yn7Var) throws CodedOutputStream$OutOfSpaceException {
        int i;
        boolean z;
        char c;
        boolean z2;
        boolean z3;
        int i2;
        yn7Var.getClass();
        e eVar = (e) yn7Var.b;
        k kVar = this.m;
        ip7 ip7Var = this.n;
        int i3 = 1048575;
        boolean z4 = true;
        boolean z5 = this.g;
        int[] iArr = this.a;
        if (z5) {
            int length = iArr.length;
            int i4 = 0;
            while (i4 < length) {
                int iR = R(i4);
                int i5 = iArr[i4];
                switch (Q(iR)) {
                    case 0:
                        i2 = i3;
                        if (q(i4, obj)) {
                            long jDoubleToRawLongBits = Double.doubleToRawLongBits(gjc.c.c(obj, iR & i2));
                            eVar.p(i5, 1);
                            eVar.n(jDoubleToRawLongBits);
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 1:
                        i2 = i3;
                        if (q(i4, obj)) {
                            int iFloatToRawIntBits = Float.floatToRawIntBits(gjc.c.d(obj, iR & i2));
                            eVar.p(i5, 5);
                            eVar.m(iFloatToRawIntBits);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 2:
                        i2 = i3;
                        if (q(i4, obj)) {
                            long jI = gjc.i(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.r(jI);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 3:
                        i2 = i3;
                        if (q(i4, obj)) {
                            long jI2 = gjc.i(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.r(jI2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 4:
                        i2 = i3;
                        if (q(i4, obj)) {
                            int iH = gjc.h(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.o(iH);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 5:
                        i2 = i3;
                        if (q(i4, obj)) {
                            long jI3 = gjc.i(obj, iR & i2);
                            eVar.p(i5, 1);
                            eVar.n(jI3);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 6:
                        i2 = i3;
                        if (q(i4, obj)) {
                            int iH2 = gjc.h(obj, iR & i2);
                            eVar.p(i5, 5);
                            eVar.m(iH2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 7:
                        i2 = i3;
                        if (q(i4, obj)) {
                            boolean zA = gjc.c.a(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.k(zA ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 8:
                        i2 = i3;
                        if (q(i4, obj)) {
                            S(i5, gjc.j(obj, iR & i2), yn7Var);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 9:
                        i2 = i3;
                        if (q(i4, obj)) {
                            yn7Var.P(i5, gjc.j(obj, iR & i2), p(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 10:
                        i2 = i3;
                        if (q(i4, obj)) {
                            yn7Var.N(i5, (c51) gjc.j(obj, iR & i2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 11:
                        i2 = i3;
                        if (q(i4, obj)) {
                            int iH3 = gjc.h(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.q(iH3);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 12:
                        i2 = i3;
                        if (q(i4, obj)) {
                            int iH4 = gjc.h(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.o(iH4);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 13:
                        i2 = i3;
                        if (q(i4, obj)) {
                            int iH5 = gjc.h(obj, iR & i2);
                            eVar.p(i5, 5);
                            eVar.m(iH5);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 14:
                        i2 = i3;
                        if (q(i4, obj)) {
                            long jI4 = gjc.i(obj, iR & i2);
                            eVar.p(i5, 1);
                            eVar.n(jI4);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 15:
                        i2 = i3;
                        if (q(i4, obj)) {
                            int iH6 = gjc.h(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.q((iH6 >> 31) ^ (iH6 << 1));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 16:
                        i2 = i3;
                        if (q(i4, obj)) {
                            long jI5 = gjc.i(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.r((jI5 << 1) ^ (jI5 >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 17:
                        i2 = i3;
                        if (q(i4, obj)) {
                            yn7Var.O(i5, gjc.j(obj, iR & i2), p(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 18:
                        i2 = i3;
                        j.A(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 19:
                        i2 = i3;
                        j.E(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 20:
                        i2 = i3;
                        j.H(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 21:
                        i2 = i3;
                        j.P(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        i2 = i3;
                        j.G(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        i2 = i3;
                        j.D(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        i2 = i3;
                        j.C(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        i2 = i3;
                        j.y(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        i2 = i3;
                        j.N(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        i2 = i3;
                        j.I(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, p(i4));
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        i2 = i3;
                        j.z(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        i2 = i3;
                        j.O(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 30:
                        i2 = i3;
                        j.B(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 31:
                        i2 = i3;
                        j.J(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        i2 = i3;
                        j.K(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 33:
                        i2 = i3;
                        j.L(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 34:
                        i2 = i3;
                        j.M(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, false);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 35:
                        i2 = i3;
                        j.A(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 36:
                        i2 = i3;
                        j.E(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 37:
                        i2 = i3;
                        j.H(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 38:
                        i2 = i3;
                        j.P(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 39:
                        i2 = i3;
                        j.G(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 40:
                        i2 = i3;
                        j.D(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 41:
                        i2 = i3;
                        j.C(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 42:
                        i2 = i3;
                        j.y(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 43:
                        i2 = i3;
                        j.O(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 44:
                        i2 = i3;
                        j.B(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 45:
                        i2 = i3;
                        j.J(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 46:
                        i2 = i3;
                        j.K(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 47:
                        i2 = i3;
                        j.L(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 48:
                        i2 = i3;
                        j.M(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, true);
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 49:
                        i2 = i3;
                        j.F(iArr[i4], (List) gjc.j(obj, iR & i2), yn7Var, p(i4));
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 50:
                        i2 = i3;
                        if (gjc.j(obj, iR & i2) != null) {
                            Object objO = o(i4);
                            ip7Var.getClass();
                            hh3.y(objO);
                            throw null;
                        }
                        continue;
                        i4 += 3;
                        i3 = i2;
                        break;
                        break;
                    case 51:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) gjc.j(obj, iR & i2)).doubleValue());
                            eVar.p(i5, 1);
                            eVar.n(jDoubleToRawLongBits2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 52:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            int iFloatToRawIntBits2 = Float.floatToRawIntBits(((Float) gjc.j(obj, iR & i2)).floatValue());
                            eVar.p(i5, 5);
                            eVar.m(iFloatToRawIntBits2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 53:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            long jB = B(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.r(jB);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 54:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            long jB2 = B(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.r(jB2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 55:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            int iA = A(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.o(iA);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 56:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            long jB3 = B(obj, iR & i2);
                            eVar.p(i5, 1);
                            eVar.n(jB3);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 57:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            int iA2 = A(obj, iR & i2);
                            eVar.p(i5, 5);
                            eVar.m(iA2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 58:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            boolean zBooleanValue = ((Boolean) gjc.j(obj, iR & i2)).booleanValue();
                            eVar.p(i5, 0);
                            eVar.k(zBooleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 59:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            S(i5, gjc.j(obj, iR & i2), yn7Var);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 60:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            yn7Var.P(i5, gjc.j(obj, iR & i2), p(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 61:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            yn7Var.N(i5, (c51) gjc.j(obj, iR & i2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 62:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            int iA3 = A(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.q(iA3);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 63:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            int iA4 = A(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.o(iA4);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 64:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            int iA5 = A(obj, iR & i2);
                            eVar.p(i5, 5);
                            eVar.m(iA5);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 65:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            long jB4 = B(obj, iR & i2);
                            eVar.p(i5, 1);
                            eVar.n(jB4);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 66:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            int iA6 = A(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.q((iA6 >> 31) ^ (iA6 << 1));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 67:
                        i2 = i3;
                        if (s(i5, obj, i4)) {
                            long jB5 = B(obj, iR & i2);
                            eVar.p(i5, 0);
                            eVar.r((jB5 << 1) ^ (jB5 >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                    case 68:
                        if (s(i5, obj, i4)) {
                            i2 = i3;
                            yn7Var.O(i5, gjc.j(obj, iR & i3), p(i4));
                        }
                        i4 += 3;
                        i3 = i2;
                        break;
                }
                i2 = i3;
                i4 += 3;
                i3 = i2;
            }
            ((m) kVar).getClass();
            ((f) obj).unknownFields.e(yn7Var);
            return;
        }
        int length2 = iArr.length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i6 < length2) {
            int iR2 = R(i6);
            int i9 = iArr[i6];
            int iQ = Q(iR2);
            boolean z6 = z4;
            Unsafe unsafe = p;
            if (iQ <= 17) {
                int i10 = iArr[i6 + 2];
                int i11 = i10 & 1048575;
                if (i11 != i8) {
                    i7 = unsafe.getInt(obj, i11);
                    i8 = i11;
                }
                i = (z6 ? 1 : 0) << (i10 >>> 20);
            } else {
                i = 0;
            }
            long j = iR2 & 1048575;
            switch (iQ) {
                case 0:
                    z = false;
                    c = 5;
                    if ((i & i7) != 0) {
                        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(gjc.c.c(obj, j));
                        z2 = true;
                        eVar.p(i9, 1);
                        eVar.n(jDoubleToRawLongBits3);
                    } else {
                        z2 = true;
                    }
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 1:
                    z = false;
                    if ((i & i7) != 0) {
                        int iFloatToRawIntBits3 = Float.floatToRawIntBits(gjc.c.d(obj, j));
                        c = 5;
                        eVar.p(i9, 5);
                        eVar.m(iFloatToRawIntBits3);
                    } else {
                        c = 5;
                    }
                    z2 = true;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 2:
                    z = false;
                    if ((i & i7) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        eVar.p(i9, 0);
                        eVar.r(j2);
                    }
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 3:
                    z = false;
                    if ((i & i7) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        eVar.p(i9, 0);
                        eVar.r(j3);
                    }
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 4:
                    if ((i & i7) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        z = false;
                        eVar.p(i9, 0);
                        eVar.o(i12);
                    } else {
                        z = false;
                    }
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 5:
                    if ((i & i7) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        eVar.p(i9, 1);
                        eVar.n(j4);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 6:
                    if ((i & i7) != 0) {
                        int i13 = unsafe.getInt(obj, j);
                        eVar.p(i9, 5);
                        eVar.m(i13);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 7:
                    if ((i & i7) != 0) {
                        boolean zA2 = gjc.c.a(obj, j);
                        eVar.p(i9, 0);
                        eVar.k(zA2 ? (byte) 1 : (byte) 0);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 8:
                    if ((i & i7) != 0) {
                        S(i9, unsafe.getObject(obj, j), yn7Var);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 9:
                    if ((i & i7) != 0) {
                        yn7Var.P(i9, unsafe.getObject(obj, j), p(i6));
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 10:
                    if ((i & i7) != 0) {
                        yn7Var.N(i9, (c51) unsafe.getObject(obj, j));
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 11:
                    z = false;
                    if ((i & i7) != 0) {
                        int i14 = unsafe.getInt(obj, j);
                        eVar.p(i9, 0);
                        eVar.q(i14);
                        z2 = true;
                        z = false;
                    } else {
                        z2 = true;
                    }
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 12:
                    if ((i & i7) != 0) {
                        int i15 = unsafe.getInt(obj, j);
                        z = false;
                        eVar.p(i9, 0);
                        eVar.o(i15);
                        z2 = true;
                        c = 5;
                        i6 += 3;
                        kVar = kVar;
                        length2 = length2;
                        z4 = z2;
                        ip7Var = ip7Var;
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 13:
                    if ((i & i7) != 0) {
                        int i16 = unsafe.getInt(obj, j);
                        eVar.p(i9, 5);
                        eVar.m(i16);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 14:
                    if ((i & i7) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        eVar.p(i9, 1);
                        eVar.n(j5);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 15:
                    z = false;
                    if ((i & i7) != 0) {
                        int i17 = unsafe.getInt(obj, j);
                        eVar.p(i9, 0);
                        eVar.q((i17 >> 31) ^ (i17 << 1));
                        z2 = true;
                        z = false;
                    } else {
                        z2 = true;
                    }
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 16:
                    if ((i & i7) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        z = false;
                        eVar.p(i9, 0);
                        eVar.r((j6 >> 63) ^ (j6 << 1));
                        z2 = true;
                        c = 5;
                        i6 += 3;
                        kVar = kVar;
                        length2 = length2;
                        z4 = z2;
                        ip7Var = ip7Var;
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 17:
                    if ((i & i7) != 0) {
                        yn7Var.O(i9, unsafe.getObject(obj, j), p(i6));
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 18:
                    z = false;
                    j.A(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 19:
                    z = false;
                    j.E(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 20:
                    z = false;
                    j.H(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 21:
                    z = false;
                    j.P(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    z = false;
                    j.G(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    z = false;
                    j.D(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    z = false;
                    j.C(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    z = false;
                    j.y(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    j.N(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var);
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    j.I(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, p(i6));
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    j.z(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var);
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    z = false;
                    j.O(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 30:
                    z = false;
                    j.B(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 31:
                    z = false;
                    j.J(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    z = false;
                    j.K(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 33:
                    z = false;
                    j.L(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 34:
                    z = false;
                    j.M(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, false);
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 35:
                    z3 = z6 ? 1 : 0;
                    j.A(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 36:
                    z3 = z6 ? 1 : 0;
                    j.E(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 37:
                    z3 = z6 ? 1 : 0;
                    j.H(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 38:
                    z3 = z6 ? 1 : 0;
                    j.P(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 39:
                    z3 = z6 ? 1 : 0;
                    j.G(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 40:
                    z3 = z6 ? 1 : 0;
                    j.D(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 41:
                    z3 = z6 ? 1 : 0;
                    j.C(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 42:
                    z3 = z6 ? 1 : 0;
                    j.y(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 43:
                    z3 = z6 ? 1 : 0;
                    j.O(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 44:
                    z3 = z6 ? 1 : 0;
                    j.B(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 45:
                    z3 = z6 ? 1 : 0;
                    j.J(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 46:
                    z3 = z6 ? 1 : 0;
                    j.K(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 47:
                    z3 = z6 ? 1 : 0;
                    j.L(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, z3);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 48:
                    z3 = true;
                    j.M(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, true);
                    z2 = z3;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 49:
                    j.F(iArr[i6], (List) unsafe.getObject(obj, j), yn7Var, p(i6));
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object objO2 = o(i6);
                        ip7Var.getClass();
                        hh3.y(objO2);
                        throw null;
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 51:
                    if (s(i9, obj, i6)) {
                        long jDoubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) gjc.j(obj, j)).doubleValue());
                        eVar.p(i9, 1);
                        eVar.n(jDoubleToRawLongBits4);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 52:
                    if (s(i9, obj, i6)) {
                        int iFloatToRawIntBits4 = Float.floatToRawIntBits(((Float) gjc.j(obj, j)).floatValue());
                        eVar.p(i9, 5);
                        eVar.m(iFloatToRawIntBits4);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 53:
                    z = false;
                    if (s(i9, obj, i6)) {
                        long jB6 = B(obj, j);
                        eVar.p(i9, 0);
                        eVar.r(jB6);
                        z2 = true;
                        z = false;
                    } else {
                        z2 = true;
                    }
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 54:
                    z = false;
                    if (s(i9, obj, i6)) {
                        long jB7 = B(obj, j);
                        eVar.p(i9, 0);
                        eVar.r(jB7);
                    }
                    z2 = true;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 55:
                    if (s(i9, obj, i6)) {
                        int iA7 = A(obj, j);
                        z = false;
                        eVar.p(i9, 0);
                        eVar.o(iA7);
                        z2 = true;
                        c = 5;
                        i6 += 3;
                        kVar = kVar;
                        length2 = length2;
                        z4 = z2;
                        ip7Var = ip7Var;
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 56:
                    if (s(i9, obj, i6)) {
                        long jB8 = B(obj, j);
                        eVar.p(i9, 1);
                        eVar.n(jB8);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 57:
                    if (s(i9, obj, i6)) {
                        int iA8 = A(obj, j);
                        eVar.p(i9, 5);
                        eVar.m(iA8);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 58:
                    if (s(i9, obj, i6)) {
                        boolean zBooleanValue2 = ((Boolean) gjc.j(obj, j)).booleanValue();
                        eVar.p(i9, 0);
                        eVar.k(zBooleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 59:
                    if (s(i9, obj, i6)) {
                        S(i9, unsafe.getObject(obj, j), yn7Var);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 60:
                    if (s(i9, obj, i6)) {
                        yn7Var.P(i9, unsafe.getObject(obj, j), p(i6));
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 61:
                    if (s(i9, obj, i6)) {
                        yn7Var.N(i9, (c51) unsafe.getObject(obj, j));
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 62:
                    z = false;
                    if (s(i9, obj, i6)) {
                        int iA9 = A(obj, j);
                        eVar.p(i9, 0);
                        eVar.q(iA9);
                        z2 = true;
                        z = false;
                    } else {
                        z2 = true;
                    }
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 63:
                    if (s(i9, obj, i6)) {
                        int iA10 = A(obj, j);
                        z = false;
                        eVar.p(i9, 0);
                        eVar.o(iA10);
                        z2 = true;
                        c = 5;
                        i6 += 3;
                        kVar = kVar;
                        length2 = length2;
                        z4 = z2;
                        ip7Var = ip7Var;
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 64:
                    if (s(i9, obj, i6)) {
                        int iA11 = A(obj, j);
                        eVar.p(i9, 5);
                        eVar.m(iA11);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 65:
                    if (s(i9, obj, i6)) {
                        long jB9 = B(obj, j);
                        eVar.p(i9, z6 ? 1 : 0);
                        eVar.n(jB9);
                    }
                    z2 = true;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 66:
                    z = false;
                    if (s(i9, obj, i6)) {
                        int iA12 = A(obj, j);
                        eVar.p(i9, 0);
                        eVar.q((iA12 >> 31) ^ (iA12 << 1));
                        z2 = z6 ? 1 : 0;
                        z = false;
                    } else {
                        z2 = z6 ? 1 : 0;
                    }
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 67:
                    if (s(i9, obj, i6)) {
                        long jB10 = B(obj, j);
                        long j7 = (jB10 >> 63) ^ (jB10 << (z6 ? 1L : 0L));
                        z = false;
                        eVar.p(i9, 0);
                        eVar.r(j7);
                        z2 = z6 ? 1 : 0;
                        c = 5;
                        i6 += 3;
                        kVar = kVar;
                        length2 = length2;
                        z4 = z2;
                        ip7Var = ip7Var;
                    }
                    z2 = z6 ? 1 : 0;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                case 68:
                    if (s(i9, obj, i6)) {
                        yn7Var.O(i9, unsafe.getObject(obj, j), p(i6));
                    }
                    z2 = z6 ? 1 : 0;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
                default:
                    z2 = z6 ? 1 : 0;
                    z = false;
                    c = 5;
                    i6 += 3;
                    kVar = kVar;
                    length2 = length2;
                    z4 = z2;
                    ip7Var = ip7Var;
                    break;
            }
        }
        ((m) kVar).getClass();
        ((f) obj).unknownFields.e(yn7Var);
    }

    public final boolean k(f fVar, f fVar2, int i) {
        return q(i, fVar) == q(i, fVar2);
    }

    public final void m(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (gjc.j(obj, R(i) & 1048575) == null) {
            return;
        }
        n(i);
    }

    public final void n(int i) {
        if (this.b[qq6.q(i, 3, 2, 1)] == null) {
            return;
        }
        lb8.a();
    }

    public final Object o(int i) {
        return this.b[(i / 3) * 2];
    }

    public final zaa p(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        zaa zaaVar = (zaa) objArr[i2];
        if (zaaVar != null) {
            return zaaVar;
        }
        zaa zaaVarA = ke9.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = zaaVarA;
        return zaaVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[RETURN] */
    public final boolean q(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & gjc.h(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iR = R(i);
        long j2 = iR & 1048575;
        switch (Q(iR)) {
            case 0:
                if (Double.doubleToRawLongBits(gjc.c.c(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(gjc.c.d(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (gjc.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (gjc.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (gjc.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (gjc.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (gjc.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return gjc.c.a(obj, j2);
            case 8:
                Object objJ = gjc.j(obj, j2);
                if (objJ instanceof String) {
                    return !((String) objJ).isEmpty();
                }
                if (objJ instanceof c51) {
                    return !c51.b.equals(objJ);
                }
                g8a.b();
                return false;
            case 9:
                if (gjc.j(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !c51.b.equals(gjc.j(obj, j2));
            case 11:
                if (gjc.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (gjc.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (gjc.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (gjc.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (gjc.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (gjc.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (gjc.j(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                g8a.b();
                return false;
        }
    }

    public final boolean s(int i, Object obj, int i2) {
        return gjc.h(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final void t(int i, Object obj, Object obj2) {
        long jR = R(i) & 1048575;
        Object objJ = gjc.j(obj, jR);
        ip7 ip7Var = this.n;
        if (objJ != null) {
            ip7Var.getClass();
            if (!((fp7) objJ).a) {
                Object objE = fp7.b.e();
                ip7.b(objE, objJ);
                gjc.q(obj, jR, objE);
                objJ = objE;
            }
        } else {
            ip7Var.getClass();
            objJ = fp7.b.e();
            gjc.q(obj, jR, objJ);
        }
        ip7Var.getClass();
        hh3.y(obj2);
        throw null;
    }

    public final void u(int i, Object obj, Object obj2) {
        if (q(i, obj2)) {
            long jR = R(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                s16.h(this.a[i], obj2);
                return;
            }
            zaa zaaVarP = p(i);
            if (!q(i, obj)) {
                if (r(object)) {
                    Object objD = zaaVarP.d();
                    zaaVarP.a(objD, object);
                    unsafe.putObject(obj, jR, objD);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                L(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!r(object2)) {
                Object objD2 = zaaVarP.d();
                zaaVarP.a(objD2, object2);
                unsafe.putObject(obj, jR, objD2);
                object2 = objD2;
            }
            zaaVarP.a(object2, object);
        }
    }

    public final void v(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (s(i2, obj2, i)) {
            long jR = R(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                s16.h(iArr[i], obj2);
                return;
            }
            zaa zaaVarP = p(i);
            if (!s(i2, obj, i)) {
                if (r(object)) {
                    Object objD = zaaVarP.d();
                    zaaVarP.a(objD, object);
                    unsafe.putObject(obj, jR, objD);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                M(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!r(object2)) {
                Object objD2 = zaaVarP.d();
                zaaVarP.a(objD2, object2);
                unsafe.putObject(obj, jR, objD2);
                object2 = objD2;
            }
            zaaVarP.a(object2, object);
        }
    }

    public final Object w(int i, Object obj) {
        zaa zaaVarP = p(i);
        long jR = R(i) & 1048575;
        if (!q(i, obj)) {
            return zaaVarP.d();
        }
        Object object = p.getObject(obj, jR);
        if (r(object)) {
            return object;
        }
        Object objD = zaaVarP.d();
        if (object != null) {
            zaaVarP.a(objD, object);
        }
        return objD;
    }

    public final Object x(int i, Object obj, int i2) {
        zaa zaaVarP = p(i2);
        if (!s(i, obj, i2)) {
            return zaaVarP.d();
        }
        Object object = p.getObject(obj, R(i2) & 1048575);
        if (r(object)) {
            return object;
        }
        Object objD = zaaVarP.d();
        if (object != null) {
            zaaVarP.a(objD, object);
        }
        return objD;
    }
}
