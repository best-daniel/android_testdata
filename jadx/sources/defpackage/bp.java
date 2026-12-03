package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.c;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bp {
    public static final nf4 a = new nf4(0, h1.A1);
    public static final nf4 b = new nf4(0, h1.z1);

    /* JADX WARN: Code duplicated, block: B:102:0x0226  */
    /* JADX WARN: Code duplicated, block: B:103:0x022a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0250  */
    /* JADX WARN: Code duplicated, block: B:108:0x025a  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0176  */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x0198  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:95:0x01da  */
    /* JADX WARN: Code duplicated, block: B:99:0x0200  */
    public static final void a(a69 a69Var, ma5 ma5Var, b69 b69Var, z23 z23Var, Composer composer, int i, int i2) {
        int i3;
        ma5 ma5Var2;
        b69 b69Var2;
        boolean z;
        ma5 ma5Var3;
        sm9 sm9VarU;
        ma5 ma5Var4;
        View view;
        p24 p24Var;
        String str;
        vv6 vv6Var;
        c cVarH;
        y68 y68VarG;
        Object objS;
        j48 j48Var;
        Object obj;
        UUID uuid;
        boolean zBooleanValue;
        Object objS2;
        int i4;
        String str2;
        boolean z2;
        y59 y59Var;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        boolean zG;
        Object objS3;
        boolean z5;
        boolean z6;
        boolean zG2;
        Object objS4;
        boolean z7;
        boolean z8;
        Object obj2;
        boolean zI;
        Object obj3;
        boolean zI2;
        int i7;
        Object obj4;
        boolean zI3;
        Object obj5;
        f63 f63Var;
        int i8;
        int i9;
        a69 a69Var2 = a69Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1772091631);
        if ((i & 6) == 0) {
            i3 = (qc5Var.g(a69Var2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                ma5Var2 = ma5Var;
                i3 |= qc5Var.i(ma5Var2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                b69Var2 = b69Var;
                if (qc5Var.g(b69Var2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i3 |= i9;
            } else {
                b69Var2 = b69Var;
            }
            if ((i & 3072) == 0) {
                if (qc5Var.i(z23Var)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i3 |= i8;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var.V(i3 & 1, z)) {
                if (i10 != 0) {
                    ma5Var4 = null;
                } else {
                    ma5Var4 = ma5Var2;
                }
                view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
                p24Var = (p24) qc5Var.k(h63.h);
                str = (String) qc5Var.k(a);
                vv6Var = (vv6) qc5Var.k(h63.n);
                cVarH = cjf.h(qc5Var);
                y68VarG = j.g(z23Var, qc5Var);
                Object[] objArr = new Object[0];
                objS = qc5Var.S();
                j48Var = s43.a;
                obj = objS;
                if (objS == j48Var) {
                    h1 h1Var = h1.B1;
                    qc5Var.o0(h1Var);
                    obj = h1Var;
                }
                uuid = (UUID) qr7.k(objArr, (ma5) obj, qc5Var);
                zBooleanValue = ((Boolean) qc5Var.k(b)).booleanValue();
                objS2 = qc5Var.S();
                if (objS2 == j48Var) {
                    i4 = i3;
                    z2 = true;
                    str2 = str;
                    y59 y59Var2 = new y59(ma5Var4, b69Var2, str2, view, p24Var, a69Var2, uuid, zBooleanValue);
                    a69Var2 = a69Var2;
                    y59Var2.m(cVarH, new z23(new ap(y59Var2, y68VarG, true ? 1 : 0), true, -297523940));
                    qc5Var.o0(y59Var2);
                    objS2 = y59Var2;
                } else {
                    i4 = i3;
                    str2 = str;
                    z2 = true;
                }
                y59Var = (y59) objS2;
                boolean zI4 = qc5Var.i(y59Var);
                i5 = i4 & 112;
                if (i5 == 32) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                boolean z9 = zI4 | z3;
                i6 = i4 & 896;
                if (i6 == 256) {
                    z4 = z2;
                } else {
                    z4 = false;
                }
                zG = z9 | z4 | qc5Var.g(str2) | qc5Var.e(vv6Var.ordinal());
                objS3 = qc5Var.S();
                if (zG || objS3 == j48Var) {
                    objS3 = new uo(y59Var, ma5Var4, b69Var, str2, vv6Var, 0);
                    qc5Var.o0(objS3);
                }
                xze.c(y59Var, (Function1) objS3, qc5Var);
                boolean zI5 = qc5Var.i(y59Var);
                if (i5 == 32) {
                    z5 = z2;
                } else {
                    z5 = false;
                }
                boolean z10 = zI5 | z5;
                if (i6 == 256) {
                    z6 = z2;
                } else {
                    z6 = false;
                }
                zG2 = z10 | z6 | qc5Var.g(str2) | qc5Var.e(vv6Var.ordinal());
                objS4 = qc5Var.S();
                if (zG2 || objS4 == j48Var) {
                    objS4 = new vo(y59Var, ma5Var4, b69Var, str2, vv6Var);
                    qc5Var.o0(objS4);
                }
                xze.j((ma5) objS4, qc5Var);
                boolean zI6 = qc5Var.i(y59Var);
                if ((i4 & 14) == 4) {
                    z7 = z2;
                } else {
                    z7 = false;
                }
                z8 = zI6 | z7;
                Object objS5 = qc5Var.S();
                obj2 = objS5;
                if (z8 == 0 || objS5 == j48Var) {
                    ro roVar = new ro(2, y59Var, a69Var2);
                    qc5Var.o0(roVar);
                    obj2 = roVar;
                }
                xze.c(a69Var2, (Function1) obj2, qc5Var);
                zI = qc5Var.i(y59Var);
                Object objS6 = qc5Var.S();
                obj3 = objS6;
                if (zI || objS6 == j48Var) {
                    p1 p1Var = new p1(y59Var, null, 6);
                    qc5Var.o0(p1Var);
                    obj3 = p1Var;
                }
                xze.f((bb5) obj3, qc5Var, y59Var);
                zI2 = qc5Var.i(y59Var);
                Object objS7 = qc5Var.S();
                if (!zI2 || objS7 == j48Var) {
                    i7 = 0;
                    xo xoVar = new xo(y59Var, 0);
                    qc5Var.o0(xoVar);
                    obj4 = xoVar;
                } else {
                    i7 = 0;
                    obj4 = objS7;
                }
                Modifier modifierF = paf.f(r08.b, (Function1) obj4);
                zI3 = qc5Var.i(y59Var) | qc5Var.e(vv6Var.ordinal());
                Object objS8 = qc5Var.S();
                obj5 = objS8;
                if (zI3 || objS8 == j48Var) {
                    yo yoVar = new yo(i7, y59Var, vv6Var);
                    qc5Var.o0(yoVar);
                    obj5 = yoVar;
                }
                js7 js7Var = (js7) obj5;
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierF);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7Var);
                bjf.j(l43.e, qc5Var, gx8VarM);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF2);
                qc5Var.q(z2);
                ma5Var3 = ma5Var4;
            } else {
                qc5Var.Y();
                ma5Var3 = ma5Var2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new zo(a69Var2, ma5Var3, b69Var, z23Var, i, i2);
            }
        }
        i3 |= 48;
        ma5Var2 = ma5Var;
        if ((i & 384) == 0) {
            b69Var2 = b69Var;
            if (qc5Var.g(b69Var2)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i3 |= i9;
        } else {
            b69Var2 = b69Var;
        }
        if ((i & 3072) == 0) {
            if (qc5Var.i(z23Var)) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i3 |= i8;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (qc5Var.V(i3 & 1, z)) {
            if (i10 != 0) {
                ma5Var4 = null;
            } else {
                ma5Var4 = ma5Var2;
            }
            view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
            p24Var = (p24) qc5Var.k(h63.h);
            str = (String) qc5Var.k(a);
            vv6Var = (vv6) qc5Var.k(h63.n);
            cVarH = cjf.h(qc5Var);
            y68VarG = j.g(z23Var, qc5Var);
            Object[] objArr2 = new Object[0];
            objS = qc5Var.S();
            j48Var = s43.a;
            obj = objS;
            if (objS == j48Var) {
                h1 h1Var2 = h1.B1;
                qc5Var.o0(h1Var2);
                obj = h1Var2;
            }
            uuid = (UUID) qr7.k(objArr2, (ma5) obj, qc5Var);
            zBooleanValue = ((Boolean) qc5Var.k(b)).booleanValue();
            objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                i4 = i3;
                z2 = true;
                str2 = str;
                y59 y59Var3 = new y59(ma5Var4, b69Var2, str2, view, p24Var, a69Var2, uuid, zBooleanValue);
                a69Var2 = a69Var2;
                y59Var3.m(cVarH, new z23(new ap(y59Var3, y68VarG, true ? 1 : 0), true, -297523940));
                qc5Var.o0(y59Var3);
                objS2 = y59Var3;
            } else {
                i4 = i3;
                str2 = str;
                z2 = true;
            }
            y59Var = (y59) objS2;
            boolean zI7 = qc5Var.i(y59Var);
            i5 = i4 & 112;
            if (i5 == 32) {
                z3 = z2;
            } else {
                z3 = false;
            }
            boolean z11 = zI7 | z3;
            i6 = i4 & 896;
            if (i6 == 256) {
                z4 = z2;
            } else {
                z4 = false;
            }
            zG = z11 | z4 | qc5Var.g(str2) | qc5Var.e(vv6Var.ordinal());
            objS3 = qc5Var.S();
            if (zG) {
                objS3 = new uo(y59Var, ma5Var4, b69Var, str2, vv6Var, 0);
                qc5Var.o0(objS3);
            } else {
                objS3 = new uo(y59Var, ma5Var4, b69Var, str2, vv6Var, 0);
                qc5Var.o0(objS3);
            }
            xze.c(y59Var, (Function1) objS3, qc5Var);
            boolean zI8 = qc5Var.i(y59Var);
            if (i5 == 32) {
                z5 = z2;
            } else {
                z5 = false;
            }
            boolean z12 = zI8 | z5;
            if (i6 == 256) {
                z6 = z2;
            } else {
                z6 = false;
            }
            zG2 = z12 | z6 | qc5Var.g(str2) | qc5Var.e(vv6Var.ordinal());
            objS4 = qc5Var.S();
            if (zG2) {
                objS4 = new vo(y59Var, ma5Var4, b69Var, str2, vv6Var);
                qc5Var.o0(objS4);
            } else {
                objS4 = new vo(y59Var, ma5Var4, b69Var, str2, vv6Var);
                qc5Var.o0(objS4);
            }
            xze.j((ma5) objS4, qc5Var);
            boolean zI9 = qc5Var.i(y59Var);
            if ((i4 & 14) == 4) {
                z7 = z2;
            } else {
                z7 = false;
            }
            z8 = zI9 | z7;
            Object objS9 = qc5Var.S();
            obj2 = objS9;
            if (z8 == 0) {
                ro roVar2 = new ro(2, y59Var, a69Var2);
                qc5Var.o0(roVar2);
                obj2 = roVar2;
            } else {
                ro roVar3 = new ro(2, y59Var, a69Var2);
                qc5Var.o0(roVar3);
                obj2 = roVar3;
            }
            xze.c(a69Var2, (Function1) obj2, qc5Var);
            zI = qc5Var.i(y59Var);
            Object objS10 = qc5Var.S();
            obj3 = objS10;
            if (zI) {
                p1 p1Var2 = new p1(y59Var, null, 6);
                qc5Var.o0(p1Var2);
                obj3 = p1Var2;
            } else {
                p1 p1Var3 = new p1(y59Var, null, 6);
                qc5Var.o0(p1Var3);
                obj3 = p1Var3;
            }
            xze.f((bb5) obj3, qc5Var, y59Var);
            zI2 = qc5Var.i(y59Var);
            Object objS11 = qc5Var.S();
            if (zI2) {
                i7 = 0;
                xo xoVar2 = new xo(y59Var, 0);
                qc5Var.o0(xoVar2);
                obj4 = xoVar2;
            } else {
                i7 = 0;
                xo xoVar3 = new xo(y59Var, 0);
                qc5Var.o0(xoVar3);
                obj4 = xoVar3;
            }
            Modifier modifierF3 = paf.f(r08.b, (Function1) obj4);
            zI3 = qc5Var.i(y59Var) | qc5Var.e(vv6Var.ordinal());
            Object objS12 = qc5Var.S();
            obj5 = objS12;
            if (zI3) {
                yo yoVar2 = new yo(i7, y59Var, vv6Var);
                qc5Var.o0(yoVar2);
                obj5 = yoVar2;
            } else {
                yo yoVar3 = new yo(i7, y59Var, vv6Var);
                qc5Var.o0(yoVar3);
                obj5 = yoVar3;
            }
            js7 js7Var2 = (js7) obj5;
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF4 = gjf.f(qc5Var, modifierF3);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7Var2);
            bjf.j(l43.e, qc5Var, gx8VarM2);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF4);
            qc5Var.q(z2);
            ma5Var3 = ma5Var4;
        } else {
            qc5Var.Y();
            ma5Var3 = ma5Var2;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zo(a69Var2, ma5Var3, b69Var, z23Var, i, i2);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
