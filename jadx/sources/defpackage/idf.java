package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class idf {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static Type a(Type type) {
        if (!Collection.class.isAssignableFrom(Collection.class)) {
            g8a.b();
            return null;
        }
        Type typeH = lmc.h(type, Collection.class, lmc.c(type, Collection.class, Collection.class), new LinkedHashSet());
        if (typeH instanceof WildcardType) {
            typeH = ((WildcardType) typeH).getUpperBounds()[0];
        }
        return typeH instanceof ParameterizedType ? ((ParameterizedType) typeH).getActualTypeArguments()[0] : Object.class;
    }

    public static yx7 b(ms2 ms2Var, String str) {
        yx7 yx7Var;
        HashMap map = yx7.c;
        synchronized (map) {
            try {
                Object yx7Var2 = map.get(str);
                if (yx7Var2 == null) {
                    yx7Var2 = new yx7(ms2Var, str);
                    map.put(str, yx7Var2);
                }
                yx7Var = (yx7) yx7Var2;
                if (!yx7Var.b.equals(ms2Var)) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return yx7Var;
    }

    public static byte[] c(a44[] a44VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (a44 a44Var : a44VarArr) {
            length += ((((a44Var.g * 2) + 7) & (-8)) / 8) + (a44Var.e * 2) + f(a44Var.a, a44Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + a44Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, kdf.c)) {
            int length2 = a44VarArr.length;
            while (i < length2) {
                a44 a44Var2 = a44VarArr[i];
                u(byteArrayOutputStream, a44Var2, f(a44Var2.a, a44Var2.b, bArr));
                t(byteArrayOutputStream, a44Var2);
                i++;
            }
        } else {
            for (a44 a44Var3 : a44VarArr) {
                u(byteArrayOutputStream, a44Var3, f(a44Var3.a, a44Var3.b, bArr));
            }
            int length3 = a44VarArr.length;
            while (i < length3) {
                t(byteArrayOutputStream, a44VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static Object d(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            oq3.n(oe9.j(i, "must be power of 2 between 2^1 and 2^30: "));
            return null;
        }
        if (i <= 256) {
            return new byte[i];
        }
        return i <= 65536 ? new short[i] : new int[i];
    }

    public static boolean e(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type2 instanceof GenericArrayType ? e(((Class) type).getComponentType(), ((GenericArrayType) type2).getGenericComponentType()) : type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType instanceof fmc ? ((fmc) parameterizedType).c : parameterizedType.getActualTypeArguments(), parameterizedType2 instanceof fmc ? ((fmc) parameterizedType2).c : parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof Class) {
                return e(((Class) type2).getComponentType(), ((GenericArrayType) type).getGenericComponentType());
            }
            if (type2 instanceof GenericArrayType) {
                return e(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static String f(String str, String str2, byte[] bArr) {
        byte[] bArr2 = kdf.e;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = kdf.d;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return ch0.l(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static Class g(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) g(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return g(((WildcardType) type).getUpperBounds()[0]);
        }
        omc.j("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
        return null;
    }

    public static int h(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static fmc i(Class cls, Type... typeArr) {
        if (typeArr.length != 0) {
            return new fmc(null, cls, typeArr);
        }
        ms4.m(cls, "Missing type arguments for ");
        return null;
    }

    public static int[] j(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iD = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iD += (int) xpf.d(byteArrayInputStream, 2);
            iArr[i2] = iD;
        }
        return iArr;
    }

    public static a44[] k(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, a44[] a44VarArr) throws IOException {
        byte[] bArr3 = kdf.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, kdf.g)) {
                oq3.j("Unsupported meta version");
                return null;
            }
            int iD = (int) xpf.d(fileInputStream, 2);
            byte[] bArrC = xpf.c(fileInputStream, (int) xpf.d(fileInputStream, 4), (int) xpf.d(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                oq3.j("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
            try {
                a44[] a44VarArrM = m(byteArrayInputStream, bArr2, iD, a44VarArr);
                byteArrayInputStream.close();
                return a44VarArrM;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(kdf.a, bArr2)) {
            oq3.j("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            oq3.j("Unsupported meta version");
            return null;
        }
        int iD2 = (int) xpf.d(fileInputStream, 1);
        byte[] bArrC2 = xpf.c(fileInputStream, (int) xpf.d(fileInputStream, 4), (int) xpf.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            oq3.j("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrC2);
        try {
            a44[] a44VarArrL = l(byteArrayInputStream2, iD2, a44VarArr);
            byteArrayInputStream2.close();
            return a44VarArrL;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static a44[] l(ByteArrayInputStream byteArrayInputStream, int i, a44[] a44VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new a44[0];
        }
        if (i != a44VarArr.length) {
            oq3.j("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iD = (int) xpf.d(byteArrayInputStream, 2);
            iArr[i2] = (int) xpf.d(byteArrayInputStream, 2);
            strArr[i2] = new String(xpf.b(byteArrayInputStream, iD), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            a44 a44Var = a44VarArr[i3];
            if (!a44Var.b.equals(strArr[i3])) {
                oq3.j("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            a44Var.e = i4;
            a44Var.h = j(byteArrayInputStream, i4);
        }
        return a44VarArr;
    }

    public static a44[] m(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, a44[] a44VarArr) {
        a44 a44Var;
        if (byteArrayInputStream.available() == 0) {
            return new a44[0];
        }
        if (i != a44VarArr.length) {
            oq3.j("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            xpf.d(byteArrayInputStream, 2);
            String str = new String(xpf.b(byteArrayInputStream, (int) xpf.d(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jD = xpf.d(byteArrayInputStream, 4);
            int iD = (int) xpf.d(byteArrayInputStream, 2);
            if (a44VarArr.length <= 0) {
                a44Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i3 = 0;
            while (true) {
                if (i3 >= a44VarArr.length) {
                    a44Var = null;
                    break;
                }
                if (a44VarArr[i3].b.equals(strSubstring)) {
                    a44Var = a44VarArr[i3];
                    break;
                }
                i3++;
            }
            if (a44Var == null) {
                oq3.j("Missing profile key: ".concat(str));
                return null;
            }
            a44Var.d = jD;
            int[] iArrJ = j(byteArrayInputStream, iD);
            if (Arrays.equals(bArr, kdf.e)) {
                a44Var.e = iD;
                a44Var.h = iArrJ;
            }
        }
        return a44VarArr;
    }

    public static a44[] n(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, kdf.b)) {
            oq3.j("Unsupported version");
            return null;
        }
        int iD = (int) xpf.d(fileInputStream, 1);
        byte[] bArrC = xpf.c(fileInputStream, (int) xpf.d(fileInputStream, 4), (int) xpf.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            oq3.j("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
        try {
            a44[] a44VarArrO = o(byteArrayInputStream, str, iD);
            byteArrayInputStream.close();
            return a44VarArrO;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static a44[] o(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new a44[0];
        }
        a44[] a44VarArr = new a44[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iD = (int) xpf.d(byteArrayInputStream, 2);
            int iD2 = (int) xpf.d(byteArrayInputStream, 2);
            a44VarArr[i3] = new a44(str, new String(xpf.b(byteArrayInputStream, iD), StandardCharsets.UTF_8), xpf.d(byteArrayInputStream, 4), iD2, (int) xpf.d(byteArrayInputStream, 4), (int) xpf.d(byteArrayInputStream, 4), new int[iD2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            a44 a44Var = a44VarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = a44Var.f;
            int i6 = a44Var.g;
            TreeMap treeMap = a44Var.i;
            int i7 = iAvailable - i5;
            int iD3 = i2;
            while (byteArrayInputStream.available() > i7) {
                iD3 += (int) xpf.d(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iD3), 1);
                int iD4 = (int) xpf.d(byteArrayInputStream, 2);
                while (iD4 > 0) {
                    xpf.d(byteArrayInputStream, 2);
                    int iD5 = (int) xpf.d(byteArrayInputStream, 1);
                    if (iD5 != 6 && iD5 != 7) {
                        while (iD5 > 0) {
                            xpf.d(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iD6 = (int) xpf.d(byteArrayInputStream, 1); iD6 > 0; iD6--) {
                                xpf.d(byteArrayInputStream, 2);
                            }
                            iD5--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iD4--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                oq3.j("Read too much data during profile line parse");
                return null;
            }
            a44Var.h = j(byteArrayInputStream, a44Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(xpf.b(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return a44VarArr;
    }

    public static int p(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iK = old.k(obj);
        int i2 = iK & i;
        int iQ = q(i2, obj3);
        if (iQ != 0) {
            int i3 = ~i;
            int i4 = iK & i3;
            int i5 = -1;
            while (true) {
                int i6 = iQ - 1;
                int i7 = iArr[i6];
                if ((i7 & i3) == i4 && jmf.a(obj, objArr[i6]) && (objArr2 == null || jmf.a(obj2, objArr2[i6]))) {
                    int i8 = i7 & i;
                    if (i5 == -1) {
                        r(i2, obj3, i8);
                        return i6;
                    }
                    iArr[i5] = h(iArr[i5], i8, i);
                    return i6;
                }
                int i9 = i7 & i;
                if (i9 == 0) {
                    break;
                }
                i5 = i6;
                iQ = i9;
            }
        }
        return -1;
    }

    public static int q(int i, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    public static void r(int i, Object obj, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public static boolean s(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, a44[] a44VarArr) throws IOException {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = kdf.a;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = kdf.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrC = c(a44VarArr, bArr3);
                xpf.e(byteArrayOutputStream, a44VarArr.length, 1);
                xpf.e(byteArrayOutputStream, bArrC.length, 4);
                byte[] bArrA = xpf.a(bArrC);
                xpf.e(byteArrayOutputStream, bArrA.length, 4);
                byteArrayOutputStream.write(bArrA);
                return true;
            }
            byte[] bArr4 = kdf.d;
            if (Arrays.equals(bArr, bArr4)) {
                xpf.e(byteArrayOutputStream, a44VarArr.length, 1);
                for (a44 a44Var : a44VarArr) {
                    int size = a44Var.i.size() * 4;
                    String strF = f(a44Var.a, a44Var.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    xpf.f(strF.getBytes(charset).length, byteArrayOutputStream);
                    xpf.f(a44Var.h.length, byteArrayOutputStream);
                    xpf.e(byteArrayOutputStream, size, 4);
                    xpf.e(byteArrayOutputStream, a44Var.c, 4);
                    byteArrayOutputStream.write(strF.getBytes(charset));
                    Iterator it = a44Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        xpf.f(((Integer) it.next()).intValue(), byteArrayOutputStream);
                        xpf.f(0, byteArrayOutputStream);
                    }
                    for (int i2 : a44Var.h) {
                        xpf.f(i2, byteArrayOutputStream);
                    }
                }
                return true;
            }
            byte[] bArr5 = kdf.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrC2 = c(a44VarArr, bArr5);
                xpf.e(byteArrayOutputStream, a44VarArr.length, 1);
                xpf.e(byteArrayOutputStream, bArrC2.length, 4);
                byte[] bArrA2 = xpf.a(bArrC2);
                xpf.e(byteArrayOutputStream, bArrA2.length, 4);
                byteArrayOutputStream.write(bArrA2);
                return true;
            }
            byte[] bArr6 = kdf.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            xpf.f(a44VarArr.length, byteArrayOutputStream);
            for (a44 a44Var2 : a44VarArr) {
                String str = a44Var2.a;
                TreeMap treeMap = a44Var2.i;
                String strF2 = f(str, a44Var2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                xpf.f(strF2.getBytes(charset2).length, byteArrayOutputStream);
                xpf.f(treeMap.size(), byteArrayOutputStream);
                xpf.f(a44Var2.h.length, byteArrayOutputStream);
                xpf.e(byteArrayOutputStream, a44Var2.c, 4);
                byteArrayOutputStream.write(strF2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    xpf.f(((Integer) it2.next()).intValue(), byteArrayOutputStream);
                }
                for (int i3 : a44Var2.h) {
                    xpf.f(i3, byteArrayOutputStream);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            xpf.f(a44VarArr.length, byteArrayOutputStream2);
            int i4 = 2;
            int i5 = 2;
            for (a44 a44Var3 : a44VarArr) {
                xpf.e(byteArrayOutputStream2, a44Var3.c, 4);
                xpf.e(byteArrayOutputStream2, a44Var3.d, 4);
                xpf.e(byteArrayOutputStream2, a44Var3.g, 4);
                String strF3 = f(a44Var3.a, a44Var3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strF3.getBytes(charset3).length;
                xpf.f(length2, byteArrayOutputStream2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strF3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            o2d o2dVar = new o2d(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(o2dVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < a44VarArr.length) {
                try {
                    a44 a44Var4 = a44VarArr[i6];
                    xpf.f(i6, byteArrayOutputStream3);
                    xpf.f(a44Var4.e, byteArrayOutputStream3);
                    i7 = i7 + 4 + (a44Var4.e * i4);
                    int[] iArr = a44Var4.h;
                    int length3 = iArr.length;
                    int i8 = i;
                    while (i < length3) {
                        int i9 = iArr[i];
                        xpf.f(i9 - i8, byteArrayOutputStream3);
                        i++;
                        i4 = i4;
                        i8 = i9;
                    }
                    i6++;
                    i = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            int i10 = i4;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            o2d o2dVar2 = new o2d(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(o2dVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < a44VarArr.length) {
                try {
                    a44 a44Var5 = a44VarArr[i11];
                    Iterator it3 = a44Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        v(byteArrayOutputStream5, iIntValue, a44Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            w(byteArrayOutputStream6, a44Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            xpf.f(i11, byteArrayOutputStream4);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i13 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            xpf.e(byteArrayOutputStream4, length4, 4);
                            xpf.f(iIntValue, byteArrayOutputStream4);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i13 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            o2d o2dVar3 = new o2d(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList2.add(o2dVar3);
            long size2 = 12 + ((long) (arrayList2.size() * 16));
            xpf.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                o2d o2dVar4 = (o2d) arrayList2.get(i14);
                int i15 = o2dVar4.a;
                byte[] bArr7 = o2dVar4.b;
                int i16 = i10;
                if (i15 == 1) {
                    j = 0;
                } else if (i15 == i16) {
                    j = 1;
                } else if (i15 == 3) {
                    j = 2;
                } else if (i15 == 4) {
                    j = 3;
                } else {
                    if (i15 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                xpf.e(byteArrayOutputStream, j, 4);
                xpf.e(byteArrayOutputStream, size2, 4);
                if (o2dVar4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrA3 = xpf.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrA3);
                    xpf.e(byteArrayOutputStream, bArrA3.length, 4);
                    xpf.e(byteArrayOutputStream, length5, 4);
                    length = bArrA3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    xpf.e(byteArrayOutputStream, bArr7.length, 4);
                    xpf.e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i14++;
                arrayList5 = arrayList;
                i10 = i16;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, a44 a44Var) throws IOException {
        w(byteArrayOutputStream, a44Var);
        int i = a44Var.g;
        int[] iArr = a44Var.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            xpf.f(i4 - i3, byteArrayOutputStream);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : a44Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, a44 a44Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        xpf.f(str.getBytes(charset).length, byteArrayOutputStream);
        xpf.f(a44Var.e, byteArrayOutputStream);
        xpf.e(byteArrayOutputStream, a44Var.f, 4);
        xpf.e(byteArrayOutputStream, a44Var.c, 4);
        xpf.e(byteArrayOutputStream, a44Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, int i, a44 a44Var) throws IOException {
        int i2 = a44Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : a44Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void w(ByteArrayOutputStream byteArrayOutputStream, a44 a44Var) {
        int i = 0;
        for (Map.Entry entry : a44Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                xpf.f(iIntValue - i, byteArrayOutputStream);
                xpf.f(0, byteArrayOutputStream);
                i = iIntValue;
            }
        }
    }
}
