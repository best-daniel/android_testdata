package defpackage;

import android.view.Display;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c28 {
    public static final nf4 a = new nf4(0, new vn6(24));
    public static final xec b = new xec(kf5.d, kf5.e);
    public static final nf4 c = new nf4(0, new vn6(25));
    public static final bm1 d = new bm1(10);
    public static final bm1 e = new bm1(27);
    public static final nf4 f = new nf4(0, new vn6(26));
    public static final iu g = new iu(1.0f);
    public static final iu h = new iu(0.0f);

    public static final void a(final double d2, final mh8 mh8Var, final double d3, final double d4, final f05 f05Var, final f05 f05Var2, final f05 f05Var3, z23 z23Var, Composer composer, final int i) {
        final z23 z23Var2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-688635441);
        int i2 = i | (qc5Var.c(d2) ? 4 : 2) | (qc5Var.i(mh8Var) ? 32 : 16) | (qc5Var.c(d3) ? 256 : 128) | (qc5Var.c(d4) ? 2048 : 1024) | (qc5Var.g(f05Var) ? 16384 : 8192) | (qc5Var.g(f05Var2) ? 131072 : 65536) | (qc5Var.g(f05Var3) ? 1048576 : 524288);
        if (qc5Var.V(i2 & 1, (4793491 & i2) != 4793490)) {
            f05 f05Var4 = f05Var3 == null ? f05Var : f05Var3;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new pr7(f05Var4 == null);
                qc5Var.o0(objS);
            }
            pr7 pr7Var = (pr7) objS;
            boolean zI = qc5Var.i(pr7Var) | qc5Var.i(f05Var4);
            Object objS2 = qc5Var.S();
            jf3 jf3Var = null;
            if (zI || objS2 == j48Var) {
                objS2 = new ib3(pr7Var, f05Var4, jf3Var, 28);
                qc5Var.o0(objS2);
            }
            xze.f((bb5) objS2, qc5Var, iic.a);
            int i3 = i2 << 3;
            int i4 = (i3 & 3670016) | (i3 & 112) | 6 | (i3 & 896) | (i3 & 7168) | (i3 & 57344) | (i3 & 458752) | 16777216;
            yr yrVarS = s(f05Var, null, qc5Var, (i4 >> 15) & 14, 2);
            yr yrVarS2 = s(f05Var2 == null ? f05Var : f05Var2, null, qc5Var, 0, 2);
            yr yrVar = pr7Var.a;
            boolean zG = ((((i4 & 112) ^ 48) > 32 && qc5Var.c(d2)) || (i4 & 48) == 32) | qc5Var.g(yrVarS) | qc5Var.g(yrVarS2) | qc5Var.g(yrVar) | qc5Var.g(mh8Var) | ((((i4 & 57344) ^ 24576) > 16384 && qc5Var.c(d4)) || (i4 & 24576) == 16384) | ((((i4 & 7168) ^ 3072) > 2048 && qc5Var.c(d3)) || (i4 & 3072) == 2048);
            Object objS3 = qc5Var.S();
            if (zG || objS3 == j48Var) {
                objS3 = l(l(r08.b, new x18(d2, yrVarS, d4, yrVarS2, mh8Var)), new ro4(yrVar, d3, 1));
                qc5Var.o0(objS3);
            }
            Modifier modifier = (Modifier) objS3;
            boolean zI2 = qc5Var.i(pr7Var);
            Object objS4 = qc5Var.S();
            if (zI2 || objS4 == j48Var) {
                objS4 = new c08(pr7Var, 1);
                qc5Var.o0(objS4);
            }
            z23Var2 = z23Var;
            sd6.a((Function1) objS4, xse.k(-391647299, new kw1(z23Var2, modifier), qc5Var), qc5Var, 48);
        } else {
            z23Var2 = z23Var;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(d2, mh8Var, d3, d4, f05Var, f05Var2, f05Var3, z23Var2, i) { // from class: u18
                public final /* synthetic */ z23 X;
                public final /* synthetic */ double a;
                public final /* synthetic */ mh8 b;
                public final /* synthetic */ double c;
                public final /* synthetic */ double d;
                public final /* synthetic */ f05 e;
                public final /* synthetic */ f05 f;
                public final /* synthetic */ f05 g;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(12582913);
                    c28.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final void b(wo8 wo8Var, yr yrVar, f05 f05Var, f05 f05Var2, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(80827582);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(wo8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(yrVar) : qc5Var.i(yrVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(f05Var) : qc5Var.i(f05Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? qc5Var.g(f05Var2) : qc5Var.i(f05Var2) ? 2048 : 1024;
        }
        if (qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            the theVar = wo8Var.a;
            boolean zI = qc5Var.i(theVar);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zI || objS == j48Var) {
                objS = new c08(theVar, 3);
                qc5Var.o0(objS);
            }
            xze.c(theVar, (Function1) objS, qc5Var);
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = new gw9();
                qc5Var.o0(objS2);
            }
            gw9 gw9Var = (gw9) objS2;
            boolean z = wo8Var.b;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = qc5Var.h(z) | qc5Var.i(gw9Var) | qc5Var.i(theVar) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && qc5Var.i(yrVar))) | ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && qc5Var.i(f05Var2))) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && qc5Var.i(f05Var)));
            Object objS3 = qc5Var.S();
            if (zH || objS3 == j48Var) {
                ut1 ut1Var = new ut1(z, gw9Var, theVar, yrVar, f05Var2, f05Var, null);
                qc5Var.o0(ut1Var);
                objS3 = ut1Var;
            }
            xze.f((bb5) objS3, qc5Var, boolValueOf);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gr0(wo8Var, yrVar, f05Var, f05Var2, i, 10);
        }
    }

    public static final void c(ma5 ma5Var, z23 z23Var, Composer composer, int i) {
        int i2;
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1436875856);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(ma5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            jjf.a(c.a(v(ma5Var, qc5Var, i2 & 14)), z23Var, qc5Var, 56);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(ma5Var, z23Var, i, 24);
        }
    }

    public static final void d(boolean z, List list, ma5 ma5Var, Composer composer, int i) {
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-280414126);
        int i2 = (qc5Var.h(z) ? 4 : 2) | i | (qc5Var.g(list) ? 32 : 16) | (qc5Var.i(ma5Var) ? 256 : 128);
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            y68 y68VarG = j.g(list, qc5Var);
            y68 y68VarG2 = j.g(ma5Var, qc5Var);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zG = qc5Var.g(y68VarG) | ((i2 & 14) == 4) | qc5Var.g(y68VarG2);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                objS = new m71(z, y68VarG, y68VarG2, (jf3) null);
                qc5Var.o0(objS);
            }
            xze.f((bb5) objS, qc5Var, boolValueOf);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new f02(z, list, ma5Var, i, 4);
        }
    }

    public static final Modifier e(Modifier modifier, es esVar) {
        modifier.getClass();
        return modifier.e(new cs(esVar));
    }

    public static final Modifier f(Modifier modifier, es esVar, fs0 fs0Var, boolean z, boolean z2, boolean z3, boolean z4) {
        modifier.getClass();
        return modifier.e(new hs(esVar, fs0Var, z, z2, z3, z4));
    }

    public static final ykb g(long j, f05 f05Var, String str, Composer composer) {
        return as.c(new qv2(j), b, f05Var, null, str, composer, 24576, 40);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0125  */
    /* JADX WARN: Code duplicated, block: B:47:0x014a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x014a -> B:48:0x0153). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(defpackage.xh3 r21, defpackage.yr r22, float r23, defpackage.f05 r24, defpackage.kf3 r25) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c28.h(xh3, yr, float, f05, kf3):java.lang.Object");
    }

    public static final Modifier i(Modifier modifier, double d2, gu guVar, Composer composer, int i) {
        modifier.getClass();
        guVar.getClass();
        boolean zG = ((qc5) composer).g(guVar) | ((qc5) composer).c(d2);
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            objS = l(r08.b, new js(guVar, d2, 3));
            qc5Var.o0(objS);
        }
        return modifier.e((Modifier) objS);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    public static final long j(Composer composer) {
        float fFloatValue;
        qc5 qc5Var = (qc5) composer;
        View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
        boolean zG = qc5Var.g(view);
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            Display display = view.getDisplay();
            if (display != null) {
                float refreshRate = display.getRefreshRate();
                Float fValueOf = Float.valueOf(refreshRate);
                if (refreshRate <= 0.0f) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = 60.0f;
                }
            } else {
                fFloatValue = 60.0f;
            }
            objS = Long.valueOf(qr7.p(1.0E9d / ((double) fFloatValue)));
            qc5Var.o0(objS);
        }
        return ((Number) objS).longValue();
    }

    public static final long k() {
        return AnimationUtils.currentAnimationTimeMillis() * 1000000;
    }

    public static final Modifier l(Modifier modifier, Function1 function1) {
        modifier.getClass();
        function1.getClass();
        return modifier.e(new ms7(function1));
    }

    public static final long m(int i, int i2, p09 p09Var) {
        p09Var.getClass();
        int iY = i - ((p09Var.a - p09Var.Y()) / 2);
        return (((long) (i2 - ((p09Var.b - p09Var.U()) / 2))) & 4294967295L) | (((long) iY) << 32);
    }

    public static final void n(fw9 fw9Var, float f2) {
        fw9Var.getClass();
        fw9Var.b(f2);
        fw9Var.j(2);
    }

    public static final Modifier o(Modifier modifier, r28 r28Var, v18 v18Var, Composer composer) {
        boolean z = bpf.f(r28Var, composer, 48).b;
        qc5 qc5Var = (qc5) composer;
        boolean z2 = ((pc6) qc5Var.k(sd6.a)).d;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = new ex8();
            qc5Var.o0(objS);
        }
        ex8 ex8Var = (ex8) objS;
        Object[] objArr = {Boolean.valueOf(z2)};
        boolean zH = qc5Var.h(z2) | qc5Var.h(z);
        Object objS2 = qc5Var.S();
        char c2 = 1;
        if (zH || objS2 == j48Var) {
            objS2 = new zr6(ex8Var, z2, z, c2 == true ? 1 : 0);
            qc5Var.o0(objS2);
        }
        v3f.a(objArr, true, (ma5) objS2, qc5Var, 48, 0);
        Object[] objArr2 = {Boolean.valueOf(z)};
        boolean zH2 = qc5Var.h(z);
        Object objS3 = qc5Var.S();
        if (zH2 || objS3 == j48Var) {
            objS3 = new iy1(z, ex8Var, 8);
            qc5Var.o0(objS3);
        }
        v3f.a(objArr2, true, (ma5) objS3, qc5Var, 48, 0);
        w28 w28Var = (w28) r28Var.b.get("main");
        kbb kbbVarA = bpf.a((z || ((Long) ((tbb) ex8Var.b).getValue()) == null) ? false : true, qc5Var);
        boolean zG = qc5Var.g(v18Var) | qc5Var.g(w28Var) | qc5Var.g(kbbVarA) | qc5Var.h(z);
        Object objS4 = qc5Var.S();
        if (zG || objS4 == j48Var) {
            objS4 = l(r08.b, new xl1(v18Var, ex8Var, w28Var, kbbVarA, z, 3));
            qc5Var.o0(objS4);
        }
        return modifier.e((Modifier) objS4);
    }

    public static final Modifier p(Modifier modifier, o89 o89Var, boolean z, s79 s79Var) {
        modifier.getClass();
        o89Var.getClass();
        return modifier.e(new i89(o89Var, z, s79Var));
    }

    public static /* synthetic */ Modifier q(Modifier modifier, o89 o89Var, boolean z, s79 s79Var, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            s79Var = null;
        }
        return p(modifier, o89Var, z, s79Var);
    }

    public static final es r(Composer composer) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-1039026884);
        ls lsVar = (ls) qc5Var.k(pd6.a);
        if (lsVar == null) {
            qc5Var.q(false);
            return null;
        }
        boolean zG = qc5Var.g(lsVar);
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            objS = new es(lsVar);
            qc5Var.o0(objS);
        }
        es esVar = (es) objS;
        qc5Var.q(false);
        return esVar;
    }

    public static final yr s(f05 f05Var, f05 f05Var2, Composer composer, int i, int i2) {
        int i3 = 2;
        jf3 jf3Var = null;
        f05 f05Var3 = (i2 & 2) != 0 ? null : f05Var2;
        boolean z = f05Var == null;
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = yl3.a(z ? 1.0f : 0.0f);
            qc5Var.o0(objS);
        }
        yr yrVar = (yr) objS;
        Object objS2 = qc5Var.S();
        if (objS2 == j48Var) {
            objS2 = z ? null : f05Var;
            qc5Var.o0(objS2);
        }
        f05 f05Var4 = (f05) objS2;
        if (f05Var4 != null) {
            qc5Var.e0(827099053);
            boolean zI = qc5Var.i(yrVar) | qc5Var.i(f05Var4);
            Object objS3 = qc5Var.S();
            if (zI || objS3 == j48Var) {
                objS3 = new r82(yrVar, f05Var4, jf3Var, i3);
                qc5Var.o0(objS3);
            }
            xze.f((bb5) objS3, qc5Var, iic.a);
        } else {
            qc5Var.e0(-129677393);
        }
        qc5Var.q(false);
        wo8 wo8Var = (wo8) qc5Var.k(a);
        if (wo8Var == null || f05Var3 == null) {
            qc5Var.e0(-129465105);
            qc5Var.q(false);
            return yrVar;
        }
        qc5Var.e0(-129536219);
        int i4 = i << 6;
        b(wo8Var, yrVar, f05Var, f05Var3, qc5Var, (i4 & 896) | 64 | (i4 & 7168));
        qc5Var.q(false);
        return yrVar;
    }

    public static final ma5 t(gu guVar, Composer composer) {
        guVar.getClass();
        boolean zG = ((qc5) composer).g(guVar);
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            objS = new iz1(guVar, 8);
            qc5Var.o0(objS);
        }
        return (ma5) objS;
    }

    public static final gu u(f05 f05Var, f05 f05Var2, Composer composer, int i) {
        if ((i & 2) != 0) {
            f05Var2 = null;
        }
        return s(f05Var, f05Var2, composer, 0, 0).c;
    }

    public static final ma5 v(ma5 ma5Var, Composer composer, int i) {
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        ma5 dt1Var = (ma5) qc5Var.k(c);
        boolean zG = ((((i & 14) ^ 6) > 4 && qc5Var.g(ma5Var)) || (i & 6) == 4) | qc5Var.g(dt1Var);
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            if (ma5Var != d) {
                dt1Var = new dt1(ma5Var, dt1Var, 1);
            }
            qc5Var.o0(dt1Var);
            objS = dt1Var;
        }
        return (ma5) objS;
    }
}
