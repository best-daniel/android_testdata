package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class da6 {
    public static Context a;
    public static Boolean b;

    public static final void a(ma5 ma5Var, Composer composer, int i) {
        ma5 ma5Var2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1952181272);
        int i2 = 2;
        int i3 = (qc5Var.i(ma5Var) ? 4 : 2) | i;
        if (qc5Var.V(i3 & 1, (i3 & 3) != 2)) {
            Modifier modifierB = dmd.b(m8b.c, e(qc5Var), cjf.a);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierB);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            ma5Var2 = ma5Var;
            pxe.a(false, qg6.a.a(), ma5Var2, qc5Var, ((i3 << 6) & 896) | 6, 0);
            qc5Var.q(true);
        } else {
            ma5Var2 = ma5Var;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new eo(ma5Var2, i, i2);
        }
    }

    public static final void b(Window window, Composer composer, int i) {
        final Window window2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1469059757);
        int i2 = (qc5Var.i(window) ? 4 : 2) | i;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            final View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
            final boolean z = !azc.a();
            final long jE = e(qc5Var);
            boolean zI = qc5Var.i(window) | qc5Var.f(jE) | qc5Var.i(view) | qc5Var.h(z);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                window2 = window;
                ma5 ma5Var = new ma5() { // from class: u20
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        o0d o0dVar;
                        ColorDrawable colorDrawable = new ColorDrawable(tcf.n(jE));
                        Window window3 = window2;
                        window3.setBackgroundDrawable(colorDrawable);
                        z86 z86Var = new z86(view);
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 35) {
                            o0dVar = new q0d(window3, z86Var, 1);
                        } else {
                            o0dVar = i3 >= 30 ? new o0d(window3, z86Var, 1) : new o0d(window3, z86Var, 0);
                        }
                        boolean z2 = z;
                        o0dVar.j(z2);
                        o0dVar.i(z2);
                        return iic.a;
                    }
                };
                qc5Var.o0(ma5Var);
                objS = ma5Var;
            } else {
                window2 = window;
            }
            xze.j((ma5) objS, qc5Var);
        } else {
            window2 = window;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new eo(window2, i, 3);
        }
    }

    public static final long c(cy2 cy2Var) {
        c9c c9cVar;
        if (cy2Var == null || (c9cVar = (c9c) cy2Var.b.a.get("surfaceScreen")) == null) {
            return qv2.e;
        }
        y68 y68Var = azc.a;
        return lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
    }

    public static final x55 d(Context context) {
        return new x55(new xm(context), new ym(Build.VERSION.SDK_INT >= 31 ? x65.a.a(context) : 0));
    }

    public static final long e(Composer composer) {
        y68 y68VarB;
        mz3 mz3Var;
        qc5 qc5Var = (qc5) composer;
        rda rdaVar = (rda) qc5Var.k(pf6.d);
        clb clbVar = (rdaVar == null || (mz3Var = rdaVar.a) == null) ? null : mz3Var.j;
        if (clbVar == null) {
            qc5Var.e0(-1831666915);
            qc5Var.q(false);
            y68VarB = null;
        } else {
            qc5Var.e0(1603481956);
            y68VarB = m0f.b(clbVar, qc5Var, 0);
            qc5Var.q(false);
        }
        return c(y68VarB != null ? (cy2) y68VarB.getValue() : null);
    }

    public static final Double f(b bVar) {
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (dVar.c() || (dVar instanceof JsonNull)) {
                dVar = null;
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                Double dH = yob.h(dVar.a());
                if (dH != null && Math.abs(dH.doubleValue()) <= Double.MAX_VALUE) {
                    return dH;
                }
            }
        }
        return null;
    }

    public static final c g(b bVar) {
        if (bVar instanceof c) {
            return (c) bVar;
        }
        return null;
    }

    public static void h(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
    }

    public static final Integer i(c cVar, String str) {
        Double dF;
        b bVar = (b) cVar.get(str);
        if (bVar != null && (dF = f(bVar)) != null) {
            double dDoubleValue = dF.doubleValue();
            if (dDoubleValue != Math.floor(dDoubleValue) || Math.abs(dDoubleValue) >= 2.147483647E9d) {
                dF = null;
            }
            if (dF != null) {
                return Integer.valueOf((int) dF.doubleValue());
            }
        }
        return null;
    }

    public static final List j(b bVar, Function1 function1) {
        if (bVar != null) {
            a aVar = bVar instanceof a ? (a) bVar : null;
            if (aVar != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = aVar.a.iterator();
                while (it.hasNext()) {
                    Object objInvoke = function1.invoke(it.next());
                    if (objInvoke != null) {
                        arrayList.add(objInvoke);
                    }
                }
                return arrayList;
            }
        }
        return bn4.a;
    }

    public static final eg k(c cVar, String str) {
        ArrayList arrayList = new ArrayList(1);
        String strL = l(cVar, "url");
        if (strL != null) {
            if (strL.length() <= 0) {
                strL = null;
            }
            if (strL != null) {
                arrayList.add(new dg(strL));
            }
        }
        String strL2 = l(cVar, "ref");
        if (strL2 != null) {
            if (strL2.length() <= 0) {
                strL2 = null;
            }
            if (strL2 != null) {
                arrayList.add(new bg(strL2));
            }
        }
        String strL3 = l(cVar, "prompt");
        if (strL3 != null) {
            if (strL3.length() <= 0) {
                strL3 = null;
            }
            if (strL3 != null) {
                arrayList.add(new ag(new kd9(strL3, str, null)));
            }
        }
        String strL4 = l(cVar, "send");
        if (strL4 != null) {
            String str2 = strL4.length() > 0 ? strL4 : null;
            if (str2 != null) {
                arrayList.add(new cg(str2));
            }
        }
        return (eg) jv2.k0(arrayList);
    }

    public static final String l(c cVar, String str) {
        b bVar = (b) cVar.get(str);
        if (bVar != null) {
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar != null) {
                if (!dVar.c()) {
                    dVar = null;
                }
                if (dVar != null) {
                    InlineClassDescriptor inlineClassDescriptor = tn6.a;
                    if (!(dVar instanceof JsonNull)) {
                        return dVar.a();
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    public static final ArrayList m(b bVar) {
        String strA;
        a aVar = bVar instanceof a ? (a) bVar : null;
        if (aVar != null) {
            List<b> list = aVar.a;
            ArrayList arrayList = new ArrayList(list.size());
            for (b bVar2 : list) {
                bVar2.getClass();
                d dVar = bVar2 instanceof d ? (d) bVar2 : null;
                if (dVar == null) {
                    strA = null;
                } else {
                    if (!dVar.c()) {
                        dVar = null;
                    }
                    if (dVar != null) {
                        InlineClassDescriptor inlineClassDescriptor = tn6.a;
                        if (dVar instanceof JsonNull) {
                            strA = null;
                        } else {
                            strA = dVar.a();
                        }
                    } else {
                        strA = null;
                    }
                }
                if (strA != null) {
                    arrayList.add(strA);
                }
            }
            return arrayList;
        }
        return null;
    }
}
