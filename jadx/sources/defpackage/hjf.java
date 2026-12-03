package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Path;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hjf {
    public static final int[] a = {-1, -1, 0, -1, -1, -1, -1, -2};
    public static final int[] b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    /* JADX WARN: Code duplicated, block: B:116:0x036a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0394  */
    /* JADX WARN: Code duplicated, block: B:125:0x03af  */
    /* JADX WARN: Code duplicated, block: B:126:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:130:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:133:0x03da  */
    /* JADX WARN: Code duplicated, block: B:134:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:137:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f5  */
    public static final void a(final String str, final Function1 function1, final Function1 function2, final ma5 ma5Var, final h53 h53Var, final boolean z, final Function1 function3, final String str2, final boolean z2, final long j, final long j2, final d55 d55Var, Modifier modifier, Composer composer, final int i) {
        final Modifier modifier2;
        qc5 qc5Var;
        Object obj;
        boolean z3;
        Object obj2;
        Object vs0Var;
        int i2;
        boolean[] zArr;
        y68 y68Var;
        t3c t3cVar;
        r08 r08Var;
        float f;
        qc5 qc5Var2;
        j48 j48Var;
        boolean zI;
        Object obj3;
        boolean zI2;
        int i3;
        Object obj4;
        int i4;
        int i5;
        Object obj5;
        int i6;
        int i7;
        Object obj6;
        ma5 ma5Var2 = ma5Var;
        str.getClass();
        function1.getClass();
        function2.getClass();
        ma5Var2.getClass();
        h53Var.getClass();
        function3.getClass();
        str2.getClass();
        d55Var.getClass();
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(-1155448247);
        int i8 = i | (qc5Var3.g(str) ? 4 : 2) | (qc5Var3.i(function1) ? 32 : 16) | (qc5Var3.i(function2) ? 256 : 128) | (qc5Var3.i(ma5Var2) ? 2048 : 1024) | (qc5Var3.i(h53Var) ? 16384 : 8192) | (qc5Var3.h(z) ? 131072 : 65536) | (qc5Var3.i(function3) ? 1048576 : 524288) | (qc5Var3.g(str2) ? 8388608 : 4194304) | (qc5Var3.h(z2) ? 67108864 : 33554432) | (qc5Var3.f(j) ? 536870912 : 268435456);
        int i9 = (qc5Var3.f(j2) ? 4 : 2) | 432;
        if (qc5Var3.V(i8 & 1, ((306783379 & i8) == 306783378 && (i9 & 147) == 146) ? false : true)) {
            v45 v45Var = (v45) qc5Var3.k(h63.i);
            Object objS = qc5Var3.S();
            j48 j48Var2 = s43.a;
            if (objS == j48Var2) {
                obj = objS;
                y68 y68VarF = j.f(Boolean.FALSE);
                qc5Var3.o0(y68VarF);
                obj = y68VarF;
            }
            obj = objS;
            y68 y68Var2 = (y68) obj;
            Object objS2 = qc5Var3.S();
            if (objS2 == j48Var2) {
                z3 = false;
                y68 y68VarE = j.e(new t3c(str, 0L, 6), pt2.g);
                qc5Var3.o0(y68VarE);
                obj2 = y68VarE;
            } else {
                z3 = false;
                obj2 = objS2;
            }
            y68 y68Var3 = (y68) obj2;
            Object objS3 = qc5Var3.S();
            Object obj7 = objS3;
            if (objS3 == j48Var2) {
                boolean[] zArr2 = new boolean[1];
                zArr2[z3 ? 1 : 0] = z3;
                qc5Var3.o0(zArr2);
                obj7 = zArr2;
            }
            boolean[] zArr3 = (boolean[]) obj7;
            Object objS4 = qc5Var3.S();
            Object obj8 = objS4;
            if (objS4 == j48Var2) {
                boolean[] zArr4 = new boolean[1];
                zArr4[z3 ? 1 : 0] = z3;
                qc5Var3.o0(zArr4);
                obj8 = zArr4;
            }
            boolean[] zArr5 = (boolean[]) obj8;
            t3c t3cVarB = t3c.b((t3c) y68Var3.getValue(), str);
            boolean z4 = (((qc5Var3.i(zArr3) ? 1 : 0) | (qc5Var3.g(t3cVarB) ? 1 : 0)) | (qc5Var3.i(zArr5) ? 1 : 0) ? 1 : 0) | ((i8 & 7168) == 2048 ? true : z3 ? 1 : 0);
            Object objS5 = qc5Var3.S();
            if (z4 != 0 || objS5 == j48Var2) {
                i2 = i8;
                zArr = zArr5;
                y68Var = y68Var3;
                vs0Var = new vs0(zArr3, t3cVarB, zArr, ma5Var2, y68Var, 4);
                t3cVar = t3cVarB;
                zArr3 = zArr3;
                ma5Var2 = ma5Var2;
                qc5Var3.o0(vs0Var);
            } else {
                i2 = i8;
                vs0Var = objS5;
                zArr = zArr5;
                t3cVar = t3cVarB;
                y68Var = y68Var3;
            }
            xze.j((ma5) vs0Var, qc5Var3);
            y68 y68VarG = j.g(str, qc5Var3);
            y68 y68VarG2 = j.g(function1, qc5Var3);
            y68 y68VarG3 = j.g(ma5Var2, qc5Var3);
            Object objS6 = qc5Var3.S();
            Object obj9 = objS6;
            if (objS6 == j48Var2) {
                cw9 cw9Var = new cw9();
                cw9Var.a = bw9.a;
                qc5Var3.o0(cw9Var);
                obj9 = cw9Var;
            }
            cw9 cw9Var2 = (cw9) obj9;
            Object objS7 = qc5Var3.S();
            if (objS7 == j48Var2) {
                objS7 = new sr(y68VarG, y68Var2, y68Var, y68VarG2, 11);
                qc5Var3.o0(objS7);
            }
            Function1 function4 = (Function1) objS7;
            boolean zI3 = qc5Var3.i(h53Var);
            Object objS8 = qc5Var3.S();
            Object obj10 = objS8;
            if (zI3 || objS8 == j48Var2) {
                ey1 ey1Var = new ey1(26, h53Var, function4);
                qc5Var3.o0(ey1Var);
                obj10 = ey1Var;
            }
            xze.c(h53Var, (Function1) obj10, qc5Var3);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z5 = ((i2 & 458752) == 131072 ? true : z3 ? 1 : 0) | (qc5Var3.i(v45Var) ? 1 : 0);
            Object objS9 = qc5Var3.S();
            if (z5 != 0 || objS9 == j48Var2) {
                objS9 = new xp2(z, v45Var, y68Var2, d55Var, null);
                qc5Var3.o0(objS9);
            }
            int i10 = i2 >> 15;
            xze.f((bb5) objS9, qc5Var3, boolValueOf);
            int i11 = i2 >> 21;
            boolean z6 = z3 ? 1 : 0;
            int i12 = i2;
            i6c i6cVarG = e72.G(16.0d, null, j, 20.0d, qc5Var3, (i11 & 896) | 3078, 2);
            qc5 qc5Var4 = qc5Var3;
            r08 r08Var2 = r08.b;
            Modifier modifierG = m8b.g(m8b.d(r08Var2, 1.0f), 20.0f, 120.0f);
            js7 js7VarC = my0.c(mm5.a, z6);
            int iHashCode = Long.hashCode(qc5Var4.T);
            gx8 gx8VarM = qc5Var4.m();
            Modifier modifierF = gjf.f(qc5Var4, modifierG);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var4.i0();
            if (qc5Var4.S) {
                qc5Var4.l(f63Var);
            } else {
                qc5Var4.r0();
            }
            bjf.j(l43.f, qc5Var4, js7VarC);
            bjf.j(l43.e, qc5Var4, gx8VarM);
            bjf.j(l43.g, qc5Var4, Integer.valueOf(iHashCode));
            bjf.i(qc5Var4, l43.h);
            bjf.j(l43.d, qc5Var4, modifierF);
            if (str.length() == 0) {
                qc5Var4.e0(-887056606);
                r08Var = r08Var2;
                f = 1.0f;
                c5c.d(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(16.0d, null, j2, 20.0d, qc5Var4, ((i9 << 6) & 896) | 3078, 2), qc5Var4, i11 & 14, 24576, 114686);
                qc5 qc5Var5 = qc5Var4;
                qc5Var5.q(false);
                qc5Var2 = qc5Var5;
            } else {
                r08Var = r08Var2;
                f = 1.0f;
                qc5Var4.e0(-886722829);
                qc5Var4.q(false);
                qc5Var2 = qc5Var4;
            }
            rgb rgbVar = new rgb(j);
            dt6 dt6Var = new dt6(3, null, 0, 1, null, 118);
            Modifier modifierB = a2f.b(m8b.d(r08Var, f), d55Var);
            boolean zI4 = qc5Var2.i(cw9Var2);
            r08 r08Var3 = r08Var;
            Object objS10 = qc5Var2.S();
            if (zI4) {
                j48Var = j48Var2;
            } else {
                j48Var = j48Var2;
                if (objS10 == j48Var) {
                }
                obj = objS10;
                Modifier modifierA = wtb.a(modifierB, cw9Var2, (PointerInputEventHandler) obj);
                zI = qc5Var2.i(cw9Var2);
                Object objS11 = qc5Var2.S();
                obj3 = objS11;
                if (zI || objS11 == j48Var) {
                    pr0 pr0Var = new pr0(5, cw9Var2, y68Var);
                    qc5Var2.o0(pr0Var);
                    obj3 = pr0Var;
                }
                Modifier modifierE = modifierA.e(new kgb((Function1) obj3));
                zI2 = qc5Var2.i(cw9Var2) | qc5Var2.g(y68VarG3);
                Object objS12 = qc5Var2.S();
                if (!zI2 || objS12 == j48Var) {
                    i3 = 0;
                    j53 j53Var = new j53(i3, cw9Var2, function4, y68VarG3);
                    qc5Var2.o0(j53Var);
                    obj4 = j53Var;
                } else {
                    i3 = 0;
                    obj4 = objS12;
                }
                Modifier modifierF2 = p6f.f(modifierE, (Function1) obj4);
                boolean zI5 = qc5Var2.i(cw9Var2);
                if ((i12 & 3670016) == 1048576) {
                    i4 = 1;
                } else {
                    i4 = i3;
                }
                i5 = (zI5 ? 1 : 0) | i4;
                Object objS13 = qc5Var2.S();
                obj5 = objS13;
                if (i5 == 0 || objS13 == j48Var) {
                    dz dzVar = new dz(22, cw9Var2, function3, y68Var2);
                    qc5Var2.o0(dzVar);
                    obj5 = dzVar;
                }
                Modifier modifierF3 = n1f.f(modifierF2, (Function1) obj5);
                int i13 = (qc5Var2.i(zArr3) ? 1 : 0) | (qc5Var2.i(cw9Var2) ? 1 : 0);
                if ((i12 & 112) == 32) {
                    i6 = 1;
                } else {
                    i6 = i3;
                }
                int i14 = i13 | i6 | (qc5Var2.i(zArr) ? 1 : 0);
                if ((i12 & 896) == 256) {
                    i3 = 1;
                }
                i7 = (i14 == true ? 1 : 0) | i3;
                Object objS14 = qc5Var2.S();
                obj6 = objS14;
                if (i7 == 0 || objS14 == j48Var) {
                    oy0 oy0Var = new oy0(zArr3, cw9Var2, function1, zArr, function2, y68Var, 2);
                    qc5Var2.o0(oy0Var);
                    obj6 = oy0Var;
                }
                qc5 qc5Var6 = qc5Var2;
                vq0.a(t3cVar, (Function1) obj6, modifierF3, z2, i6cVarG, dt6Var, null, false, 6, 0, null, null, rgbVar, null, qc5Var6, (i10 & 7168) | 806879232, 0, 48528);
                qc5 qc5Var7 = qc5Var6;
                qc5Var7.q(true);
                modifier2 = r08Var3;
                qc5Var = qc5Var7;
            }
            obj = objS10;
            om omVar = new om(cw9Var2, 2);
            qc5Var2.o0(omVar);
            Object obj11 = omVar;
            obj11 = objS10;
            Modifier modifierA2 = wtb.a(modifierB, cw9Var2, (PointerInputEventHandler) obj11);
            zI = qc5Var2.i(cw9Var2);
            Object objS15 = qc5Var2.S();
            obj3 = objS15;
            if (zI) {
                pr0 pr0Var2 = new pr0(5, cw9Var2, y68Var);
                qc5Var2.o0(pr0Var2);
                obj3 = pr0Var2;
            } else {
                pr0 pr0Var3 = new pr0(5, cw9Var2, y68Var);
                qc5Var2.o0(pr0Var3);
                obj3 = pr0Var3;
            }
            Modifier modifierE2 = modifierA2.e(new kgb((Function1) obj3));
            zI2 = qc5Var2.i(cw9Var2) | qc5Var2.g(y68VarG3);
            Object objS16 = qc5Var2.S();
            if (zI2) {
                i3 = 0;
                j53 j53Var2 = new j53(i3, cw9Var2, function4, y68VarG3);
                qc5Var2.o0(j53Var2);
                obj4 = j53Var2;
            } else {
                i3 = 0;
                j53 j53Var3 = new j53(i3, cw9Var2, function4, y68VarG3);
                qc5Var2.o0(j53Var3);
                obj4 = j53Var3;
            }
            Modifier modifierF4 = p6f.f(modifierE2, (Function1) obj4);
            boolean zI6 = qc5Var2.i(cw9Var2);
            if ((i12 & 3670016) == 1048576) {
                i4 = 1;
            } else {
                i4 = i3;
            }
            i5 = (zI6 ? 1 : 0) | i4;
            Object objS17 = qc5Var2.S();
            obj5 = objS17;
            if (i5 == 0) {
                dz dzVar2 = new dz(22, cw9Var2, function3, y68Var2);
                qc5Var2.o0(dzVar2);
                obj5 = dzVar2;
            } else {
                dz dzVar3 = new dz(22, cw9Var2, function3, y68Var2);
                qc5Var2.o0(dzVar3);
                obj5 = dzVar3;
            }
            Modifier modifierF5 = n1f.f(modifierF4, (Function1) obj5);
            int i15 = (qc5Var2.i(zArr3) ? 1 : 0) | (qc5Var2.i(cw9Var2) ? 1 : 0);
            if ((i12 & 112) == 32) {
                i6 = 1;
            } else {
                i6 = i3;
            }
            int i16 = i15 | i6 | (qc5Var2.i(zArr) ? 1 : 0);
            if ((i12 & 896) == 256) {
                i3 = 1;
            }
            i7 = (i16 == true ? 1 : 0) | i3;
            Object objS18 = qc5Var2.S();
            obj6 = objS18;
            if (i7 == 0) {
                oy0 oy0Var2 = new oy0(zArr3, cw9Var2, function1, zArr, function2, y68Var, 2);
                qc5Var2.o0(oy0Var2);
                obj6 = oy0Var2;
            } else {
                oy0 oy0Var3 = new oy0(zArr3, cw9Var2, function1, zArr, function2, y68Var, 2);
                qc5Var2.o0(oy0Var3);
                obj6 = oy0Var3;
            }
            qc5 qc5Var8 = qc5Var2;
            vq0.a(t3cVar, (Function1) obj6, modifierF5, z2, i6cVarG, dt6Var, null, false, 6, 0, null, null, rgbVar, null, qc5Var8, (i10 & 7168) | 806879232, 0, 48528);
            qc5 qc5Var9 = qc5Var8;
            qc5Var9.q(true);
            modifier2 = r08Var3;
            qc5Var = qc5Var9;
        } else {
            qc5Var3.Y();
            modifier2 = modifier;
            qc5Var = qc5Var3;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(str, function1, function2, ma5Var, h53Var, z, function3, str2, z2, j, j2, d55Var, modifier2, i) { // from class: i53
                public final /* synthetic */ Modifier A1;
                public final /* synthetic */ String X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ String a;
                public final /* synthetic */ Function1 b;
                public final /* synthetic */ Function1 c;
                public final /* synthetic */ ma5 d;
                public final /* synthetic */ h53 e;
                public final /* synthetic */ boolean f;
                public final /* synthetic */ Function1 g;
                public final /* synthetic */ long y1;
                public final /* synthetic */ d55 z1;

                @Override // defpackage.bb5
                public final Object invoke(Object obj12, Object obj13) {
                    ((Integer) obj13).getClass();
                    int iH = bc3.h(32769);
                    hjf.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, this.A1, (Composer) obj12, iH);
                    return iic.a;
                }
            };
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (mkf.d(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && mkf.r(iArr3, a))) {
            c(iArr3);
        }
    }

    public static void c(int[] iArr) {
        long j = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j4 = ((((long) iArr[2]) & 4294967295L) - 1) + j2;
        iArr[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + 1 + (j4 >> 32);
        iArr[3] = (int) j5;
        long j6 = j5 >> 32;
        if (j6 != 0) {
            long j7 = j6 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j7;
            long j8 = (j7 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j8;
            long j9 = (j8 >> 32) + (((long) iArr[6]) & 4294967295L);
            iArr[6] = (int) j9;
            j6 = j9 >> 32;
        }
        iArr[7] = (int) ((4294967295L & ((long) iArr[7])) + 1 + j6);
    }

    public static float d(int i, String[] strArr) {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static boolean e(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean f(byte b2) {
        return b2 > -65;
    }

    public static void g(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        mkf.w(iArr, iArr2, iArr4);
        h(iArr4, iArr3);
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[8]) & 4294967295L;
        long j2 = ((long) iArr[9]) & 4294967295L;
        long j3 = ((long) iArr[10]) & 4294967295L;
        long j4 = ((long) iArr[11]) & 4294967295L;
        long j5 = ((long) iArr[12]) & 4294967295L;
        long j6 = ((long) iArr[13]) & 4294967295L;
        long j7 = ((long) iArr[14]) & 4294967295L;
        long j8 = ((long) iArr[15]) & 4294967295L;
        long j9 = j3 + j4;
        long j10 = j6 + j7;
        long j11 = j10 + (j8 << 1);
        long j12 = j + j2 + j10;
        long j13 = j9 + j5 + j8 + j12;
        long j14 = (((long) iArr[0]) & 4294967295L) + j13 + j6 + j7 + j8;
        iArr2[0] = (int) j14;
        long j15 = (((((long) iArr[1]) & 4294967295L) + j13) - j) + j7 + j8 + (j14 >> 32);
        iArr2[1] = (int) j15;
        long j16 = ((((long) iArr[2]) & 4294967295L) - j12) + (j15 >> 32);
        iArr2[2] = (int) j16;
        long j17 = ((((((long) iArr[3]) & 4294967295L) + j13) - j2) - j3) + j6 + (j16 >> 32);
        iArr2[3] = (int) j17;
        long j18 = ((((((long) iArr[4]) & 4294967295L) + j13) - j9) - j) + j7 + (j17 >> 32);
        iArr2[4] = (int) j18;
        long jC = qq6.c(((long) iArr[5]) & 4294967295L, j11, j3, j18 >> 32);
        iArr2[5] = (int) jC;
        long j19 = (((long) iArr[6]) & 4294967295L) + j4 + j7 + j8 + (jC >> 32);
        iArr2[6] = (int) j19;
        long j20 = (((long) iArr[7]) & 4294967295L) + j13 + j11 + j5 + (j19 >> 32);
        iArr2[7] = (int) j20;
        i(iArr2, (int) (j20 >> 32));
    }

    public static void i(int[] iArr, int i) {
        long j;
        if (i != 0) {
            long j2 = ((long) i) & 4294967295L;
            long j3 = (((long) iArr[0]) & 4294967295L) + j2;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j5;
                j4 = j5 >> 32;
            }
            long j6 = ((((long) iArr[2]) & 4294967295L) - j2) + j4;
            iArr[2] = (int) j6;
            long j7 = (((long) iArr[3]) & 4294967295L) + j2 + (j6 >> 32);
            iArr[3] = (int) j7;
            long j8 = j7 >> 32;
            if (j8 != 0) {
                long j9 = j8 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j9;
                long j10 = (j9 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j10;
                long j11 = (j10 >> 32) + (((long) iArr[6]) & 4294967295L);
                iArr[6] = (int) j11;
                j8 = j11 >> 32;
            }
            long j12 = (4294967295L & ((long) iArr[7])) + j2 + j8;
            iArr[7] = (int) j12;
            j = j12 >> 32;
        } else {
            j = 0;
        }
        if (j != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && mkf.r(iArr, a))) {
            c(iArr);
        }
    }

    public static TimeInterpolator j(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            oq3.n("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!e(strValueOf, "cubic-bezier") && !e(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (e(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(d(0, strArrSplit), d(1, strArrSplit), d(2, strArrSplit), d(3, strArrSplit));
            }
            s16.j(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
            return null;
        }
        if (!e(strValueOf, "path")) {
            oq3.n("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        try {
            wof.d(wof.b(strSubstring), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e) {
            lb8.p("Error in parsing ".concat(strSubstring), e);
            return null;
        }
    }

    public static void k(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        mkf.D(iArr, iArr3);
        h(iArr3, iArr2);
    }

    public static void l(int i, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        mkf.D(iArr, iArr3);
        while (true) {
            h(iArr3, iArr2);
            i--;
            if (i <= 0) {
                return;
            } else {
                mkf.D(iArr2, iArr3);
            }
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (mkf.E(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j3;
                j2 = j3 >> 32;
            }
            long j4 = (((long) iArr3[2]) & 4294967295L) + 1 + j2;
            iArr3[2] = (int) j4;
            long j5 = ((((long) iArr3[3]) & 4294967295L) - 1) + (j4 >> 32);
            iArr3[3] = (int) j5;
            long j6 = j5 >> 32;
            if (j6 != 0) {
                long j7 = j6 + (((long) iArr3[4]) & 4294967295L);
                iArr3[4] = (int) j7;
                long j8 = (j7 >> 32) + (((long) iArr3[5]) & 4294967295L);
                iArr3[5] = (int) j8;
                long j9 = (j8 >> 32) + (((long) iArr3[6]) & 4294967295L);
                iArr3[6] = (int) j9;
                j6 = j9 >> 32;
            }
            iArr3[7] = (int) (((4294967295L & ((long) iArr3[7])) - 1) + j6);
        }
    }
}
