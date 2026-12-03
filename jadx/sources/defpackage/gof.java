package defpackage;

import android.os.Build;
import android.os.Trace;
import android.view.Display;
import android.view.RoundedCorner;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gof {
    public static final ee a = new ee("NO_THREAD_ELEMENTS", 6);
    public static final dmb b = new dmb(9);
    public static final dmb c = new dmb(10);
    public static final dmb d = new dmb(11);

    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        int i3;
        int i4;
        f05 f05VarF;
        iz2 iz2Var = z80Var.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1504298731);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            LinkedHashMap linkedHashMap = iz2Var.b;
            dy2 dy2VarC = ((r03) jq7.e("active_color", linkedHashMap)).c();
            dy2VarC.getClass();
            double dB = hh3.b((r03) jq7.e("count", linkedHashMap));
            double dB2 = hh3.b((r03) jq7.e("dot_size", linkedHashMap));
            dy2 dy2VarC2 = ((r03) jq7.e("inactive_color", linkedHashMap)).c();
            dy2VarC2.getClass();
            pif pifVarE = ((r03) jq7.e("index", linkedHashMap)).e();
            pifVarE.getClass();
            double d2 = dB2;
            double dB3 = hh3.b((r03) jq7.e("spacing", linkedHashMap));
            nr4 nr4Var = z80Var.c;
            long j = ((qv2) qc5Var.k(lf5.a)).a;
            int iMax = Math.max(0, (int) dB);
            Double dB4 = pifVarE.b(nr4Var);
            int iDoubleValue = dB4 != null ? (int) dB4.doubleValue() : 0;
            long jA = lf5.a(dy2VarC.a, j);
            long jA2 = lf5.a(dy2VarC2.a, j);
            bu9 bu9Var = iz2Var.j;
            f05 f05VarH = null;
            if (bu9Var != null) {
                uk3 uk3Var = t18.a;
                i4 = 12;
                f05VarH = t18.h(bu9Var, nr4Var, null, null, 12);
            } else {
                i4 = 12;
            }
            f05 f05Var = f05VarH;
            double d3 = d2 / 2.0d;
            e3b e3bVarA = new qn5(d3, d3, d3, d3).a();
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            e3b e3bVar = e3bVarA;
            int i5 = iDoubleValue;
            i3 = i4;
            Modifier modifierE = modifier.e(ipb.d(z80Var.b, nr4Var, z80Var.d.c, null, null, null, null, null, null, qc5Var, 0, 1016));
            int i6 = 0;
            z1a z1aVarA = y1a.a(new z30((float) dB3, true, new oq3(14)), mm5.Z, qc5Var, 0);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierE);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, z1aVarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            qc5Var.e0(37404521);
            int i7 = 0;
            while (i7 < iMax) {
                int i8 = i5;
                long j2 = i7 == i8 ? jA : jA2;
                if (f05Var != null) {
                    f05VarF = f05Var;
                } else {
                    uk3 uk3Var2 = t18.a;
                    f05VarF = uhd.f();
                }
                ykb ykbVarG = c28.g(j2, f05VarF, "page_dot", qc5Var);
                double d4 = d2;
                Modifier modifierL = m8b.l(r08.b, (float) d4);
                e3b e3bVar2 = e3bVar;
                boolean zG = qc5Var.g(e3bVar2) | qc5Var.g(ykbVarG);
                Object objS = qc5Var.S();
                if (zG || objS == s43.a) {
                    objS = new iq8(i6, e3bVar2, ykbVarG);
                    qc5Var.o0(objS);
                }
                my0.a(xye.c(modifierL, (Function1) objS), qc5Var, 0);
                i7++;
                i5 = i8;
                d2 = d4;
                e3bVar = e3bVar2;
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            i3 = 12;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var, i, i3);
        }
    }

    public static o1a b(Display display, int i) {
        RoundedCorner roundedCorner;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        oq3.n(oe9.j(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new o1a(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static final void c(lh3 lh3Var, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof c7c)) {
            Object objFold = lh3Var.fold(null, c);
            objFold.getClass();
            Trace.endSection();
            return;
        }
        c7c c7cVar = (c7c) obj;
        mac[] macVarArr = c7cVar.c;
        int length = macVarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            macVarArr[length].getClass();
            Trace.endSection();
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object d(lh3 lh3Var) {
        Object objFold = lh3Var.fold(0, b);
        objFold.getClass();
        return objFold;
    }

    public static final Object e(lh3 lh3Var, Object obj) {
        if (obj == null) {
            obj = d(lh3Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return lh3Var.fold(new c7c(((Number) obj).intValue(), lh3Var), d);
        }
        Trace.beginSection(null);
        return iic.a;
    }

    public static yaa f(AbstractSafeParcelable abstractSafeParcelable) {
        return new yaa(abstractSafeParcelable.getClass().getSimpleName(), 29);
    }
}
