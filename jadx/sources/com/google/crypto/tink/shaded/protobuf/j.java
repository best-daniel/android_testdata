package com.google.crypto.tink.shaded.protobuf;

import defpackage.a17;
import defpackage.c51;
import defpackage.ia6;
import defpackage.mk7;
import defpackage.s16;
import defpackage.ub6;
import defpackage.yn7;
import defpackage.z41;
import defpackage.zaa;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final Class a;
    public static final k b;
    public static final k c;
    public static final m d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = v(false);
        c = v(true);
        d = new m();
    }

    public static void A(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                eVar.p(i, 1);
                eVar.n(jDoubleToRawLongBits);
                i2++;
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        eVar.q(i3);
        while (i2 < list.size()) {
            eVar.n(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void B(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                eVar.p(i, 0);
                eVar.o(iIntValue);
            }
            return;
        }
        eVar.p(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += e.f(((Integer) list.get(i3)).intValue());
        }
        eVar.q(iF);
        for (int i4 = 0; i4 < list.size(); i4++) {
            eVar.o(((Integer) list.get(i4)).intValue());
        }
    }

    public static void C(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                eVar.p(i, 5);
                eVar.m(iIntValue);
                i2++;
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        eVar.q(i3);
        while (i2 < list.size()) {
            eVar.m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void D(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                eVar.p(i, 1);
                eVar.n(jLongValue);
                i2++;
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        eVar.q(i3);
        while (i2 < list.size()) {
            eVar.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void E(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iFloatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                eVar.p(i, 5);
                eVar.m(iFloatToRawIntBits);
                i2++;
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        eVar.q(i3);
        while (i2 < list.size()) {
            eVar.m(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void F(int i, List list, yn7 yn7Var, zaa zaaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yn7Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            yn7Var.O(i, list.get(i2), zaaVar);
        }
    }

    public static void G(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                eVar.p(i, 0);
                eVar.o(iIntValue);
            }
            return;
        }
        eVar.p(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += e.f(((Integer) list.get(i3)).intValue());
        }
        eVar.q(iF);
        for (int i4 = 0; i4 < list.size(); i4++) {
            eVar.o(((Integer) list.get(i4)).intValue());
        }
    }

    public static void H(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                eVar.p(i, 0);
                eVar.r(jLongValue);
            }
            return;
        }
        eVar.p(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += e.j(((Long) list.get(i3)).longValue());
        }
        eVar.q(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            eVar.r(((Long) list.get(i4)).longValue());
        }
    }

    public static void I(int i, List list, yn7 yn7Var, zaa zaaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yn7Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            yn7Var.P(i, list.get(i2), zaaVar);
        }
    }

    public static void J(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                eVar.p(i, 5);
                eVar.m(iIntValue);
                i2++;
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        eVar.q(i3);
        while (i2 < list.size()) {
            eVar.m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void K(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                eVar.p(i, 1);
                eVar.n(jLongValue);
                i2++;
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        eVar.q(i3);
        while (i2 < list.size()) {
            eVar.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void L(int i, List list, yn7 yn7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                eVar.p(i, 0);
                eVar.q((iIntValue >> 31) ^ (iIntValue << 1));
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += e.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        eVar.q(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue3 = ((Integer) list.get(i5)).intValue();
            eVar.q((iIntValue3 >> 31) ^ (iIntValue3 << 1));
        }
    }

    public static void M(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                eVar.p(i, 0);
                eVar.r((jLongValue >> 63) ^ (jLongValue << 1));
            }
            return;
        }
        eVar.p(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += e.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        eVar.q(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            eVar.r((jLongValue3 >> 63) ^ (jLongValue3 << 1));
        }
    }

    public static void N(int i, List list, yn7 yn7Var) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        byte[] bArr = eVar.b;
        int i2 = eVar.c;
        if (!(list instanceof a17)) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                String str = (String) list.get(i3);
                eVar.p(i, 2);
                int i4 = eVar.d;
                try {
                    int i5 = e.i(str.length() * 3);
                    int i6 = e.i(str.length());
                    if (i6 == i5) {
                        int i7 = i4 + i6;
                        eVar.d = i7;
                        int iB = o.a.b(str, bArr, i7, i2 - i7);
                        eVar.d = i4;
                        eVar.q((iB - i4) - i6);
                        eVar.d = iB;
                    } else {
                        eVar.q(o.a(str));
                        int i8 = eVar.d;
                        eVar.d = o.a.b(str, bArr, i8, i2 - i8);
                    }
                } catch (Utf8$UnpairedSurrogateException e) {
                    eVar.d = i4;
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
            return;
        }
        a17 a17Var = (a17) list;
        for (int i9 = 0; i9 < list.size(); i9++) {
            Object objG = a17Var.g(i9);
            if (objG instanceof String) {
                String str2 = (String) objG;
                eVar.p(i, 2);
                int i10 = eVar.d;
                try {
                    int i11 = e.i(str2.length() * 3);
                    int i12 = e.i(str2.length());
                    if (i12 == i11) {
                        int i13 = i10 + i12;
                        eVar.d = i13;
                        int iB2 = o.a.b(str2, bArr, i13, i2 - i13);
                        eVar.d = i10;
                        eVar.q((iB2 - i10) - i12);
                        eVar.d = iB2;
                    } else {
                        eVar.q(o.a(str2));
                        int i14 = eVar.d;
                        eVar.d = o.a.b(str2, bArr, i14, i2 - i14);
                    }
                } catch (Utf8$UnpairedSurrogateException e4) {
                    eVar.d = i10;
                    e.e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e4);
                    byte[] bytes2 = str2.getBytes(ub6.a);
                    try {
                        eVar.q(bytes2.length);
                        eVar.l(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e5) {
                        throw new CodedOutputStream$OutOfSpaceException(e5);
                    }
                } catch (IndexOutOfBoundsException e6) {
                    throw new CodedOutputStream$OutOfSpaceException(e6);
                }
            } else {
                c51 c51Var = (c51) objG;
                eVar.p(i, 2);
                eVar.q(c51Var.size());
                z41 z41Var = (z41) c51Var;
                eVar.l(z41Var.d, z41Var.j(), z41Var.size());
            }
        }
    }

    public static void O(int i, List list, yn7 yn7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                eVar.p(i, 0);
                eVar.q(iIntValue);
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += e.i(((Integer) list.get(i4)).intValue());
        }
        eVar.q(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            eVar.q(((Integer) list.get(i5)).intValue());
        }
    }

    public static void P(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                eVar.p(i, 0);
                eVar.r(jLongValue);
            }
            return;
        }
        eVar.p(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += e.j(((Long) list.get(i3)).longValue());
        }
        eVar.q(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            eVar.r(((Long) list.get(i4)).longValue());
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = e.h(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iH += e.b((c51) list.get(i2));
        }
        return iH;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e.h(i) * size) + c(list);
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ia6) {
            ia6 ia6Var = (ia6) list;
            if (size <= 0) {
                return 0;
            }
            ia6Var.f(0);
            throw null;
        }
        int iF = 0;
        for (int i = 0; i < size; i++) {
            iF += e.f(((Integer) list.get(i)).intValue());
        }
        return iF;
    }

    public static int d(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return e.c(i) * size;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return e.d(i) * size;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e.h(i) * size) + i(list);
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ia6) {
            ia6 ia6Var = (ia6) list;
            if (size <= 0) {
                return 0;
            }
            ia6Var.f(0);
            throw null;
        }
        int iF = 0;
        for (int i = 0; i < size; i++) {
            iF += e.f(((Integer) list.get(i)).intValue());
        }
        return iF;
    }

    public static int j(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (e.h(i) * list.size()) + k(list);
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mk7) {
            mk7 mk7Var = (mk7) list;
            if (size <= 0) {
                return 0;
            }
            mk7Var.f(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += e.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int l(int i, List list, zaa zaaVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = e.h(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int iA = ((a) list.get(i2)).a(zaaVar);
            iH += e.i(iA) + iA;
        }
        return iH;
    }

    public static int m(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e.h(i) * size) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ia6) {
            ia6 ia6Var = (ia6) list;
            if (size <= 0) {
                return 0;
            }
            ia6Var.f(0);
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue = ((Integer) list.get(i2)).intValue();
            i += e.i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return i;
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e.h(i) * size) + p(list);
    }

    public static int p(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mk7) {
            mk7 mk7Var = (mk7) list;
            if (size <= 0) {
                return 0;
            }
            mk7Var.f(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iJ += e.j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ;
    }

    public static int q(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iH = e.h(i) * size;
        if (!(list instanceof a17)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof c51) {
                    int size2 = ((c51) obj).size();
                    iH = e.i(size2) + size2 + iH;
                } else {
                    iH = e.g((String) obj) + iH;
                }
                i2++;
            }
            return iH;
        }
        a17 a17Var = (a17) list;
        while (i2 < size) {
            Object objG = a17Var.g(i2);
            if (objG instanceof c51) {
                int size3 = ((c51) objG).size();
                iH = e.i(size3) + size3 + iH;
            } else {
                iH = e.g((String) objG) + iH;
            }
            i2++;
        }
        return iH;
    }

    public static int r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e.h(i) * size) + s(list);
    }

    public static int s(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ia6) {
            ia6 ia6Var = (ia6) list;
            if (size <= 0) {
                return 0;
            }
            ia6Var.f(0);
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += e.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int t(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e.h(i) * size) + u(list);
    }

    public static int u(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mk7) {
            mk7 mk7Var = (mk7) list;
            if (size <= 0) {
                return 0;
            }
            mk7Var.f(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += e.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static k v(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (k) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void w(k kVar, Object obj, Object obj2) {
        ((m) kVar).getClass();
        f fVar = (f) obj;
        l lVar = fVar.unknownFields;
        l lVar2 = ((f) obj2).unknownFields;
        l lVar3 = l.f;
        if (!lVar3.equals(lVar2)) {
            if (lVar3.equals(lVar)) {
                int i = lVar.a + lVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(lVar.b, i);
                System.arraycopy(lVar2.b, 0, iArrCopyOf, lVar.a, lVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(lVar.c, i);
                System.arraycopy(lVar2.c, 0, objArrCopyOf, lVar.a, lVar2.a);
                lVar = new l(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                lVar.getClass();
                if (!lVar2.equals(lVar3)) {
                    if (!lVar.e) {
                        s16.e();
                        return;
                    }
                    int i2 = lVar.a + lVar2.a;
                    lVar.a(i2);
                    System.arraycopy(lVar2.b, 0, lVar.b, lVar.a, lVar2.a);
                    System.arraycopy(lVar2.c, 0, lVar.c, lVar.a, lVar2.a);
                    lVar.a = i2;
                }
            }
        }
        fVar.unknownFields = lVar;
    }

    public static boolean x(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void y(int i, List list, yn7 yn7Var, boolean z) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e eVar = (e) yn7Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                eVar.p(i, 0);
                eVar.k(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        eVar.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        eVar.q(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            eVar.k(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void z(int i, List list, yn7 yn7Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yn7Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            e eVar = (e) yn7Var.b;
            c51 c51Var = (c51) list.get(i2);
            eVar.p(i, 2);
            eVar.q(c51Var.size());
            z41 z41Var = (z41) c51Var;
            eVar.l(z41Var.d, z41Var.j(), z41Var.size());
        }
    }
}
