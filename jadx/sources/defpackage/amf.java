package defpackage;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class amf {
    public static final fn9 a = new fn9(0.0f, 0.0f, 10.0f, 10.0f);

    public static void a(Object obj, StringBuilder sb) {
        int iLastIndexOf;
        if (obj == null) {
            sb.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static final o58 b(yta ytaVar, Function1 function1) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            vta vtaVarA = ytaVar.a();
            lw6 lw6Var = vtaVarA.c;
            if (lw6Var.J() && lw6Var.I()) {
                fn9 fn9VarG = vtaVarA.g();
                o58 o58Var = new o58(48);
                o26 o26Var = new o26(21, (byte) 0);
                o26Var.M(hwe.f(fn9VarG));
                e(new o26(21, (byte) 0), o26Var, o58Var, vtaVarA, vtaVarA, function1);
                return o58Var;
            }
            o58 o58Var2 = oa6.a;
            o58Var2.getClass();
            return o58Var2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void c(o26 o26Var, o26 o26Var2, o58 o58Var, vta vtaVar, vta vtaVar2, Function1 function1) {
        o26 o26Var3 = o26Var;
        Region region = (Region) o26Var3.b;
        o26 o26Var4 = o26Var2;
        Region region2 = (Region) o26Var4.b;
        lw6 lw6Var = vtaVar2.c;
        lw6 lw6Var2 = vtaVar2.c;
        if (!lw6Var.J() || !lw6Var2.I() || region2.isEmpty()) {
            if (vtaVar2.n()) {
                d(o58Var, vtaVar, vtaVar2);
                return;
            }
            return;
        }
        fn9 fn9VarM = vtaVar2.m();
        if (fn9VarM.h()) {
            r14 r14VarF = vtaVar2.f();
            if (r14VarF == null) {
                v86 v86Var = (v86) lw6Var2.T1.d;
                fn9VarM = j3f.e(v86Var).N(v86Var, false);
            } else {
                t08 t08Var = ((t08) r14VarF).a;
                Object objG = vtaVar2.d.a.g(pta.b);
                if (objG == null) {
                    objG = null;
                }
                fn9VarM = gwe.c(t08Var, objG != null, false);
            }
        }
        ta6 ta6VarF = hwe.f(fn9VarM);
        o26Var3.M(ta6VarF);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i = vtaVar2.f;
            vta vtaVar3 = vtaVar;
            if (i == vtaVar3.f) {
                i = -1;
            }
            Rect bounds = region.getBounds();
            xta xtaVar = new xta(vtaVar2, new ta6(bounds.left, bounds.top, bounds.right, bounds.bottom));
            o58 o58Var2 = o58Var;
            o58Var2.i(i, xtaVar);
            List listJ = vta.j(4, vtaVar2);
            int size = listJ.size() - 1;
            while (-1 < size) {
                if (!((Boolean) function1.invoke(listJ.get(size))).booleanValue()) {
                    c(o26Var3, o26Var4, o58Var2, vtaVar3, (vta) listJ.get(size), function1);
                }
                size--;
                o26Var3 = o26Var;
                o26Var4 = o26Var2;
                o58Var2 = o58Var;
                vtaVar3 = vtaVar;
            }
            if (i(vtaVar2)) {
                region2.op(ta6VarF.a, ta6VarF.b, ta6VarF.c, ta6VarF.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void d(o58 o58Var, vta vtaVar, vta vtaVar2) {
        lw6 lw6Var;
        vta vtaVarL = vtaVar2.l();
        fn9 fn9VarG = (vtaVarL == null || (lw6Var = vtaVarL.c) == null || !lw6Var.J()) ? a : vtaVarL.g();
        int i = vtaVar2.f;
        if (i == vtaVar.f) {
            i = -1;
        }
        o58Var.i(i, new xta(vtaVar2, hwe.f(fn9VarG)));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    /* JADX WARN: Code duplicated, block: B:82:0x0177  */
    /* JADX WARN: Code duplicated, block: B:83:0x017a  */
    public static final void e(o26 o26Var, o26 o26Var2, o58 o58Var, vta vtaVar, vta vtaVar2, Function1 function1) {
        int size;
        boolean z;
        fn9 fn9VarC;
        vta vtaVar3 = vtaVar;
        Function1 function2 = function1;
        int i = vtaVar3.f;
        Region region = (Region) o26Var.b;
        o26 o26Var3 = o26Var2;
        Region region2 = (Region) o26Var3.b;
        lw6 lw6Var = vtaVar2.c;
        qta qtaVar = vtaVar2.d;
        lw6 lw6Var2 = vtaVar2.c;
        int i2 = vtaVar2.f;
        boolean z2 = (lw6Var.J() && lw6Var2.I()) ? false : true;
        if (!region2.isEmpty() || i2 == i) {
            if (!z2 || vtaVar2.n()) {
                ta6 ta6VarF = hwe.f(vtaVar2.m());
                o26Var.M(ta6VarF);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (vtaVar2.n()) {
                        d(o58Var, vtaVar, vtaVar2);
                        return;
                    } else {
                        if (i2 == -1) {
                            Rect bounds = region.getBounds();
                            o58Var.i(i2, new xta(vtaVar2, new ta6(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                o58Var.i(i2, new xta(vtaVar2, new ta6(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listJ = vta.j(4, vtaVar2);
                if (qtaVar.c) {
                    vta vtaVarL = vtaVar2.l();
                    while (true) {
                        if (vtaVarL == null) {
                            vtaVarL = null;
                            break;
                        }
                        q68 q68Var = vtaVarL.d.a;
                        if (q68Var.c(aua.w) || q68Var.c(aua.v)) {
                            break;
                        } else {
                            vtaVarL = vtaVarL.l();
                        }
                    }
                    if (vtaVarL == null) {
                        z = false;
                    } else {
                        we8 we8VarD = vtaVar2.d();
                        if (we8VarD == null) {
                            we8VarD = null;
                        } else {
                            if (!we8VarD.c1().B1) {
                                we8VarD = null;
                            }
                            if (we8VarD == null) {
                                we8VarD = null;
                            }
                        }
                        we8 we8VarD2 = vtaVarL.d();
                        if (we8VarD2 == null) {
                            we8VarD2 = null;
                        } else {
                            if (!we8VarD2.c1().B1) {
                                we8VarD2 = null;
                            }
                            if (we8VarD2 == null) {
                                we8VarD2 = null;
                            }
                        }
                        if (we8VarD == null || we8VarD2 == null) {
                            z = false;
                        } else {
                            fn9 fn9VarN = we8VarD2.N(we8VarD, false);
                            z = !fn9VarN.equals(fn9VarN.g(lq3.h(0L, jwe.f(we8VarD2.c))));
                        }
                    }
                    if (z) {
                        o26 o26Var4 = new o26(21, (byte) 0);
                        r14 r14VarF = vtaVar2.f();
                        if (r14VarF == null) {
                            v86 v86Var = (v86) lw6Var2.T1.d;
                            fn9VarC = j3f.e(v86Var).N(v86Var, false);
                        } else {
                            t08 t08Var = ((t08) r14VarF).a;
                            Object objG = qtaVar.a.g(pta.b);
                            fn9VarC = gwe.c(t08Var, (objG == null ? null : objG) != null, false);
                        }
                        o26Var4.M(hwe.f(fn9VarC));
                        int size2 = listJ.size() - 1;
                        while (-1 < size2) {
                            if (!((Boolean) function2.invoke(listJ.get(size2))).booleanValue()) {
                                c(new o26(21, (byte) 0), o26Var4, o58Var, vtaVar3, (vta) listJ.get(size2), function2);
                            }
                            size2--;
                            vtaVar3 = vtaVar;
                        }
                    } else {
                        size = listJ.size() - 1;
                        while (-1 < size) {
                            if (((Boolean) function2.invoke(listJ.get(size))).booleanValue()) {
                                e(o26Var, o26Var3, o58Var, vtaVar, (vta) listJ.get(size), function2);
                            }
                            size--;
                            o26Var3 = o26Var2;
                            function2 = function1;
                        }
                    }
                } else {
                    size = listJ.size() - 1;
                    while (-1 < size) {
                        if (((Boolean) function2.invoke(listJ.get(size))).booleanValue()) {
                            e(o26Var, o26Var3, o58Var, vtaVar, (vta) listJ.get(size), function2);
                        }
                        size--;
                        o26Var3 = o26Var2;
                        function2 = function1;
                    }
                }
                if (i(vtaVar2)) {
                    region2.op(ta6VarF.a, ta6VarF.b, ta6VarF.c, ta6VarF.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static void f(int i, byte[] bArr, int[] iArr) {
        int length = iArr.length * 2;
        int[] iArr2 = new int[length];
        int i2 = iArr[iArr.length - 1] >> 31;
        int length2 = iArr.length;
        int i3 = length;
        while (true) {
            length2--;
            if (length2 < 0) {
                break;
            }
            int i4 = iArr[length2];
            iArr2[i3 - 1] = (i2 << 16) | (i4 >>> 16);
            i3 -= 2;
            iArr2[i3] = i4;
            i2 = i4;
        }
        int i5 = 32 - i;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            int i9 = iArr2[i6];
            while (i7 < 16) {
                int i10 = i9 >>> i7;
                if ((i10 & 1) == i8) {
                    i7++;
                } else {
                    int i11 = (i10 | 1) << i5;
                    bArr[(i6 << 4) + i7] = (byte) (i11 >> i5);
                    i7 += i;
                    i8 = i11 >>> 31;
                }
            }
            i6++;
            i7 -= 16;
        }
    }

    public static final boolean g(vta vtaVar) {
        we8 we8VarD = vtaVar.d();
        q68 q68Var = vtaVar.d.a;
        return (we8VarD != null ? we8VarD.k1() : false) || q68Var.c(aua.q) || q68Var.c(aua.p);
    }

    public static boolean h(String str) {
        char cCharAt;
        if (str.length() == 0 || (('a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && cCharAt != '_'))) {
            return false;
        }
        String strB = sob.B(1, str);
        for (int i = 0; i < strB.length(); i++) {
            char cCharAt2 = strB.charAt(i);
            if (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && cCharAt2 != '_' && ('0' > cCharAt2 || cCharAt2 >= ':'))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[LOOP:0: B:9:0x001b->B:21:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b A[SYNTHETIC] */
    public static final boolean i(vta vtaVar) {
        if (!g(vtaVar)) {
            qta qtaVar = vtaVar.d;
            if (qtaVar.c) {
                return true;
            }
            q68 q68Var = qtaVar.a;
            Object[] objArr = q68Var.b;
            Object[] objArr2 = q68Var.c;
            long[] jArr = q68Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                if (((dua) obj).c) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
            }
        }
        return false;
    }
}
