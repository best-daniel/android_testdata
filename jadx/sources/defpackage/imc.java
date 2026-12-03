package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class imc {
    public static volatile Handler c;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] b = new char[64];
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        g9c g9cVar = z80Var.d.c;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-181589429);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            r03 r03Var = (r03) z80Var.a.b.get("spacing");
            Double dH = r03Var != null ? r03Var.h() : null;
            float fDoubleValue = (float) (dH != null ? dH.doubleValue() : 0.0d);
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            ppb.a(z80Var.b, g9cVar, xse.k(1448908807, new v25(fDoubleValue, modifier.e(ipb.d(z80Var.b, z80Var.c, g9cVar, null, null, null, null, null, null, qc5Var, 0, 1016)), z80Var), qc5Var), qc5Var, 384);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fg(z80Var, i, 29);
        }
    }

    public static final void b(float f, int i, z23 z23Var, Composer composer, Modifier modifier) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-211547335);
        int i2 = (qc5Var.d(f) ? 4 : 2) | i | (qc5Var.g(modifier) ? 32 : 16);
        int i3 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 14) == 4;
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new rr2(i3, f);
                qc5Var.o0(objS);
            }
            js7 js7Var = (js7) objS;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifier);
            m43.r.getClass();
            f63 f63Var = l43.b;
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
            bjf.j(l43.d, qc5Var, modifierF);
            hh3.u(6, z23Var, qc5Var, true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new v25(f, modifier, z23Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [int] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    public static final void c(final qd9 qd9Var, final wg wgVar, Composer composer, final int i) {
        int i2;
        sm9 sm9VarU;
        bb5 bb5Var;
        int i3;
        Iterator it;
        ?? Substring;
        Object obj;
        String str = qd9Var.a;
        wgVar.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-765581625);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(qd9Var) : qc5Var.i(qd9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(wgVar) : qc5Var.i(wgVar) ? 32 : 16;
        }
        boolean z = false;
        final int i4 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            boolean zG = qc5Var.g(str);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                obj = objS;
                kp9 kp9Var = zd9.a;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = zd9.a.h(str).iterator();
                while (it2.hasNext()) {
                    ?? r14 = (String) it2.next();
                    int length = r14.length() - i4;
                    ?? r6 = z;
                    int i5 = r6 == true ? 1 : 0;
                    while (true) {
                        i3 = i4;
                        if (r6 > length) {
                            break;
                        }
                        boolean zC = zd9.c(r14.charAt(i5 == 0 ? r6 : length));
                        if (i5 == 0) {
                            if (zC) {
                                r6++;
                            } else {
                                i4 = i3;
                                i5 = i4;
                            }
                        } else {
                            if (!zC) {
                                break;
                            }
                            length--;
                            r6 = r6;
                        }
                        i4 = i3;
                    }
                    ?? string = r14.subSequence(r6, length + 1).toString();
                    if (string.length() == 0) {
                        zd9.e(arrayList2, arrayList);
                        zd9.d(arrayList3, arrayList);
                        zd9.f(arrayList4, arrayList);
                        i4 = i3;
                    } else {
                        if (zob.t(string, "#", z)) {
                            int length2 = string.length();
                            ?? r15 = z;
                            while (true) {
                                if (r15 >= length2) {
                                    Substring = string;
                                    break;
                                } else if (string.charAt(r15) != '#') {
                                    z = false;
                                    Substring = string.substring(0, r15);
                                    break;
                                } else {
                                    z = false;
                                    r15++;
                                }
                            }
                            String strB = sob.B(Substring.length(), string);
                            it = it2;
                            if (Substring.length() <= 6 && zob.t(strB, " ", z)) {
                                zd9.e(arrayList2, arrayList);
                                zd9.d(arrayList3, arrayList);
                                zd9.f(arrayList4, arrayList);
                                int length3 = strB.length() - 1;
                                int i6 = 0;
                                int i7 = 0;
                                while (i7 <= length3) {
                                    boolean zC2 = zd9.c(strB.charAt(i6 == 0 ? i7 : length3));
                                    if (i6 == 0) {
                                        if (zC2) {
                                            i7++;
                                        } else {
                                            i6 = i3;
                                        }
                                    } else if (!zC2) {
                                        break;
                                    } else {
                                        length3--;
                                    }
                                }
                                String string2 = strB.subSequence(i7, length3 + 1).toString();
                                arrayList.add(Substring.length() == i3 ? new xd9(string2) : new wd9(string2));
                            }
                            it2 = it;
                            z = false;
                            i4 = 1;
                        } else {
                            it = it2;
                        }
                        z = false;
                        if (zob.t(string, "- ", false)) {
                            zd9.e(arrayList2, arrayList);
                            zd9.f(arrayList4, arrayList);
                            arrayList3.add(sob.B(2, string));
                            it2 = it;
                        } else {
                            if (zob.t(string, ">", false)) {
                                zd9.e(arrayList2, arrayList);
                                zd9.d(arrayList3, arrayList);
                                String strB2 = sob.B(1, string);
                                if (zob.t(strB2, " ", false)) {
                                    strB2 = sob.B(1, strB2);
                                }
                                arrayList4.add(strB2);
                            } else {
                                zd9.d(arrayList3, arrayList);
                                zd9.f(arrayList4, arrayList);
                                arrayList2.add(string);
                            }
                            it2 = it;
                            z = false;
                        }
                        i4 = 1;
                    }
                }
                zd9.e(arrayList2, arrayList);
                zd9.d(arrayList3, arrayList);
                zd9.f(arrayList4, arrayList);
                qc5Var.o0(arrayList);
                obj = arrayList;
            }
            obj = objS;
            List list = (List) obj;
            if (list.isEmpty()) {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                }
                final int i8 = 0;
                bb5Var = new bb5() { // from class: rd9
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i9 = i8;
                        iic iicVar = iic.a;
                        int i10 = i;
                        wg wgVar2 = wgVar;
                        qd9 qd9Var2 = qd9Var;
                        Composer composer2 = (Composer) obj2;
                        ((Integer) obj3).getClass();
                        switch (i9) {
                            case 0:
                                imc.c(qd9Var2, wgVar2, composer2, bc3.h(i10 | 1));
                                break;
                            default:
                                imc.c(qd9Var2, wgVar2, composer2, bc3.h(i10 | 1));
                                break;
                        }
                        return iicVar;
                    }
                };
            } else {
                Modifier modifierD = m8b.d(r08.b, 1.0f);
                iw2 iw2VarA = hw2.a(new z30(14.0f, true, new oq3(14)), mm5.A1, qc5Var, 6);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF = gjf.f(qc5Var, modifierD);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, iw2VarA);
                bjf.j(l43.e, qc5Var, gx8VarM);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF);
                qc5Var.e0(-955136824);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    d((yd9) it3.next(), wgVar, qc5Var, (i2 & 112) | 64);
                }
                qc5Var.q(false);
                i4 = 1;
                qc5Var.q(true);
            }
            sm9VarU.d = bb5Var;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            bb5Var = new bb5() { // from class: rd9
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    int i9 = i4;
                    iic iicVar = iic.a;
                    int i10 = i;
                    wg wgVar2 = wgVar;
                    qd9 qd9Var2 = qd9Var;
                    Composer composer2 = (Composer) obj2;
                    ((Integer) obj3).getClass();
                    switch (i9) {
                        case 0:
                            imc.c(qd9Var2, wgVar2, composer2, bc3.h(i10 | 1));
                            break;
                        default:
                            imc.c(qd9Var2, wgVar2, composer2, bc3.h(i10 | 1));
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    public static final void d(yd9 yd9Var, wg wgVar, Composer composer, int i) {
        wg wgVar2;
        ?? r14;
        boolean z;
        ?? r15;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-853898361);
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? qc5Var.g(yd9Var) : qc5Var.i(yd9Var) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(wgVar) : qc5Var.i(wgVar) ? 32 : 16;
        }
        int i3 = i2;
        boolean z2 = true;
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            int i4 = 14;
            if (yd9Var instanceof xd9) {
                qc5Var.e0(-257565886);
                kp9 kp9Var = zd9.a;
                su suVarB = zd9.b(((xd9) yd9Var).a);
                i6c i6cVarH = yv0.H(wgVar, "typeTitle", 0L, 0.0d, qc5Var, 56 | ((i3 >> 3) & 14), 14);
                z = false;
                yue.a(suVarB, null, i6cVarH, null, 0, false, 0, 0, null, qc5Var, 0, 0, 2042);
                qc5Var.q(false);
            } else if (yd9Var instanceof wd9) {
                qc5Var.e0(-257561088);
                kp9 kp9Var2 = zd9.a;
                su suVarB2 = zd9.b(((wd9) yd9Var).a);
                int i5 = 440 | ((i3 >> 3) & 14);
                z = false;
                i6c i6cVarG = yv0.G(wgVar, 20.0d, 500.0d, yv0.z(), 0.0d, 0, qc5Var, i5, 24);
                qc5Var = qc5Var;
                yue.a(suVarB2, null, i6cVarG, null, 0, false, 0, 0, null, qc5Var, 0, 0, 2042);
                qc5Var.q(false);
            } else {
                int i6 = 0;
                if (yd9Var instanceof vd9) {
                    qc5Var.e0(-257554348);
                    kp9 kp9Var3 = zd9.a;
                    su suVarB3 = zd9.b(((vd9) yd9Var).a);
                    i6c i6cVarH2 = yv0.H(wgVar, "typeBody", 0L, 3.0d, qc5Var, 3128 | ((i3 >> 3) & 14), 10);
                    z = false;
                    yue.a(suVarB3, null, i6cVarH2, null, 0, false, 0, 0, null, qc5Var, 0, 0, 2042);
                    qc5Var.q(false);
                } else if (yd9Var instanceof ud9) {
                    qc5Var.e0(-257548468);
                    float f = 8.0f;
                    iw2 iw2VarA = hw2.a(new z30(8.0f, true, new oq3(i4)), mm5.A1, qc5Var, 6);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    r08 r08Var = r08.b;
                    Modifier modifierF = gjf.f(qc5Var, r08Var);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, iw2VarA);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF);
                    qc5Var.e0(-2044329506);
                    for (String str : ((ud9) yd9Var).a) {
                        z1a z1aVarA = y1a.a(new z30(9.0f, z2, new oq3(i4)), mm5.Z, qc5Var, 54);
                        int iHashCode2 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM2 = qc5Var.m();
                        Modifier modifierF2 = gjf.f(qc5Var, r08Var);
                        m43.r.getClass();
                        f63 f63Var2 = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var2);
                        } else {
                            qc5Var.r0();
                        }
                        bjf.j(l43.f, qc5Var, z1aVarA);
                        bjf.j(l43.e, qc5Var, gx8VarM2);
                        bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                        bjf.i(qc5Var, l43.h);
                        bjf.j(l43.d, qc5Var, modifierF2);
                        r08 r08Var2 = r08Var;
                        Modifier modifierL = m8b.l(xbf.l(r08Var2, 0.0f, f, 0.0f, 0.0f, 13), 5.0f);
                        y68 y68Var = azc.a;
                        my0.a(dmd.b(modifierL, azc.b(qv2.c(0.35f, qv2.b), qv2.c(0.55f, qv2.e)), jn5.b.a()), qc5Var, i6);
                        kp9 kp9Var4 = zd9.a;
                        boolean z3 = z2;
                        yue.a(zd9.b(str), null, yv0.H(wgVar, "typeBody", 0L, 3.0d, qc5Var, 3128 | ((i3 >> 3) & i4), 10), null, 0, false, 0, 0, null, qc5Var, 0, 0, 2042);
                        qc5Var.q(z3);
                        i6 = i6;
                        z2 = z3;
                        r08Var = r08Var2;
                        f = f;
                        i4 = i4;
                        i3 = i3;
                    }
                    ?? r16 = i6;
                    hh3.x(qc5Var, r16, z2, r16);
                    r15 = r16;
                    wgVar2 = wgVar;
                    r14 = r15;
                } else {
                    r14 = 0;
                    if (!(yd9Var instanceof td9)) {
                        throw ih1.n(qc5Var, -257566847, false);
                    }
                    qc5Var.e0(-257527452);
                    kp9 kp9Var5 = zd9.a;
                    su suVarB4 = zd9.b(((td9) yd9Var).a);
                    y68 y68Var2 = azc.a;
                    i6c i6cVarG2 = yv0.G(wgVar, 10.0d, 0.0d, azc.b(tcf.d(4287795858L), tcf.d(4287731619L)), 1.5d, 0, qc5Var, 24632 | ((i3 >> 3) & 14), 18);
                    qc5Var = qc5Var;
                    wgVar2 = wgVar;
                    yue.a(suVarB4, null, i6cVarG2, null, 0, false, 0, 0, null, qc5Var, 0, 0, 2042);
                    qc5Var.q(false);
                }
            }
            r15 = z;
            wgVar2 = wgVar;
            r14 = r15;
        } else {
            wgVar2 = wgVar;
            r14 = 0;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(yd9Var, wgVar2, i, r14);
        }
    }

    public static void e() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        oq3.n("You must call this method on the main thread");
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int j(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb.append("[");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append("] ");
        sb.append(config);
        throw new IllegalStateException(sb.toString());
    }

    public static int k(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = dmc.a[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                return i != 4 ? 4 : 8;
            }
        }
        return i2;
    }

    public static ArrayList l(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Handler m() {
        if (c == null) {
            synchronized (imc.class) {
                try {
                    if (c == null) {
                        c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static int n(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static int o(int i, Object obj) {
        return n(obj == null ? 0 : obj.hashCode(), i);
    }

    public static boolean p(int i, int i2) {
        if (i > 0 || i == Integer.MIN_VALUE) {
            return i2 > 0 || i2 == Integer.MIN_VALUE;
        }
        return false;
    }

    public static void s(int i, int i2) {
        String strF;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strF = u21.f("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    oq3.n(px3.g(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
                    return;
                }
                strF = u21.f("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void t(int i, int i2, int i3) {
        String strU;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strU = u(i, i3, "start index");
            } else {
                strU = (i2 < 0 || i2 > i3) ? u(i2, i3, "end index") : u21.f("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strU);
        }
    }

    public static String u(int i, int i2, String str) {
        if (i < 0) {
            return u21.f("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return u21.f("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        oq3.n(px3.g(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }

    public abstract boolean g(g4 g4Var, c4 c4Var, c4 c4Var2);

    public abstract boolean h(g4 g4Var, Object obj, Object obj2);

    public abstract boolean i(g4 g4Var, f4 f4Var, f4 f4Var2);

    public abstract void q(f4 f4Var, f4 f4Var2);

    public abstract void r(f4 f4Var, Thread thread);
}
