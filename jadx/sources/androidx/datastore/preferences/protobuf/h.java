package androidx.datastore.preferences.protobuf;

import com.stytch.sdk.common.ConstantsKt;
import defpackage.b51;
import defpackage.bba;
import defpackage.be8;
import defpackage.cp7;
import defpackage.cu2;
import defpackage.fjc;
import defpackage.g8a;
import defpackage.gy4;
import defpackage.hc7;
import defpackage.hh3;
import defpackage.hp7;
import defpackage.i46;
import defpackage.ih1;
import defpackage.ijc;
import defpackage.jy4;
import defpackage.kp7;
import defpackage.lb8;
import defpackage.lv4;
import defpackage.ne9;
import defpackage.oq3;
import defpackage.p2;
import defpackage.pv4;
import defpackage.qq6;
import defpackage.re9;
import defpackage.rl9;
import defpackage.s16;
import defpackage.tb6;
import defpackage.v1d;
import defpackage.v57;
import defpackage.vz9;
import defpackage.wb6;
import defpackage.x1d;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements bba {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final a e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final be8 j;
    public final v57 k;
    public final k l;
    public final kp7 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new p2(3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public h(int[] iArr, Object[] objArr, int i, int i2, a aVar, int[] iArr2, int i3, int i4, be8 be8Var, v57 v57Var, k kVar, pv4 pv4Var, kp7 kp7Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = aVar instanceof f;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = be8Var;
        this.k = v57Var;
        this.l = kVar;
        this.e = aVar;
        this.m = kp7Var;
    }

    public static Field F(Class cls, String str) {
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

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof f) {
            return ((f) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x035c  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:188:0x03bb  */
    public static h w(rl9 rl9Var, be8 be8Var, v57 v57Var, k kVar, pv4 pv4Var, kp7 kp7Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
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
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        int iObjectFieldOffset3;
        Field fieldF;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        Field fieldF2;
        Field fieldF3;
        int i25;
        char cCharAt10;
        int i26;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        if (!(rl9Var instanceof rl9)) {
            lb8.a();
            return null;
        }
        String str = rl9Var.b;
        int length = str.length();
        int i30 = 55296;
        if (str.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (str.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i33 = iCharAt2 & 8191;
            int i34 = 13;
            while (true) {
                i29 = i32 + 1;
                cCharAt13 = str.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i29;
            }
            iCharAt2 = i33 | (cCharAt13 << i34);
            i32 = i29;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt3 = str.charAt(i32);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 13;
                while (true) {
                    i15 = i35 + 1;
                    cCharAt8 = str.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i15;
                }
                iCharAt3 = i36 | (cCharAt8 << i37);
                i35 = i15;
            }
            int i38 = i35 + 1;
            int iCharAt4 = str.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt7 = str.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt4 = i39 | (cCharAt7 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt5 = str.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt5 = i42 | (cCharAt6 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int iCharAt6 = str.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt6 = i45 | (cCharAt5 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            iCharAt = str.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt4 = str.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            int iCharAt7 = str.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt3 = str.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt7 = i51 | (cCharAt3 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt8 = str.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt2 = str.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int iCharAt9 = str.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    cCharAt = str.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i8;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i59 = (iCharAt3 * 2) + iCharAt4;
            int i60 = iCharAt7;
            i2 = iCharAt5;
            i3 = i60;
            i4 = iCharAt3;
            i32 = i56;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i59;
            i7 = iCharAt9;
        }
        Object[] objArr = rl9Var.c;
        Class<?> cls = rl9Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i61 = i7 + i3;
        int i62 = i61;
        int i63 = i7;
        int i64 = 0;
        int i65 = 0;
        while (i32 < length) {
            int i66 = i32 + 1;
            int iCharAt10 = str.charAt(i32);
            if (iCharAt10 >= i30) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i28 = i68 + 1;
                    cCharAt12 = str.charAt(i68);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i28;
                    length = i16;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i17 = i28;
            } else {
                i16 = length;
                i17 = i66;
            }
            int i70 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            int i71 = iCharAt10;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i72 = iCharAt11 & 8191;
                int i73 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt11 = str.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i70 = i27;
                    c = 55296;
                }
                iCharAt11 = i72 | (cCharAt11 << i73);
                i70 = i27;
            }
            int i74 = iCharAt11 & 255;
            int i75 = i4;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            Unsafe unsafe = o;
            int[] iArr4 = iArr3;
            if (i74 >= 51) {
                int i76 = i70 + 1;
                int iCharAt12 = str.charAt(i70);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i25 = i78 + 1;
                        cCharAt10 = str.charAt(i78);
                        i26 = i77;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 = i26 | ((cCharAt10 & 8191) << i79);
                        i79 += 13;
                        i78 = i25;
                    }
                    iCharAt12 = i26 | (cCharAt10 << i79);
                    i24 = i25;
                } else {
                    i24 = i76;
                }
                int i80 = iCharAt12;
                int i81 = i74 - 51;
                int i82 = i24;
                if (i81 == 9 || i81 == 17) {
                    objArr2[qq6.q(i64, 3, 2, 1)] = objArr[i6];
                    i6++;
                } else if (i81 == 12 && (hh3.a(rl9Var.a(), 1) || (iCharAt11 & 2048) != 0)) {
                    objArr2[qq6.q(i64, 3, 2, 1)] = objArr[i6];
                    i6++;
                }
                int i83 = i80 * 2;
                Object obj = objArr[i83];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F(cls, (String) obj);
                    objArr[i83] = fieldF2;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                int i84 = i83 + 1;
                Object obj2 = objArr[i84];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F(cls, (String) obj2);
                    objArr[i84] = fieldF3;
                }
                str = str;
                i64 = i64;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF3);
                i21 = i6;
                objArr2 = objArr2;
                i19 = i82;
                i20 = 0;
            } else {
                i61 = i61;
                int i85 = i6 + 1;
                Field fieldF4 = F(cls, (String) objArr[i6]);
                if (i74 == 9 || i74 == 17) {
                    objArr2 = objArr2;
                    objArr2[qq6.q(i64, 3, 2, 1)] = fieldF4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        objArr2 = objArr2;
                        i23 = i6 + 2;
                        objArr2[qq6.q(i64, 3, 2, 1)] = objArr[i85];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        int i86 = i6;
                        if (rl9Var.a() == 1 || (iCharAt11 & 2048) != 0) {
                            objArr2 = objArr2;
                            i23 = i86 + 2;
                            objArr2[qq6.q(i64, 3, 2, 1)] = objArr[i85];
                        } else {
                            objArr2 = objArr2;
                        }
                    } else {
                        if (i74 == 50) {
                            int i87 = i63 + 1;
                            iArr[i63] = i64;
                            int i88 = (i64 / 3) * 2;
                            int i89 = i6 + 2;
                            objArr2[i88] = objArr[i85];
                            if ((iCharAt11 & 2048) != 0) {
                                i18 = i6 + 3;
                                objArr2[i88 + 1] = objArr[i89];
                            } else {
                                i18 = i89;
                            }
                            i63 = i87;
                        } else {
                            objArr2 = objArr2;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & 4096) != 0 || i74 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i19 = i70;
                            i20 = 0;
                        } else {
                            i19 = i70 + 1;
                            int iCharAt13 = str.charAt(i70);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i22 = i19 + 1;
                                    cCharAt9 = str.charAt(i19);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i19 = i22;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                                i19 = i22;
                            }
                            int i92 = (iCharAt13 / 32) + (i75 * 2);
                            Object obj3 = objArr[i92];
                            if (obj3 instanceof Field) {
                                fieldF = (Field) obj3;
                            } else {
                                fieldF = F(cls, (String) obj3);
                                objArr[i92] = fieldF;
                            }
                            int i93 = iCharAt13;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                            i20 = i93 % 32;
                        }
                        if (i74 >= 18 && i74 <= 49) {
                            iArr[i62] = iObjectFieldOffset;
                            i62++;
                        }
                        i21 = i18;
                        iObjectFieldOffset3 = iObjectFieldOffset;
                    }
                    i18 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i70;
                        i20 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i70;
                        i20 = 0;
                    }
                    if (i74 >= 18) {
                        iArr[i62] = iObjectFieldOffset;
                        i62++;
                    }
                    i21 = i18;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                }
                i18 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i19 = i70;
                    i20 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i19 = i70;
                    i20 = 0;
                }
                if (i74 >= 18) {
                    iArr[i62] = iObjectFieldOffset;
                    i62++;
                }
                i21 = i18;
                iObjectFieldOffset3 = iObjectFieldOffset;
            }
            int i94 = i64 + 1;
            iArr4[i64] = i71;
            int i95 = i64 + 2;
            int i96 = i64;
            iArr4[i94] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | iObjectFieldOffset3;
            iArr4[i95] = (i20 << 20) | iObjectFieldOffset2;
            i64 = i96 + 3;
            i32 = i19;
            objArr2 = objArr2;
            length = i16;
            str = str;
            iArr3 = iArr4;
            i61 = i61;
            i30 = 55296;
            i6 = i21;
            i4 = i75;
        }
        return new h(iArr3, objArr2, i2, i5, rl9Var.a, iArr, i7, i61, be8Var, v57Var, kVar, pv4Var, kp7Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(Object obj, long j) {
        return ((Integer) ijc.h(obj, j)).intValue();
    }

    public static long z(Object obj, long j) {
        return ((Long) ijc.h(obj, j)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, d dVar, bba bbaVar, lv4 lv4Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iL;
        this.k.getClass();
        tb6 tb6VarA = v57.a(obj, j);
        cu2 cu2Var = dVar.a;
        int i = dVar.b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            f fVarD = bbaVar.d();
            dVar.b(fVarD, bbaVar, lv4Var);
            bbaVar.b(fVarD);
            ((re9) tb6VarA).add(fVarD);
            if (cu2Var.l() || dVar.d != 0) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == i);
        dVar.d = iL;
    }

    public final void C(Object obj, int i, d dVar, bba bbaVar, lv4 lv4Var) throws InvalidProtocolBufferException {
        int iL;
        this.k.getClass();
        tb6 tb6VarA = v57.a(obj, i & 1048575);
        cu2 cu2Var = dVar.a;
        int i2 = dVar.b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            f fVarD = bbaVar.d();
            dVar.c(fVarD, bbaVar, lv4Var);
            bbaVar.b(fVarD);
            ((re9) tb6VarA).add(fVarD);
            if (cu2Var.l() || dVar.d != 0) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == i2);
        dVar.d = iL;
    }

    public final void D(int i, d dVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        cu2 cu2Var = dVar.a;
        if ((536870912 & i) != 0) {
            dVar.w(2);
            ijc.o(obj, i & 1048575, cu2Var.K());
        } else if (!this.f) {
            ijc.o(obj, i & 1048575, dVar.e());
        } else {
            dVar.w(2);
            ijc.o(obj, i & 1048575, cu2Var.J());
        }
    }

    public final void E(int i, d dVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        boolean z = (536870912 & i) != 0;
        v57 v57Var = this.k;
        if (z) {
            v57Var.getClass();
            dVar.s(v57.a(obj, i & 1048575), true);
        } else {
            v57Var.getClass();
            dVar.s(v57.a(obj, i & 1048575), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ijc.m(j, obj, (1 << (i2 >>> 20)) | ijc.f(obj, j));
    }

    public final void H(int i, Object obj, int i2) {
        ijc.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // defpackage.bba
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            oq3.n(ih1.h(obj, "Mutating immutable message: "));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                j.k(this.l, obj, obj2);
                return;
            }
            int iJ = J(i);
            long j = 1048575 & iJ;
            int i2 = iArr[i];
            switch (I(iJ)) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        fjc fjcVar = ijc.c;
                        obj3 = obj;
                        fjcVar.g(obj3, j, fjcVar.c(obj2, j));
                        G(i, obj3);
                    }
                    break;
                case 1:
                    if (n(i, obj2)) {
                        fjc fjcVar2 = ijc.c;
                        fjcVar2.h(obj, j, fjcVar2.d(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        ijc.n(j, ijc.g(obj2, j), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        ijc.n(j, ijc.g(obj2, j), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        ijc.m(j, obj, ijc.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        ijc.n(j, ijc.g(obj2, j), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        ijc.m(j, obj, ijc.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        fjc fjcVar3 = ijc.c;
                        fjcVar3.e(obj, j, fjcVar3.a(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        ijc.o(obj, j, ijc.h(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        ijc.o(obj, j, ijc.h(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        ijc.m(j, obj, ijc.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        ijc.m(j, obj, ijc.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        ijc.m(j, obj, ijc.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        ijc.n(j, ijc.g(obj2, j), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        ijc.m(j, obj, ijc.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        ijc.n(j, ijc.g(obj2, j), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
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
                    this.k.getClass();
                    tb6 tb6VarF = (tb6) ijc.h(obj, j);
                    tb6 tb6Var = (tb6) ijc.h(obj2, j);
                    int i3 = ((re9) tb6VarF).c;
                    int i4 = ((re9) tb6Var).c;
                    if (i3 > 0 && i4 > 0) {
                        if (!((re9) tb6VarF).a) {
                            tb6VarF = ((re9) tb6VarF).f(i4 + i3);
                        }
                        ((re9) tb6VarF).addAll(tb6Var);
                    }
                    if (i3 > 0) {
                        tb6Var = tb6VarF;
                    }
                    ijc.o(obj, j, tb6Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = j.a;
                    Object objH = ijc.h(obj, j);
                    Object objH2 = ijc.h(obj2, j);
                    this.m.getClass();
                    ijc.o(obj, j, kp7.a(objH, objH2));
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
                    if (q(i2, obj2, i)) {
                        ijc.o(obj, j, ijc.h(obj2, j));
                        H(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, obj2, i)) {
                        ijc.o(obj, j, ijc.h(obj2, j));
                        H(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d A[SYNTHETIC] */
    @Override // defpackage.bba
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                fVar.k(Integer.MAX_VALUE);
                fVar.memoizedHashCode = 0;
                fVar.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iJ = J(i);
                long j = 1048575 & iJ;
                int I = I(iJ);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
                            case 17:
                                if (n(i, obj)) {
                                    m(i).b(unsafe.getObject(obj, j));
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
                                this.k.getClass();
                                re9 re9Var = (re9) ((tb6) ijc.h(obj, j));
                                if (re9Var.a) {
                                    re9Var.a = false;
                                }
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((hp7) object).a = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i], obj, i)) {
                        m(i).b(unsafe.getObject(obj, j));
                    }
                } else if (n(i, obj)) {
                    m(i).b(unsafe.getObject(obj, j));
                }
            }
            ((m) this.l).getClass();
            l lVar = ((f) obj).unknownFields;
            if (lVar.e) {
                lVar.e = false;
            }
        }
    }

    @Override // defpackage.bba
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.h) {
            int i6 = this.g[i5];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iJ = J(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iJ) == 0 || o(obj, i6, i, i2, i10)) {
                int I = I(iJ);
                if (I != 9 && I != 17) {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (!q(i7, obj, i6) || m(i6).c(ijc.h(obj, iJ & 1048575))) {
                                i5++;
                                i3 = i;
                                i4 = i2;
                            }
                        } else if (I != 49) {
                            if (I != 50) {
                                continue;
                            } else {
                                Object objH = ijc.h(obj, iJ & 1048575);
                                this.m.getClass();
                                hp7 hp7Var = (hp7) objH;
                                if (hp7Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((v1d) ((cp7) this.b[(i6 / 3) * 2]).a.b).a != x1d.Y) {
                                        continue;
                                    } else {
                                        bba bbaVarA = null;
                                        for (Object obj2 : hp7Var.values()) {
                                            if (bbaVarA == null) {
                                                bbaVarA = ne9.c.a(obj2.getClass());
                                            }
                                            if (!bbaVarA.c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) ijc.h(obj, iJ & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        bba bbaVarM = m(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (bbaVarM.c(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else if (!o(obj, i6, i, i2, i10) || m(i6).c(ijc.h(obj, iJ & 1048575))) {
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.bba
    public final f d() {
        this.j.getClass();
        return ((f) this.e).i();
    }

    /* JADX WARN: Code duplicated, block: B:160:0x07ee A[Catch: all -> 0x04e0, TryCatch #0 {all -> 0x04e0, blocks: (B:158:0x07e9, B:160:0x07ee, B:161:0x07f3, B:114:0x04db, B:117:0x04e3, B:118:0x04fb, B:119:0x0513, B:120:0x052b, B:121:0x0543, B:122:0x055b, B:123:0x0573, B:124:0x058b, B:125:0x05a3, B:126:0x05cb, B:127:0x05e9, B:128:0x0607, B:129:0x0626, B:130:0x0645, B:131:0x0666, B:132:0x0684, B:133:0x069d, B:134:0x06c5, B:135:0x06d6, B:136:0x06f6, B:137:0x0715, B:138:0x0734, B:139:0x0752, B:140:0x0770, B:141:0x078d, B:142:0x07ad, B:148:0x07cd), top: B:179:0x07e9 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x07fd A[LOOP:2: B:164:0x07fb->B:165:0x07fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x0814 A[LOOP:3: B:170:0x0812->B:171:0x0814, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x081e  */
    /* JADX WARN: Code duplicated, block: B:208:0x07f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bba
    public final void e(Object obj, d dVar, lv4 lv4Var) throws Throwable {
        int[] iArr;
        int i;
        int i2;
        d dVar2;
        lv4 lv4Var2;
        int i3;
        h hVar = this;
        Object obj2 = obj;
        d dVar3 = dVar;
        lv4 lv4Var3 = lv4Var;
        lv4Var3.getClass();
        if (!p(obj2)) {
            oq3.n(ih1.h(obj2, "Mutating immutable message: "));
            return;
        }
        k kVar = hVar.l;
        int[] iArr2 = hVar.g;
        int i4 = hVar.i;
        int i5 = hVar.h;
        l lVarA = null;
        while (true) {
            try {
                int iA = dVar3.a();
                int iA2 = hVar.A(iA);
                if (iA2 >= 0) {
                    int iJ = hVar.J(iA2);
                    try {
                        try {
                            int I = I(iJ);
                            Unsafe unsafe = o;
                            v57 v57Var = hVar.k;
                            switch (I) {
                                case 0:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX = x(iJ);
                                    dVar2.w(1);
                                    try {
                                        try {
                                            ijc.c.g(obj, jX, dVar2.a.x());
                                            obj2 = obj;
                                            hVar.G(iA2, obj2);
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                            obj2 = obj;
                                            try {
                                                kVar.getClass();
                                                if (lVarA == null) {
                                                    lVarA = kVar.a(obj2);
                                                }
                                                if (!kVar.b(0, dVar2, lVarA)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        hVar.k(iArr[i5], obj2, lVarA);
                                                        i5++;
                                                    }
                                                    if (lVarA == null) {
                                                        return;
                                                    }
                                                    ((f) obj2).unknownFields = lVarA;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                i = i2;
                                                while (i5 < i) {
                                                    hVar.k(iArr[i5], obj2, lVarA);
                                                    i5++;
                                                }
                                                if (lVarA != null) {
                                                    ((m) kVar).getClass();
                                                    ((f) obj2).unknownFields = lVarA;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj2 = obj;
                                            i = i2;
                                            while (i5 < i) {
                                                hVar.k(iArr[i5], obj2, lVarA);
                                                i5++;
                                            }
                                            if (lVarA != null) {
                                                ((m) kVar).getClass();
                                                ((f) obj2).unknownFields = lVarA;
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                        obj2 = obj;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = obj;
                                    }
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 1:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX2 = x(iJ);
                                    dVar2.w(5);
                                    ijc.c.h(obj2, jX2, dVar2.a.C());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 2:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX3 = x(iJ);
                                    dVar2.w(0);
                                    ijc.n(jX3, dVar2.a.E(), obj2);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 3:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX4 = x(iJ);
                                    dVar2.w(0);
                                    ijc.n(jX4, dVar2.a.N(), obj2);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 4:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX5 = x(iJ);
                                    dVar2.w(0);
                                    ijc.m(jX5, obj2, dVar2.a.D());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 5:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX6 = x(iJ);
                                    dVar2.w(1);
                                    ijc.n(jX6, dVar2.a.B(), obj2);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 6:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX7 = x(iJ);
                                    dVar2.w(5);
                                    ijc.m(jX7, obj2, dVar2.a.z());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 7:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX8 = x(iJ);
                                    dVar2.w(0);
                                    ijc.c.e(obj2, jX8, dVar2.a.u());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 8:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    hVar.D(iJ, dVar2, obj2);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 9:
                                    hVar = hVar;
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    a aVar = (a) hVar.u(iA2, obj2);
                                    bba bbaVarM = hVar.m(iA2);
                                    dVar2.w(2);
                                    dVar2.c(aVar, bbaVarM, lv4Var2);
                                    unsafe.putObject(obj2, hVar.J(iA2) & 1048575, aVar);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 10:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    ijc.o(obj2, x(iJ), dVar2.e());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 11:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX9 = x(iJ);
                                    dVar2.w(0);
                                    ijc.m(jX9, obj2, dVar2.a.M());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 12:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar2.w(0);
                                    int iY = dVar2.a.y();
                                    hVar.l(iA2);
                                    ijc.m(x(iJ), obj2, iY);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 13:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX10 = x(iJ);
                                    dVar2.w(5);
                                    ijc.m(jX10, obj2, dVar2.a.F());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 14:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX11 = x(iJ);
                                    dVar2.w(1);
                                    ijc.n(jX11, dVar2.a.G(), obj2);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 15:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX12 = x(iJ);
                                    dVar2.w(0);
                                    ijc.m(jX12, obj2, dVar2.a.H());
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 16:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX13 = x(iJ);
                                    dVar2.w(0);
                                    ijc.n(jX13, dVar2.a.I(), obj2);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 17:
                                    hVar = hVar;
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    a aVar2 = (a) hVar.u(iA2, obj2);
                                    bba bbaVarM2 = hVar.m(iA2);
                                    dVar2.w(3);
                                    dVar2.b(aVar2, bbaVarM2, lv4Var2);
                                    unsafe.putObject(obj2, hVar.J(iA2) & 1048575, aVar2);
                                    hVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 18:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX14 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.g(v57.a(obj2, jX14));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 19:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX15 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.l(v57.a(obj2, jX15));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 20:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX16 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.n(v57.a(obj2, jX16));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 21:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX17 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.u(v57.a(obj2, jX17));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX18 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.m(v57.a(obj2, jX18));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX19 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.k(v57.a(obj2, jX19));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX20 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.j(v57.a(obj2, jX20));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    long jX21 = x(iJ);
                                    v57Var.getClass();
                                    dVar2.d(v57.a(obj2, jX21));
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    try {
                                        hVar.E(iJ, dVar2, obj2);
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(0, dVar2, lVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                hVar.k(iArr[i5], obj2, lVarA);
                                                i5++;
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        hVar.C(obj2, iJ, dVar3, hVar.m(iA2), lv4Var);
                                        dVar2 = dVar3;
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        dVar2 = dVar3;
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(0, dVar2, lVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                hVar.k(iArr[i5], obj2, lVarA);
                                                i5++;
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX22 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.f(v57.a(obj2, jX22));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX23 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.t(v57.a(obj2, jX23));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 30:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX24 = x(iJ);
                                    v57Var.getClass();
                                    tb6 tb6VarA = v57.a(obj2, jX24);
                                    dVar3.h(tb6VarA);
                                    hVar.l(iA2);
                                    j.j(obj2, iA, tb6VarA, lVarA, kVar);
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 31:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX25 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.o(v57.a(obj2, jX25));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX26 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.p(v57.a(obj2, jX26));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 33:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX27 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.q(v57.a(obj2, jX27));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 34:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX28 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.r(v57.a(obj2, jX28));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 35:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX29 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.g(v57.a(obj2, jX29));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 36:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX30 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.l(v57.a(obj2, jX30));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 37:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX31 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.n(v57.a(obj2, jX31));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 38:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX32 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.u(v57.a(obj2, jX32));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 39:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX33 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.m(v57.a(obj2, jX33));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 40:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX34 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.k(v57.a(obj2, jX34));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 41:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX35 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.j(v57.a(obj2, jX35));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 42:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX36 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.d(v57.a(obj2, jX36));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 43:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX37 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.t(v57.a(obj2, jX37));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 44:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX38 = x(iJ);
                                    v57Var.getClass();
                                    tb6 tb6VarA2 = v57.a(obj2, jX38);
                                    dVar3.h(tb6VarA2);
                                    hVar.l(iA2);
                                    j.j(obj2, iA, tb6VarA2, lVarA, kVar);
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 45:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX39 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.o(v57.a(obj2, jX39));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 46:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX40 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.p(v57.a(obj2, jX40));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 47:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX41 = x(iJ);
                                    v57Var.getClass();
                                    dVar3.q(v57.a(obj2, jX41));
                                    lv4Var2 = lv4Var;
                                    hVar = hVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 48:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        long jX42 = x(iJ);
                                        v57Var.getClass();
                                        dVar3.r(v57.a(obj2, jX42));
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                        dVar2 = dVar3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                        dVar2 = dVar3;
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(0, dVar2, lVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                hVar.k(iArr[i5], obj2, lVarA);
                                                i5++;
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 49:
                                    iArr = iArr2;
                                    i2 = i4;
                                    obj2 = obj;
                                    try {
                                        hVar.B(obj2, x(iJ), dVar, hVar.m(iA2), lv4Var);
                                        dVar3 = dVar;
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                        dVar2 = dVar3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                        dVar2 = dVar;
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(0, dVar2, lVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                hVar.k(iArr[i5], obj2, lVarA);
                                                i5++;
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 50:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        hVar.r(obj2, iA2, hVar.b[(iA2 / 3) * 2], lv4Var3, dVar3);
                                        obj2 = obj;
                                        dVar2 = dVar;
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                        obj2 = obj;
                                        dVar2 = dVar;
                                        lv4Var2 = lv4Var;
                                        hVar = hVar;
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(0, dVar2, lVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                hVar.k(iArr[i5], obj2, lVarA);
                                                i5++;
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj;
                                        hVar = hVar;
                                        i = i2;
                                        while (i5 < i) {
                                            hVar.k(iArr[i5], obj2, lVarA);
                                            i5++;
                                        }
                                        if (lVarA != null) {
                                            ((m) kVar).getClass();
                                            ((f) obj2).unknownFields = lVarA;
                                        }
                                        throw th;
                                    }
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 51:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX43 = x(iJ);
                                    dVar3.w(1);
                                    ijc.o(obj2, jX43, Double.valueOf(dVar3.a.x()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 52:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX44 = x(iJ);
                                    dVar3.w(5);
                                    ijc.o(obj2, jX44, Float.valueOf(dVar3.a.C()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 53:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX45 = x(iJ);
                                    dVar3.w(0);
                                    ijc.o(obj2, jX45, Long.valueOf(dVar3.a.E()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 54:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX46 = x(iJ);
                                    dVar3.w(0);
                                    ijc.o(obj2, jX46, Long.valueOf(dVar3.a.N()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 55:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX47 = x(iJ);
                                    dVar3.w(0);
                                    ijc.o(obj2, jX47, Integer.valueOf(dVar3.a.D()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 56:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX48 = x(iJ);
                                    dVar3.w(1);
                                    ijc.o(obj2, jX48, Long.valueOf(dVar3.a.B()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 57:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX49 = x(iJ);
                                    dVar3.w(5);
                                    ijc.o(obj2, jX49, Integer.valueOf(dVar3.a.z()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 58:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX50 = x(iJ);
                                    dVar3.w(0);
                                    ijc.o(obj2, jX50, Boolean.valueOf(dVar3.a.u()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 59:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hVar.D(iJ, dVar3, obj2);
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 60:
                                    iArr = iArr2;
                                    i2 = i4;
                                    a aVar3 = (a) hVar.v(iA, obj2, iA2);
                                    bba bbaVarM3 = hVar.m(iA2);
                                    dVar3.w(2);
                                    dVar3.c(aVar3, bbaVarM3, lv4Var3);
                                    unsafe.putObject(obj2, hVar.J(iA2) & 1048575, aVar3);
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 61:
                                    iArr = iArr2;
                                    i2 = i4;
                                    ijc.o(obj2, x(iJ), dVar3.e());
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 62:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX51 = x(iJ);
                                    dVar3.w(0);
                                    ijc.o(obj2, jX51, Integer.valueOf(dVar3.a.M()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 63:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.w(0);
                                    int iY2 = dVar3.a.y();
                                    hVar.l(iA2);
                                    ijc.o(obj2, x(iJ), Integer.valueOf(iY2));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 64:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX52 = x(iJ);
                                    dVar3.w(5);
                                    ijc.o(obj2, jX52, Integer.valueOf(dVar3.a.F()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 65:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX53 = x(iJ);
                                    dVar3.w(1);
                                    ijc.o(obj2, jX53, Long.valueOf(dVar3.a.G()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 66:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX54 = x(iJ);
                                    dVar3.w(0);
                                    ijc.o(obj2, jX54, Integer.valueOf(dVar3.a.H()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 67:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX55 = x(iJ);
                                    dVar3.w(0);
                                    ijc.o(obj2, jX55, Long.valueOf(dVar3.a.I()));
                                    hVar.H(iA, obj2, iA2);
                                    dVar2 = dVar3;
                                    lv4Var2 = lv4Var3;
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                case 68:
                                    try {
                                        a aVar4 = (a) hVar.v(iA, obj2, iA2);
                                        bba bbaVarM4 = hVar.m(iA2);
                                        dVar3.w(3);
                                        dVar3.b(aVar4, bbaVarM4, lv4Var3);
                                        iArr = iArr2;
                                        i2 = i4;
                                        try {
                                            try {
                                                unsafe.putObject(obj2, hVar.J(iA2) & 1048575, aVar4);
                                                hVar.H(iA, obj2, iA2);
                                                dVar2 = dVar3;
                                                lv4Var2 = lv4Var3;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                                dVar2 = dVar3;
                                                lv4Var2 = lv4Var3;
                                                kVar.getClass();
                                                if (lVarA == null) {
                                                    lVarA = kVar.a(obj2);
                                                }
                                                if (!kVar.b(0, dVar2, lVarA)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        hVar.k(iArr[i5], obj2, lVarA);
                                                        i5++;
                                                    }
                                                    if (lVarA == null) {
                                                        return;
                                                    }
                                                    ((f) obj2).unknownFields = lVarA;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            hVar = hVar;
                                            i = i2;
                                            while (i5 < i) {
                                                hVar.k(iArr[i5], obj2, lVarA);
                                                i5++;
                                            }
                                            if (lVarA != null) {
                                                ((m) kVar).getClass();
                                                ((f) obj2).unknownFields = lVarA;
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                        iArr = iArr2;
                                        i2 = i4;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        iArr = iArr2;
                                        i2 = i4;
                                    }
                                    dVar3 = dVar2;
                                    lv4Var3 = lv4Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    hVar = hVar;
                                    break;
                                default:
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (kVar.b(0, dVar3, lVarA)) {
                                        iArr = iArr2;
                                        i2 = i4;
                                        dVar2 = dVar3;
                                        lv4Var2 = lv4Var3;
                                        dVar3 = dVar2;
                                        lv4Var3 = lv4Var2;
                                        iArr2 = iArr;
                                        i4 = i2;
                                        hVar = hVar;
                                    } else {
                                        while (i5 < i4) {
                                            hVar.k(iArr2[i5], obj2, lVarA);
                                            i5++;
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                    }
                                    break;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            hVar = hVar;
                            iArr = iArr2;
                            i2 = i4;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                        iArr = iArr2;
                        i2 = i4;
                    }
                } else if (iA == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        hVar.k(iArr2[i5], obj2, lVarA);
                        i5++;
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
                    if (!kVar.b(0, dVar3, lVarA)) {
                        while (i5 < i4) {
                            hVar.k(iArr2[i5], obj2, lVarA);
                            i5++;
                        }
                        if (lVarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                hVar = hVar;
                iArr = iArr2;
                i = i4;
            }
        }
        ((f) obj2).unknownFields = lVarA;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01ce  */
    @Override // defpackage.bba
    public final int f(f fVar) {
        int i;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iH7;
        int iA;
        int i2;
        int iF;
        int iH8;
        int iA2;
        int iC;
        int iH9;
        int size;
        int i3;
        int iH10;
        int iH11;
        int size2;
        int iH12;
        int i4;
        int iA3;
        int iH13;
        int iH14;
        int iJ3;
        int iH15;
        int iJ4;
        int i5;
        h hVar = this;
        f fVar2 = fVar;
        int i6 = 0;
        int i7 = 0;
        int iF2 = 0;
        int i8 = 1048575;
        while (true) {
            int[] iArr = hVar.a;
            if (i6 >= iArr.length) {
                ((m) hVar.l).getClass();
                return fVar2.unknownFields.b() + iF2;
            }
            int iJ5 = hVar.J(i6);
            int I = I(iJ5);
            int i9 = iArr[i6];
            int i10 = iArr[i6 + 2];
            int i11 = i10 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i11 != i8) {
                    i7 = i11 == 1048575 ? 0 : unsafe.getInt(fVar2, i11);
                    i8 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                i = 0;
            }
            long j = iJ5 & 1048575;
            if (I >= jy4.b.a) {
                int i12 = jy4.c.a;
            }
            switch (I) {
                case 0:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iH = e.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 1:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iH2 = e.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    hVar = this;
                    fVar2 = fVar;
                    break;
                case 2:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        long j2 = unsafe.getLong(fVar2, j);
                        iH3 = e.h(i9);
                        iJ = e.j(j2);
                        iF2 += iJ + iH3;
                    }
                    hVar = this;
                    break;
                case 3:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        long j3 = unsafe.getLong(fVar2, j);
                        iH3 = e.h(i9);
                        iJ = e.j(j3);
                        iF2 += iJ + iH3;
                    }
                    hVar = this;
                    break;
                case 4:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        int i13 = unsafe.getInt(fVar2, j);
                        iH4 = e.h(i9);
                        iJ2 = e.j(i13);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hVar = this;
                    break;
                case 5:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iH5 = e.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    hVar = this;
                    fVar2 = fVar;
                    break;
                case 6:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iH2 = e.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    hVar = this;
                    fVar2 = fVar;
                    break;
                case 7:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iH6 = e.h(i9) + 1;
                        iF2 += iH6;
                    }
                    hVar = this;
                    fVar2 = fVar;
                    break;
                case 8:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        Object object = unsafe.getObject(fVar2, j);
                        iF2 = (object instanceof b51 ? e.f(i9, (b51) object) : e.g((String) object) + e.h(i9)) + iF2;
                    }
                    hVar = this;
                    break;
                case 9:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        Object object2 = unsafe.getObject(fVar2, j);
                        bba bbaVarM = hVar.m(i6);
                        Class cls = j.a;
                        iH7 = e.h(i9);
                        iA = ((a) object2).a(bbaVarM);
                        i2 = e.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                    }
                    break;
                case 10:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iF = e.f(i9, (b51) unsafe.getObject(fVar2, j));
                        iF2 += iF;
                    }
                    hVar = this;
                    break;
                case 11:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        int i14 = unsafe.getInt(fVar2, j);
                        iH4 = e.h(i9);
                        iJ2 = e.i(i14);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hVar = this;
                    break;
                case 12:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        int i15 = unsafe.getInt(fVar2, j);
                        iH4 = e.h(i9);
                        iJ2 = e.j(i15);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hVar = this;
                    break;
                case 13:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iH2 = e.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    hVar = this;
                    fVar2 = fVar;
                    break;
                case 14:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        iH5 = e.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    hVar = this;
                    fVar2 = fVar;
                    break;
                case 15:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        int i16 = unsafe.getInt(fVar2, j);
                        iH4 = e.h(i9);
                        iJ2 = e.i((i16 >> 31) ^ (i16 << 1));
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hVar = this;
                    break;
                case 16:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        long j4 = unsafe.getLong(fVar2, j);
                        iH3 = e.h(i9);
                        iJ = e.j((j4 << 1) ^ (j4 >> 63));
                        iF2 += iJ + iH3;
                    }
                    hVar = this;
                    break;
                case 17:
                    if (hVar.o(fVar2, i6, i8, i7, i)) {
                        a aVar = (a) unsafe.getObject(fVar2, j);
                        bba bbaVarM2 = hVar.m(i6);
                        iH8 = e.h(i9) * 2;
                        iA2 = aVar.a(bbaVarM2);
                        iC = iA2 + iH8;
                        iF2 += iC;
                    }
                    break;
                case 18:
                    iC = j.c(i9, (List) unsafe.getObject(fVar2, j));
                    iF2 += iC;
                    break;
                case 19:
                    iC = j.b(i9, (List) unsafe.getObject(fVar2, j));
                    iF2 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(fVar2, j);
                    Class cls2 = j.a;
                    if (list.size() == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = (e.h(i9) * list.size()) + j.e(list);
                    }
                    iF2 += iH9;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(fVar2, j);
                    Class cls3 = j.a;
                    size = list2.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = j.i(list2);
                        iH10 = e.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    List list3 = (List) unsafe.getObject(fVar2, j);
                    Class cls4 = j.a;
                    size = list3.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = j.d(list3);
                        iH10 = e.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    iC = j.c(i9, (List) unsafe.getObject(fVar2, j));
                    iF2 += iC;
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    iC = j.b(i9, (List) unsafe.getObject(fVar2, j));
                    iF2 += iC;
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    List list4 = (List) unsafe.getObject(fVar2, j);
                    Class cls5 = j.a;
                    int size3 = list4.size();
                    iF2 += size3 == 0 ? 0 : (e.h(i9) + 1) * size3;
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    List list5 = (List) unsafe.getObject(fVar2, j);
                    Class cls6 = j.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = e.h(i9) * size4;
                        for (int i17 = 0; i17 < size4; i17++) {
                            Object obj = list5.get(i17);
                            if (obj instanceof b51) {
                                int size5 = ((b51) obj).size();
                                iH9 = e.i(size5) + size5 + iH9;
                            } else {
                                iH9 = e.g((String) obj) + iH9;
                            }
                        }
                    }
                    iF2 += iH9;
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(fVar2, j);
                    bba bbaVarM3 = hVar.m(i6);
                    Class cls7 = j.a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iH11 = 0;
                    } else {
                        iH11 = e.h(i9) * size6;
                        for (int i18 = 0; i18 < size6; i18++) {
                            int iA4 = ((a) list6.get(i18)).a(bbaVarM3);
                            iH11 += e.i(iA4) + iA4;
                        }
                    }
                    iF2 += iH11;
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(fVar2, j);
                    Class cls8 = j.a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = e.h(i9) * size7;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int size8 = ((b51) list7.get(i19)).size();
                            iH9 += e.i(size8) + size8;
                        }
                    }
                    iF2 += iH9;
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    List list8 = (List) unsafe.getObject(fVar2, j);
                    Class cls9 = j.a;
                    size = list8.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = j.h(list8);
                        iH10 = e.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(fVar2, j);
                    Class cls10 = j.a;
                    size = list9.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = j.a(list9);
                        iH10 = e.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 31:
                    iC = j.b(i9, (List) unsafe.getObject(fVar2, j));
                    iF2 += iC;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    iC = j.c(i9, (List) unsafe.getObject(fVar2, j));
                    iF2 += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(fVar2, j);
                    Class cls11 = j.a;
                    size = list10.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = j.f(list10);
                        iH10 = e.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(fVar2, j);
                    Class cls12 = j.a;
                    size = list11.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = j.g(list11);
                        iH10 = e.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(fVar2, j);
                    Class cls13 = j.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(fVar2, j);
                    Class cls14 = j.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 37:
                    size2 = j.e((List) unsafe.getObject(fVar2, j));
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 38:
                    size2 = j.i((List) unsafe.getObject(fVar2, j));
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 39:
                    size2 = j.d((List) unsafe.getObject(fVar2, j));
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(fVar2, j);
                    Class cls15 = j.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(fVar2, j);
                    Class cls16 = j.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(fVar2, j);
                    Class cls17 = j.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 43:
                    size2 = j.h((List) unsafe.getObject(fVar2, j));
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 44:
                    size2 = j.a((List) unsafe.getObject(fVar2, j));
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(fVar2, j);
                    Class cls18 = j.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(fVar2, j);
                    Class cls19 = j.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 47:
                    size2 = j.f((List) unsafe.getObject(fVar2, j));
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 48:
                    size2 = j.g((List) unsafe.getObject(fVar2, j));
                    if (size2 > 0) {
                        iH12 = e.h(i9);
                        i4 = e.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(fVar2, j);
                    bba bbaVarM4 = hVar.m(i6);
                    Class cls20 = j.a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i20 = 0; i20 < size9; i20++) {
                            iA3 += ((a) list19.get(i20)).a(bbaVarM4) + (e.h(i9) * 2);
                        }
                    }
                    iF2 += iA3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(fVar2, j);
                    Object obj2 = hVar.b[(i6 / 3) * 2];
                    hVar.m.getClass();
                    hp7 hp7Var = (hp7) object3;
                    cp7 cp7Var = (cp7) obj2;
                    if (hp7Var.isEmpty()) {
                        iH9 = 0;
                    } else {
                        iH9 = 0;
                        for (Map.Entry entry : hp7Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            cp7Var.getClass();
                            int iH16 = e.h(i9);
                            int iA5 = cp7.a(cp7Var.a, key, value);
                            iH9 += e.i(iA5) + iA5 + iH16;
                        }
                    }
                    iF2 += iH9;
                    break;
                case 51:
                    if (hVar.q(i9, fVar2, i6)) {
                        iH = e.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 52:
                    if (hVar.q(i9, fVar2, i6)) {
                        iH13 = e.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 53:
                    if (hVar.q(i9, fVar2, i6)) {
                        long jZ = z(fVar2, j);
                        iH14 = e.h(i9);
                        iJ3 = e.j(jZ);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 54:
                    if (hVar.q(i9, fVar2, i6)) {
                        long jZ2 = z(fVar2, j);
                        iH14 = e.h(i9);
                        iJ3 = e.j(jZ2);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 55:
                    if (hVar.q(i9, fVar2, i6)) {
                        int iY = y(fVar2, j);
                        iH15 = e.h(i9);
                        iJ4 = e.j(iY);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 56:
                    if (hVar.q(i9, fVar2, i6)) {
                        iH = e.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 57:
                    if (hVar.q(i9, fVar2, i6)) {
                        iH13 = e.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 58:
                    if (hVar.q(i9, fVar2, i6)) {
                        iC = e.h(i9) + 1;
                        iF2 += iC;
                    }
                    break;
                case 59:
                    if (hVar.q(i9, fVar2, i6)) {
                        Object object4 = unsafe.getObject(fVar2, j);
                        iF2 = (object4 instanceof b51 ? e.f(i9, (b51) object4) : e.g((String) object4) + e.h(i9)) + iF2;
                    }
                    break;
                case 60:
                    if (hVar.q(i9, fVar2, i6)) {
                        Object object5 = unsafe.getObject(fVar2, j);
                        bba bbaVarM5 = hVar.m(i6);
                        Class cls21 = j.a;
                        iH7 = e.h(i9);
                        iA = ((a) object5).a(bbaVarM5);
                        i2 = e.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                    }
                    break;
                case 61:
                    if (hVar.q(i9, fVar2, i6)) {
                        iC = e.f(i9, (b51) unsafe.getObject(fVar2, j));
                        iF2 += iC;
                    }
                    break;
                case 62:
                    if (hVar.q(i9, fVar2, i6)) {
                        int iY2 = y(fVar2, j);
                        iH15 = e.h(i9);
                        iJ4 = e.i(iY2);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 63:
                    if (hVar.q(i9, fVar2, i6)) {
                        int iY3 = y(fVar2, j);
                        iH15 = e.h(i9);
                        iJ4 = e.j(iY3);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 64:
                    if (hVar.q(i9, fVar2, i6)) {
                        iH13 = e.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 65:
                    if (hVar.q(i9, fVar2, i6)) {
                        iH = e.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 66:
                    if (hVar.q(i9, fVar2, i6)) {
                        int iY4 = y(fVar2, j);
                        iH15 = e.h(i9);
                        iJ4 = e.i((iY4 >> 31) ^ (iY4 << 1));
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 67:
                    if (hVar.q(i9, fVar2, i6)) {
                        long jZ3 = z(fVar2, j);
                        iH14 = e.h(i9);
                        iJ3 = e.j((jZ3 << 1) ^ (jZ3 >> 63));
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 68:
                    if (hVar.q(i9, fVar2, i6)) {
                        a aVar2 = (a) unsafe.getObject(fVar2, j);
                        bba bbaVarM6 = hVar.m(i6);
                        iH8 = e.h(i9) * 2;
                        iA2 = aVar2.a(bbaVarM6);
                        iC = iA2 + iH8;
                        iF2 += iC;
                    }
                    break;
            }
            i6 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bba
    public final void g(Object obj, vz9 vz9Var) throws IOException {
        int i;
        int i2;
        boolean z;
        h hVar = this;
        vz9Var.getClass();
        e eVar = (e) vz9Var.b;
        int[] iArr = hVar.a;
        int length = iArr.length;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iJ = hVar.J(i5);
            int i7 = iArr[i5];
            int I = I(iJ);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i8 = iArr[i5 + 2];
                i = 1;
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i = 1;
                i2 = 0;
            }
            long j = iJ & i3;
            switch (I) {
                case 0:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.t(i7, Double.doubleToRawLongBits(ijc.c.c(obj, j)));
                    }
                    break;
                case 1:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.r(i7, Float.floatToRawIntBits(ijc.c.d(obj, j)));
                    }
                    hVar = this;
                    break;
                case 2:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.E(i7, unsafe.getLong(obj, j));
                    }
                    hVar = this;
                    break;
                case 3:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.E(i7, unsafe.getLong(obj, j));
                    }
                    hVar = this;
                    break;
                case 4:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.v(i7, unsafe.getInt(obj, j));
                    }
                    hVar = this;
                    break;
                case 5:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.t(i7, unsafe.getLong(obj, j));
                    }
                    hVar = this;
                    break;
                case 6:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.r(i7, unsafe.getInt(obj, j));
                    }
                    hVar = this;
                    break;
                case 7:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.o(i7, ijc.c.a(obj, j));
                    }
                    hVar = this;
                    break;
                case 8:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            eVar.z(i7, (String) object);
                        } else {
                            eVar.p(i7, (b51) object);
                        }
                    }
                    hVar = this;
                    break;
                case 9:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.y(i7, (a) unsafe.getObject(obj, j), hVar.m(i5));
                    }
                    break;
                case 10:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.p(i7, (b51) unsafe.getObject(obj, j));
                    }
                    hVar = this;
                    break;
                case 11:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.C(i7, unsafe.getInt(obj, j));
                    }
                    hVar = this;
                    break;
                case 12:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.v(i7, unsafe.getInt(obj, j));
                    }
                    hVar = this;
                    break;
                case 13:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.r(i7, unsafe.getInt(obj, j));
                    }
                    hVar = this;
                    break;
                case 14:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        eVar.t(i7, unsafe.getLong(obj, j));
                    }
                    hVar = this;
                    break;
                case 15:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        eVar.C(i7, (i10 >> 31) ^ (i10 << 1));
                    }
                    hVar = this;
                    break;
                case 16:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        eVar.E(i7, (j2 >> 63) ^ (j2 << 1));
                    }
                    hVar = this;
                    break;
                case 17:
                    if (hVar.o(obj, i5, i4, i6, i2)) {
                        vz9Var.H(i7, unsafe.getObject(obj, j), hVar.m(i5));
                    }
                    break;
                case 18:
                    j.n(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 19:
                    j.r(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 20:
                    j.t(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 21:
                    j.z(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    j.s(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    j.q(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    j.p(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    j.m(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = j.a;
                    if (list != null && !list.isEmpty()) {
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            eVar.z(i11, (String) list.get(i12));
                        }
                    }
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    bba bbaVarM = hVar.m(i5);
                    Class cls2 = j.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            eVar.y(i13, (a) list2.get(i14), bbaVarM);
                        }
                    }
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = j.a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            eVar.p(i15, (b51) list3.get(i16));
                        }
                    }
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    z = false;
                    j.y(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 30:
                    z = false;
                    j.o(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 31:
                    z = false;
                    j.u(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    z = false;
                    j.v(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 33:
                    z = false;
                    j.w(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 34:
                    z = false;
                    j.x(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, false);
                    break;
                case 35:
                    j.n(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 36:
                    j.r(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 37:
                    j.t(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 38:
                    j.z(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 39:
                    j.s(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 40:
                    j.q(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 41:
                    j.p(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 42:
                    j.m(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 43:
                    j.y(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 44:
                    j.o(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 45:
                    j.u(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 46:
                    j.v(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 47:
                    j.w(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, i);
                    break;
                case 48:
                    j.x(iArr[i5], (List) unsafe.getObject(obj, j), vz9Var, true);
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    bba bbaVarM2 = hVar.m(i5);
                    Class cls4 = j.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            vz9Var.H(i17, list4.get(i18), bbaVarM2);
                        }
                    }
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i19 = 2;
                        Object obj2 = hVar.b[(i5 / 3) * 2];
                        hVar.m.getClass();
                        i46 i46Var = ((cp7) obj2).a;
                        for (Map.Entry entry : ((hp7) object2).entrySet()) {
                            eVar.B(i7, i19);
                            eVar.D(cp7.a(i46Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            gy4.b(eVar, (v1d) i46Var.d, i, key);
                            i19 = 2;
                            gy4.b(eVar, (v1d) i46Var.b, 2, value);
                            i = 1;
                        }
                    }
                    break;
                case 51:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.t(i7, Double.doubleToRawLongBits(((Double) ijc.h(obj, j)).doubleValue()));
                    }
                    break;
                case 52:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.r(i7, Float.floatToRawIntBits(((Float) ijc.h(obj, j)).floatValue()));
                    }
                    break;
                case 53:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.E(i7, z(obj, j));
                    }
                    break;
                case 54:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.E(i7, z(obj, j));
                    }
                    break;
                case 55:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.v(i7, y(obj, j));
                    }
                    break;
                case 56:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.t(i7, z(obj, j));
                    }
                    break;
                case 57:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.r(i7, y(obj, j));
                    }
                    break;
                case 58:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.o(i7, ((Boolean) ijc.h(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (hVar.q(i7, obj, i5)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            eVar.z(i7, (String) object3);
                        } else {
                            eVar.p(i7, (b51) object3);
                        }
                    }
                    break;
                case 60:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.y(i7, (a) unsafe.getObject(obj, j), hVar.m(i5));
                    }
                    break;
                case 61:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.p(i7, (b51) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.C(i7, y(obj, j));
                    }
                    break;
                case 63:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.v(i7, y(obj, j));
                    }
                    break;
                case 64:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.r(i7, y(obj, j));
                    }
                    break;
                case 65:
                    if (hVar.q(i7, obj, i5)) {
                        eVar.t(i7, z(obj, j));
                    }
                    break;
                case 66:
                    if (hVar.q(i7, obj, i5)) {
                        int iY = y(obj, j);
                        eVar.C(i7, (iY >> 31) ^ (iY << 1));
                    }
                    break;
                case 67:
                    if (hVar.q(i7, obj, i5)) {
                        long jZ = z(obj, j);
                        eVar.E(i7, (jZ << i) ^ (jZ >> 63));
                    }
                    break;
                case 68:
                    if (hVar.q(i7, obj, i5)) {
                        vz9Var.H(i7, unsafe.getObject(obj, j), hVar.m(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        ((m) hVar.l).getClass();
        ((f) obj).unknownFields.d(vz9Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[PHI: r3
      0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.bba
    public final int h(f fVar) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iJ = J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iJ;
            int i6 = 1237;
            int iHashCode = 37;
            switch (I(iJ)) {
                case 0:
                    i = i3 * 53;
                    iB = wb6.b(Double.doubleToLongBits(ijc.c.c(fVar, j)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(ijc.c.d(fVar, j));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = wb6.b(ijc.g(fVar, j));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = wb6.b(ijc.g(fVar, j));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = ijc.f(fVar, j);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = wb6.b(ijc.g(fVar, j));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = ijc.f(fVar, j);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zA = ijc.c.a(fVar, j);
                    Charset charset = wb6.a;
                    if (zA) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) ijc.h(fVar, j)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objH = ijc.h(fVar, j);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = ijc.h(fVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = ijc.f(fVar, j);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = ijc.f(fVar, j);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = ijc.f(fVar, j);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = wb6.b(ijc.g(fVar, j));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = ijc.f(fVar, j);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = wb6.b(ijc.g(fVar, j));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objH2 = ijc.h(fVar, j);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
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
                    iB = ijc.h(fVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = ijc.h(fVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = wb6.b(Double.doubleToLongBits(((Double) ijc.h(fVar, j)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) ijc.h(fVar, j)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = wb6.b(z(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = wb6.b(z(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = y(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = wb6.b(z(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = y(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (q(i5, fVar, i4)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) ijc.h(fVar, j)).booleanValue();
                        Charset charset2 = wb6.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ((String) ijc.h(fVar, j)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ijc.h(fVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ijc.h(fVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = y(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = y(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = y(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = wb6.b(z(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = y(fVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = wb6.b(z(fVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (q(i5, fVar, i4)) {
                        i = i3 * 53;
                        iB = ijc.h(fVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        ((m) this.l).getClass();
        return fVar.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // defpackage.bba
    public final boolean i(f fVar, f fVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iJ = J(i);
                long j = iJ & 1048575;
                switch (I(iJ)) {
                    case 0:
                        if (!j(fVar, fVar2, i)) {
                            zL = false;
                        } else {
                            fjc fjcVar = ijc.c;
                            if (Double.doubleToLongBits(fjcVar.c(fVar, j)) != Double.doubleToLongBits(fjcVar.c(fVar2, j))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(fVar, fVar2, i)) {
                            zL = false;
                        } else {
                            fjc fjcVar2 = ijc.c;
                            if (Float.floatToIntBits(fjcVar2.d(fVar, j)) != Float.floatToIntBits(fjcVar2.d(fVar2, j))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(fVar, fVar2, i) || ijc.g(fVar, j) != ijc.g(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 3:
                        if (!j(fVar, fVar2, i) || ijc.g(fVar, j) != ijc.g(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 4:
                        if (!j(fVar, fVar2, i) || ijc.f(fVar, j) != ijc.f(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 5:
                        if (!j(fVar, fVar2, i) || ijc.g(fVar, j) != ijc.g(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 6:
                        if (!j(fVar, fVar2, i) || ijc.f(fVar, j) != ijc.f(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 7:
                        if (!j(fVar, fVar2, i)) {
                            zL = false;
                        } else {
                            fjc fjcVar3 = ijc.c;
                            if (fjcVar3.a(fVar, j) != fjcVar3.a(fVar2, j)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(fVar, fVar2, i) || !j.l(ijc.h(fVar, j), ijc.h(fVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 9:
                        if (!j(fVar, fVar2, i) || !j.l(ijc.h(fVar, j), ijc.h(fVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 10:
                        if (!j(fVar, fVar2, i) || !j.l(ijc.h(fVar, j), ijc.h(fVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 11:
                        if (!j(fVar, fVar2, i) || ijc.f(fVar, j) != ijc.f(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 12:
                        if (!j(fVar, fVar2, i) || ijc.f(fVar, j) != ijc.f(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 13:
                        if (!j(fVar, fVar2, i) || ijc.f(fVar, j) != ijc.f(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 14:
                        if (!j(fVar, fVar2, i) || ijc.g(fVar, j) != ijc.g(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 15:
                        if (!j(fVar, fVar2, i) || ijc.f(fVar, j) != ijc.f(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 16:
                        if (!j(fVar, fVar2, i) || ijc.g(fVar, j) != ijc.g(fVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 17:
                        if (!j(fVar, fVar2, i) || !j.l(ijc.h(fVar, j), ijc.h(fVar2, j))) {
                            zL = false;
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
                        zL = j.l(ijc.h(fVar, j), ijc.h(fVar2, j));
                        break;
                    case 50:
                        zL = j.l(ijc.h(fVar, j), ijc.h(fVar2, j));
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
                        if (ijc.f(fVar, j2) != ijc.f(fVar2, j2) || !j.l(ijc.h(fVar, j), ijc.h(fVar2, j))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                m mVar = (m) this.l;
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

    public final boolean j(f fVar, f fVar2, int i) {
        return n(i, fVar) == n(i, fVar2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (ijc.h(obj, J(i) & 1048575) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[qq6.q(i, 3, 2, 1)] == null) {
            return;
        }
        lb8.a();
    }

    public final bba m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        bba bbaVar = (bba) objArr[i2];
        if (bbaVar != null) {
            return bbaVar;
        }
        bba bbaVarA = ne9.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = bbaVarA;
        return bbaVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & ijc.f(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iJ = J(i);
        long j2 = iJ & 1048575;
        switch (I(iJ)) {
            case 0:
                if (Double.doubleToRawLongBits(ijc.c.c(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(ijc.c.d(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (ijc.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (ijc.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (ijc.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (ijc.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (ijc.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return ijc.c.a(obj, j2);
            case 8:
                Object objH = ijc.h(obj, j2);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof b51) {
                    return !b51.c.equals(objH);
                }
                g8a.b();
                return false;
            case 9:
                if (ijc.h(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !b51.c.equals(ijc.h(obj, j2));
            case 11:
                if (ijc.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (ijc.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (ijc.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (ijc.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (ijc.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (ijc.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (ijc.h(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                g8a.b();
                return false;
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean q(int i, Object obj, int i2) {
        return ijc.f(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final void r(Object obj, int i, Object obj2, lv4 lv4Var, d dVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        long J = J(i) & 1048575;
        Object objH = ijc.h(obj, J);
        kp7 kp7Var = this.m;
        if (objH == null) {
            kp7Var.getClass();
            objH = hp7.b.d();
            ijc.o(obj, J, objH);
        } else {
            kp7Var.getClass();
            if (!((hp7) objH).a) {
                Object objD = hp7.b.d();
                kp7.a(objD, objH);
                ijc.o(obj, J, objD);
                objH = objD;
            }
        }
        kp7Var.getClass();
        hp7 hp7Var = (hp7) objH;
        i46 i46Var = ((cp7) obj2).a;
        dVar.w(2);
        cu2 cu2Var = dVar.a;
        int iT = cu2Var.t(cu2Var.M());
        Object obj3 = i46Var.c;
        Object objI = "";
        Object objI2 = obj3;
        while (true) {
            try {
                int iA = dVar.a();
                if (iA == Integer.MAX_VALUE || cu2Var.l()) {
                    break;
                }
                if (iA == 1) {
                    objI = dVar.i((v1d) i46Var.d, null, null);
                } else if (iA != 2) {
                    try {
                        if (!dVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!dVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objI2 = dVar.i((v1d) i46Var.b, obj3.getClass(), lv4Var);
                }
            } catch (Throwable th) {
                cu2Var.r(iT);
                throw th;
            }
        }
        hp7Var.put(objI, objI2);
        cu2Var.r(iT);
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                s16.h(this.a[i], obj2);
                return;
            }
            bba bbaVarM = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    f fVarD = bbaVarM.d();
                    bbaVarM.a(fVarD, object);
                    unsafe.putObject(obj, J, fVarD);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                f fVarD2 = bbaVarM.d();
                bbaVarM.a(fVarD2, object2);
                unsafe.putObject(obj, J, fVarD2);
                object2 = fVarD2;
            }
            bbaVarM.a(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, obj2, i)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                s16.h(iArr[i], obj2);
                return;
            }
            bba bbaVarM = m(i);
            if (!q(i2, obj, i)) {
                if (p(object)) {
                    f fVarD = bbaVarM.d();
                    bbaVarM.a(fVarD, object);
                    unsafe.putObject(obj, J, fVarD);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                f fVarD2 = bbaVarM.d();
                bbaVarM.a(fVarD2, object2);
                unsafe.putObject(obj, J, fVarD2);
                object2 = fVarD2;
            }
            bbaVarM.a(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        bba bbaVarM = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return bbaVarM.d();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        f fVarD = bbaVarM.d();
        if (object != null) {
            bbaVarM.a(fVarD, object);
        }
        return fVarD;
    }

    public final Object v(int i, Object obj, int i2) {
        bba bbaVarM = m(i2);
        if (!q(i, obj, i2)) {
            return bbaVarM.d();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        f fVarD = bbaVarM.d();
        if (object != null) {
            bbaVarM.a(fVarD, object);
        }
        return fVarD;
    }
}
