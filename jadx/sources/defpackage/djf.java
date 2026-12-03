package defpackage;

import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class djf {
    public static final void a(final mh8 mh8Var, final z23 z23Var, Composer composer, final int i) {
        final int i2;
        Double dValueOf;
        Modifier modifierE;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1277664294);
        int i3 = (qc5Var.i(mh8Var) ? 4 : 2) | i;
        final int i4 = 0;
        if (!qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            i2 = 1;
            qc5Var.Y();
        } else {
            if (mh8Var == null) {
                qc5Var.e0(-896687104);
                z23Var.invoke(qc5Var, 6);
                qc5Var.q(false);
                sm9 sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5(mh8Var, z23Var, i, i4) { // from class: wo9
                        public final /* synthetic */ int a;
                        public final /* synthetic */ mh8 b;
                        public final /* synthetic */ z23 c;

                        {
                            this.a = i4;
                        }

                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.a;
                            iic iicVar = iic.a;
                            z23 z23Var2 = this.c;
                            mh8 mh8Var2 = this.b;
                            Composer composer2 = (Composer) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    djf.a(mh8Var2, z23Var2, composer2, bc3.h(49));
                                    break;
                                default:
                                    djf.a(mh8Var2, z23Var2, composer2, bc3.h(49));
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    return;
                }
                return;
            }
            double d = mh8Var.a;
            qc5Var.e0(-896648664);
            qc5Var.q(false);
            p24 p24Var = (p24) qc5Var.k(h63.h);
            long jA = ((h17) ((izc) qc5Var.k(h63.u))).a();
            double dC = ((double) ((int) (jA >> 32))) / ((double) p24Var.c());
            WeakHashMap weakHashMap = s0d.x;
            rr rrVar = xlf.c(qc5Var).g;
            rr rrVar2 = xlf.c(qc5Var).b;
            double dMax = ((double) Math.max(rrVar.e().a, rrVar2.e().a)) / ((double) p24Var.c());
            double dMax2 = (dC - dMax) - (((double) Math.max(rrVar.e().c, rrVar2.e().c)) / ((double) p24Var.c()));
            double dC2 = ((double) ((int) (4294967295L & jA))) / ((double) p24Var.c());
            double d2 = 1.0d;
            if (dC2 > 0.0d && d > 0.0d) {
                double d3 = mh8Var.b;
                if (d3 > 0.0d && dMax2 < 600.0d) {
                    d2 = dC2 / d3;
                }
            }
            double d4 = d2;
            if (dMax2 >= 600.0d) {
                dValueOf = Double.valueOf(Math.min(412.0d, dMax2));
            } else {
                double d5 = d * d4;
                dValueOf = d5 < dMax2 ? Double.valueOf(d5) : null;
            }
            if (dValueOf == null) {
                modifierE = m8b.c;
            } else {
                modifierE = m8b.p(naf.i(r08.b, (float) (((dMax2 - dValueOf.doubleValue()) / 2.0d) + dMax), 0.0f, 2), (float) dValueOf.doubleValue()).e(m8b.b);
            }
            uz4 uz4Var = m8b.c;
            fs0 fs0Var = mm5.a;
            js7 js7VarC = my0.c(fs0Var, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, uz4Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, js7VarC);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            js7 js7VarC2 = my0.c(fs0Var, false);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierE);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC2);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF2);
            boolean zC = qc5Var.c(d4) | qc5Var.g(dValueOf) | qc5Var.c(dMax2);
            Object objS = qc5Var.S();
            if (zC || objS == s43.a) {
                objS = new la2(d4, dMax2, dValueOf);
                qc5Var.o0(objS);
            }
            sd6.a((Function1) objS, xse.k(-1362831276, new kf6(z23Var, 10), qc5Var), qc5Var, 48);
            i2 = 1;
            qc5Var.q(true);
            qc5Var.q(true);
        }
        sm9 sm9VarU2 = qc5Var.u();
        if (sm9VarU2 != null) {
            sm9VarU2.d = new bb5(mh8Var, z23Var, i, i2) { // from class: wo9
                public final /* synthetic */ int a;
                public final /* synthetic */ mh8 b;
                public final /* synthetic */ z23 c;

                {
                    this.a = i2;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.a;
                    iic iicVar = iic.a;
                    z23 z23Var2 = this.c;
                    mh8 mh8Var2 = this.b;
                    Composer composer2 = (Composer) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            djf.a(mh8Var2, z23Var2, composer2, bc3.h(49));
                            break;
                        default:
                            djf.a(mh8Var2, z23Var2, composer2, bc3.h(49));
                            break;
                    }
                    return iicVar;
                }
            };
        }
    }

    public static void b(Uri.Builder builder, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static LinkedHashMap c(String... strArr) {
        if (strArr.length % 2 != 0) {
            oq3.n("Odd number of key and Value");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < strArr.length; i += 2) {
            linkedHashMap.put(strArr[i], strArr[i + 1]);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [aq0, xl9] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [mc5] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List d(aab aabVar, Integer num, int i, Integer num2) {
        int iD;
        int iR;
        g68 g68Var;
        if (aabVar.w || aabVar.o() == 0) {
            return bn4.a;
        }
        ?? xl9Var = new xl9(aabVar);
        if (num2 != null) {
            iD = num2.intValue();
        } else {
            iD = aabVar.v;
            if (iD < 0) {
                iD = aabVar.D(aabVar.b, i);
            }
        }
        if (num == 0) {
            int iM = aabVar.i - aabVar.M(aabVar.b, aabVar.q(i));
            o58 o58Var = aabVar.s;
            num = Integer.valueOf(iM + ((o58Var == null || (g68Var = (g68) o58Var.b(i)) == null) ? 0 : g68Var.b));
        }
        int iQ = aabVar.q(i) * 5;
        int[] iArr = aabVar.b;
        if (iQ < iArr.length) {
            iR = aabVar.r(i);
        } else {
            int iD2 = iD >= 0 ? aabVar.D(iArr, iD) : iD;
            iR = aabVar.r(iD);
            int i2 = iD;
            iD = iD2;
            i = i2;
        }
        while (i >= 0) {
            xl9Var.R(iR, (aabVar.b[(aabVar.q(i) * 5) + 1] & 536870912) != 0 ? aabVar.s(i) : s43.a, aabVar.N(i), num);
            num = aabVar.b(i);
            if (iD >= 0) {
                int iD3 = aabVar.D(aabVar.b, iD);
                iR = aabVar.r(iD);
                int i3 = iD;
                iD = iD3;
                i = i3;
            } else {
                i = iD;
            }
        }
        return (ArrayList) xl9Var.a;
    }

    public static Uri e(Uri uri, String... strArr) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (String str : strArr) {
            builderBuildUpon.appendEncodedPath(str);
        }
        return builderBuildUpon.build();
    }

    public static final Integer f(w9b w9bVar, v53 v53Var, int i, int i2) {
        Integer numF;
        int[] iArr = w9bVar.b;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (w9bVar.j(i) && w9bVar.i(i) == 206 && rg6.d(w9bVar.p(iArr, i), a53.e)) {
                Object objH = w9bVar.h(i, 0);
                uc5 uc5Var = objH instanceof uc5 ? (uc5) objH : null;
                jq9 jq9Var = uc5Var != null ? uc5Var.a : null;
                oc5 oc5Var = jq9Var instanceof oc5 ? (oc5) jq9Var : null;
                if (oc5Var != null && oc5Var.a == v53Var) {
                    return Integer.valueOf(i);
                }
            }
            if (w9bVar.d(i) && (numF = f(w9bVar, v53Var, i + 1, i3)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i = i3;
        }
    }

    public static final uq g(lh3 lh3Var) {
        uq uqVar = (uq) lh3Var.get(ike.X);
        if (uqVar != null) {
            return uqVar;
        }
        oq3.j("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [aq0, xl9] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList h(w9b w9bVar, int i, Integer num) {
        ?? xl9Var = new xl9(w9bVar);
        i = w9bVar.q(i);
        mc5 mc5VarA = w9bVar.a(i);
        while (i >= 0) {
            xl9Var.R(w9bVar.i(i), w9bVar.k(i) ? w9bVar.p(w9bVar.b, i) : s43.a, w9bVar.a.l(i), num);
            if (i >= 0) {
                mc5 mc5Var = mc5VarA;
                mc5VarA = w9bVar.a(i);
                i = w9bVar.q(i);
                num = mc5Var;
            } else {
                num = mc5VarA;
            }
        }
        return (ArrayList) xl9Var.a;
    }
}
