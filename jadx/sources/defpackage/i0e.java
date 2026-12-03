package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.ExoPlayer;
import java.io.File;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0e {
    public static volatile z71 a;
    public static volatile z71 b;

    public static final void a(double d, r28 r28Var, Modifier modifier, ma5 ma5Var, Composer composer, int i) {
        int i2;
        r28 r28Var2;
        Modifier modifier2;
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1264127846);
        if ((i & 6) == 0) {
            i2 = (qc5Var.c(d) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 16;
        if ((i & 48) == 0) {
            r28Var2 = r28Var;
            i2 |= qc5Var.i(r28Var2) ? 32 : 16;
        } else {
            r28Var2 = r28Var;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= qc5Var.i(ma5Var) ? 2048 : 1024;
        }
        if (qc5Var.V(i4 & 1, (i4 & 1171) != 1170)) {
            ykb ykbVarB = as.b(pj1.c((float) d, 0.0f, 1.0f), uhd.h(200, 0, oh4.b, 2), "upload-progress", qc5Var, 3072, 20);
            long j = qv2.b;
            long jC = qv2.c(0.4f, j);
            r08 r08Var = r08.b;
            Modifier modifierB = dmd.b(m8b.l(r08Var, 40.0f), jC, q1a.a);
            jn5 jn5Var = jn5.b;
            wz1 wz1Var = new wz1(jC, j, r28Var2, null);
            boolean z = (i4 & 7168) == 2048;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new ts1(i3, ma5Var);
                qc5Var.o0(objS);
            }
            Modifier modifierB2 = mx1.B(modifierB, null, jn5Var, false, null, wz1Var, (ma5) objS, qc5Var, 12);
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = new sc2(17);
                qc5Var.o0(objS2);
            }
            Modifier modifierB3 = sta.b(modifierB2, false, (Function1) objS2);
            js7 js7VarC = my0.c(mm5.e, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierB3);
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
            uz4 uz4Var = m8b.c;
            boolean zG = qc5Var.g(ykbVarB);
            Object objS3 = qc5Var.S();
            if (zG || objS3 == j48Var) {
                objS3 = new cv0(ykbVarB, 13);
                qc5Var.o0(objS3);
            }
            u2f.a(uz4Var, (Function1) objS3, qc5Var, 6);
            w50.a.a("chat-icon-close", m8b.l(r08Var, 11.0f), new qv2(qv2.e), null, null, qc5Var, 197046, 24);
            qc5Var = qc5Var;
            qc5Var.q(true);
            modifier2 = r08Var;
        } else {
            qc5Var.Y();
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new mv0(d, r28Var, modifier2, ma5Var, i);
        }
    }

    public static final void b(uc2 uc2Var, a73 a73Var, yc0 yc0Var, ea0 ea0Var, y28 y28Var, Modifier modifier, ma5 ma5Var, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        double d;
        xy0 xy0Var;
        r08 r08Var;
        long j;
        yc0Var.getClass();
        ea0Var.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(194656730);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(uc2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(a73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(yc0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(ea0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(y28Var) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            i3 |= qc5Var.i(ma5Var) ? 1048576 : 524288;
        }
        if (qc5Var.V(i3 & 1, (599187 & i3) != 599186)) {
            Double dB = yc0Var.b(uc2Var);
            double dMax = Math.max(dB != null ? dB.doubleValue() : 1.3333333333333333d, 0.1d);
            double d2 = 240.0d;
            double d3 = 240.0d / dMax;
            if (d3 > 300.0d) {
                d2 = dMax * 300.0d;
                d = 300.0d;
            } else {
                d = d3;
            }
            double dMax2 = Math.max(d2, 120.0d);
            double dMax3 = Math.max(d, 120.0d);
            Double dValueOf = Double.valueOf(Math.rint(dMax2));
            Double dValueOf2 = Double.valueOf(Math.rint(dMax3));
            double dDoubleValue = dValueOf.doubleValue();
            double dDoubleValue2 = dValueOf2.doubleValue();
            e3b e3bVarA = new qn5(20.0d, 20.0d, 20.0d, 20.0d).a();
            uu1 uu1Var = (uu1) a73Var.invoke(uc2Var.a, Double.valueOf(Math.max(dDoubleValue, dDoubleValue2) * ((double) ((p24) qc5Var.k(h63.h)).c())));
            m0f.b(ea0Var.j, qc5Var, 0).getValue();
            s90 s90VarB = ea0Var.b(uc2Var);
            String strD = uc2Var.d();
            String strA = strD != null ? new i30("Video, ".concat(strD), "동영상, ".concat(strD), "動画、".concat(strD), "Video, ".concat(strD), "影片，".concat(strD)).a() : ou6.u0.a();
            q90 q90Var = q90.a;
            boolean zD = rg6.d(s90VarB, q90Var);
            p90 p90Var = p90.a;
            if (zD) {
                strA = strA.concat(ou6.w0.a());
            } else if (rg6.d(s90VarB, p90Var)) {
                strA = strA.concat(ou6.v0.a());
            }
            r08 r08Var2 = r08.b;
            Modifier modifierA = acf.a(m8b.m(r08Var2, (float) dDoubleValue, (float) dDoubleValue2), e3bVarA);
            y68 y68Var = azc.a;
            long j2 = qv2.b;
            long jC = qv2.c(0.04f, j2);
            long j3 = qv2.e;
            Modifier modifierB = dmd.b(modifierA, azc.b(jC, qv2.c(0.06f, j3)), cjf.a);
            qn5 qn5Var = new qn5(20.0d, 20.0d, 20.0d, 20.0d);
            boolean z = (i3 & 3670016) == 1048576;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new ts1(17, ma5Var);
                qc5Var.o0(objS);
            }
            ma5 ma5Var2 = (ma5) objS;
            int i4 = 0;
            Modifier modifierB2 = mx1.B(modifierB, null, qn5Var, false, null, null, ma5Var2, qc5Var, 28);
            boolean zG = qc5Var.g(strA);
            Object objS2 = qc5Var.S();
            if (zG || objS2 == j48Var) {
                objS2 = new ad2(strA, 7);
                qc5Var.o0(objS2);
            }
            Modifier modifierB3 = sta.b(modifierB2, false, (Function1) objS2);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierB3);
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
            llf.b(uu1Var, null, sv1.s(y28Var), "video-poster-arrive", xse.k(1062619326, new sq2(i4, yc0Var, uc2Var), qc5Var), qc5Var, 27648, 2);
            qc5Var = qc5Var;
            fs0 fs0Var = mm5.e;
            xy0 xy0Var2 = xy0.a;
            Modifier modifierL = m8b.l(xy0Var2.a(r08Var2, fs0Var), 52.0f);
            long jC2 = qv2.c(0.42f, j2);
            p1a p1aVar = q1a.a;
            Modifier modifierB4 = dmd.b(modifierL, jC2, p1aVar);
            js7 js7VarC2 = my0.c(fs0Var, false);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierB4);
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
            if (rg6.d(s90VarB, q90Var)) {
                qc5Var.e0(-684275288);
                xy0Var = xy0Var2;
                r08Var = r08Var2;
                tc9.a(m8b.l(r08Var2, 20.0f), j3, 2.5f, 0L, 0, 0.0f, qc5Var, 438, 56);
                j = j3;
                qc5Var = qc5Var;
                qc5Var.q(false);
            } else {
                xy0Var = xy0Var2;
                r08Var = r08Var2;
                j = j3;
                if (rg6.d(s90VarB, p90Var)) {
                    qc5Var.e0(-684264315);
                    w50.a.a("material-refresh", m8b.l(r08Var, 22.0f), new qv2(j), null, null, qc5Var, 197046, 24);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-684259411);
                    w50.a.a("material-play-arrow-fill", m8b.l(r08Var, 22.0f), new qv2(j), null, null, qc5Var, 197046, 24);
                    qc5Var.q(false);
                }
            }
            qc5Var.q(true);
            String strD2 = uc2Var.d();
            if (strD2 != null) {
                qc5Var.e0(1429849919);
                qc5 qc5Var2 = qc5Var;
                c5c.d(strD2, xbf.i(dmd.b(xbf.h(xy0Var.a(r08Var, mm5.Y), 8.0f), qv2.c(0.55f, j2), p1aVar), 7.0f, 3.0f), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(e72.G(12.0d, w65.c, j, 0.0d, qc5Var2, 438, 8), 0L, 0L, null, null, "tnum", 0L, 0, 0L, null, null, 16777151), qc5Var2, 0, 0, 131068);
                qc5Var = qc5Var2;
                qc5Var.q(false);
            } else {
                qc5Var.e0(1430293250);
                qc5Var.q(false);
            }
            qc5Var.q(true);
            modifier2 = r08Var;
        } else {
            qc5Var.Y();
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ay1(uc2Var, a73Var, yc0Var, ea0Var, y28Var, modifier2, ma5Var, i);
        }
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
    public static final void c(File file, String str, g9c g9cVar, r28 r28Var, y28 y28Var, Composer composer, int i) {
        qc5 qc5Var;
        Object obj;
        int i2;
        vd2 vd2Var;
        qc5 qc5Var2;
        file.getClass();
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(14287773);
        int i3 = i | (qc5Var3.i(file) ? 4 : 2) | (qc5Var3.g(str) ? 32 : 16) | (qc5Var3.i(g9cVar) ? 256 : 128) | (qc5Var3.i(r28Var) ? 2048 : 1024) | (qc5Var3.i(y28Var) ? 16384 : 8192);
        if (qc5Var3.V(i3 & 1, (i3 & 9363) != 9362)) {
            Context context = (Context) qc5Var3.k(AndroidCompositionLocals_androidKt.b);
            View view = (View) qc5Var3.k(AndroidCompositionLocals_androidKt.f);
            Object objS = qc5Var3.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = xze.n(qc5Var3);
                qc5Var3.o0(objS);
            }
            xh3 xh3Var = (xh3) objS;
            Object objS2 = qc5Var3.S();
            if (objS2 == j48Var) {
                objS2 = j.f(Boolean.FALSE);
                qc5Var3.o0(objS2);
            }
            y68 y68Var = (y68) objS2;
            Object objS3 = qc5Var3.S();
            if (objS3 == j48Var) {
                objS3 = j.f(null);
                qc5Var3.o0(objS3);
            }
            y68 y68Var2 = (y68) objS3;
            Object objS4 = qc5Var3.S();
            if (objS4 == j48Var) {
                objS4 = new vd2(xh3Var, y28Var);
                qc5Var3.o0(objS4);
            }
            vd2 vd2Var2 = (vd2) objS4;
            boolean zG = qc5Var3.g(file);
            Object objS5 = qc5Var3.S();
            if (zG || objS5 == j48Var) {
                cu4 cu4VarA = new lt4(context).a();
                cu4VarA.e1(new ad0(3, 1), true);
                Uri uriFromFile = Uri.fromFile(file);
                pt7 pt7Var = new pt7();
                f45 f45Var = b66.b;
                up9 up9Var = up9.e;
                List list = Collections.EMPTY_LIST;
                f45 f45Var2 = b66.b;
                cu4VarA.Z(b66.u(new xt7("", new rt7(pt7Var), uriFromFile != null ? new ut7(uriFromFile, null, null, list, up9.e, -9223372036854775807L) : null, new tt7(new st7()), au7.C, vt7.a)));
                cu4VarA.Z0();
                cu4VarA.h1(true);
                qc5Var3.o0(cu4VarA);
                obj = cu4VarA;
            } else {
                obj = objS5;
            }
            ExoPlayer exoPlayer = (ExoPlayer) obj;
            exoPlayer.getClass();
            boolean zI = qc5Var3.i(exoPlayer);
            Object objS6 = qc5Var3.S();
            if (zI || objS6 == j48Var) {
                objS6 = new cs1(exoPlayer, 4);
                qc5Var3.o0(objS6);
            }
            xze.c(exoPlayer, (Function1) objS6, qc5Var3);
            if5 if5VarC = fhd.c((r28) y28Var.a.get("glass-interactive"), qc5Var3);
            uz4 uz4Var = m8b.c;
            Modifier modifierB = dmd.b(uz4Var, qv2.b, cjf.a);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var3.T);
            gx8 gx8VarM = qc5Var3.m();
            Modifier modifierF = gjf.f(qc5Var3, modifierB);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, js7VarC);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var3, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var3, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var3, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var3, modifierF);
            boolean zI2 = qc5Var3.i(exoPlayer);
            Object objS7 = qc5Var3.S();
            if (zI2 || objS7 == j48Var) {
                objS7 = new cs1(exoPlayer, 5);
                qc5Var3.o0(objS7);
            }
            Function1 function1 = (Function1) objS7;
            boolean zI3 = qc5Var3.i(exoPlayer);
            Object objS8 = qc5Var3.S();
            if (zI3 || objS8 == j48Var) {
                i2 = 3;
                objS8 = new cs1(exoPlayer, i2);
                qc5Var3.o0(objS8);
            } else {
                i2 = 3;
            }
            bc3.a(function1, uz4Var, (Function1) objS8, qc5Var3, 48, 0);
            fs0 fs0Var = mm5.c;
            xy0 xy0Var = xy0.a;
            r08 r08Var = r08.b;
            Modifier modifierA = rg6.a(sxd.h(m8b.l(xbf.l(xy0Var.a(r08Var, fs0Var), 0.0f, 16.0f, 16.0f, 0.0f, 9), 44.0f), g9cVar, q1a.a, if5VarC, 8), ((Boolean) y68Var.getValue()).booleanValue() ? 0.4f : 1.0f);
            jn5 jn5Var = jn5.b;
            boolean z = !((Boolean) y68Var.getValue()).booleanValue();
            boolean zI4 = qc5Var3.i(xh3Var) | qc5Var3.i(context) | qc5Var3.i(view) | qc5Var3.i(file) | ((i3 & 112) == 32) | qc5Var3.i(vd2Var2);
            Object objS9 = qc5Var3.S();
            if (zI4 || objS9 == j48Var) {
                qc5 qc5Var4 = qc5Var3;
                dd2 dd2Var = new dd2(xh3Var, y68Var, context, view, file, str, vd2Var2, y68Var2);
                vd2Var = vd2Var2;
                qc5Var4.o0(dd2Var);
                objS9 = dd2Var;
                qc5Var2 = qc5Var4;
            } else {
                qc5Var2 = qc5Var3;
                vd2Var = vd2Var2;
            }
            qc5 qc5Var5 = qc5Var2;
            Modifier modifierB2 = mx1.B(modifierA, r28Var, jn5Var, z, if5VarC, null, (ma5) objS9, qc5Var5, 16);
            qc5 qc5Var6 = qc5Var5;
            Object objS10 = qc5Var6.S();
            if (objS10 == j48Var) {
                objS10 = new sc2(16);
                qc5Var6.o0(objS10);
            }
            Modifier modifierB3 = sta.b(modifierB2, false, (Function1) objS10);
            js7 js7VarC2 = my0.c(mm5.e, false);
            int iHashCode2 = Long.hashCode(qc5Var6.T);
            gx8 gx8VarM2 = qc5Var6.m();
            Modifier modifierF2 = gjf.f(qc5Var6, modifierB3);
            qc5Var6.i0();
            if (qc5Var6.S) {
                qc5Var6.l(f63Var);
            } else {
                qc5Var6.r0();
            }
            bjf.j(nrVar, qc5Var6, js7VarC2);
            bjf.j(nrVar2, qc5Var6, gx8VarM2);
            ih1.o(iHashCode2, qc5Var6, nrVar3, qc5Var6, e43Var);
            bjf.j(nrVar4, qc5Var6, modifierF2);
            w50.a.a("chat-icon-download", m8b.l(r08Var, 24.0f), new qv2(qv2.e), null, null, qc5Var6, 197046, 24);
            qc5Var6.q(true);
            nwd.j(vd2Var, 108.0d, true, y28Var, null, qc5Var6, 440 | ((i3 >> 3) & 7168), 16);
            qc5Var6.q(true);
            rd2 rd2Var = (rd2) y68Var2.getValue();
            if (rd2Var == null) {
                qc5Var6.e0(448497809);
            } else {
                qc5Var6.e0(448497810);
                Object objS11 = qc5Var6.S();
                if (objS11 == j48Var) {
                    objS11 = new iq(y68Var2, 29);
                    qc5Var6.o0(objS11);
                }
                nwd.b(rd2Var, (ma5) objS11, qc5Var6, 48);
            }
            qc5Var6.q(false);
            qc5Var = qc5Var6;
        } else {
            qc5Var3.Y();
            qc5Var = qc5Var3;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vl1(file, str, g9cVar, r28Var, y28Var, i, 9);
        }
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static int e(tqf tqfVar, v7 v7Var) {
        int i = tqfVar.b;
        if (i != 0) {
            return i;
        }
        return v7Var != null ? 15 : 255;
    }

    public static void f(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        jArr2[0] = j & 576460752303423487L;
        jArr2[1] = ((j >>> 59) ^ (j2 << 5)) & 576460752303423487L;
        jArr2[2] = ((j2 >>> 54) ^ (j3 << 10)) & 576460752303423487L;
        jArr2[3] = (j3 >>> 49) ^ (j4 << 15);
    }

    public static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        long[] jArr6 = new long[8];
        h(jArr6, jArr4[0], jArr5[0], jArr3, 0);
        h(jArr6, jArr4[1], jArr5[1], jArr3, 1);
        h(jArr6, jArr4[2], jArr5[2], jArr3, 2);
        h(jArr6, jArr4[3], jArr5[3], jArr3, 3);
        for (int i = 5; i > 0; i--) {
            jArr3[i] = jArr3[i] ^ jArr3[i - 1];
        }
        h(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        h(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i2 = 7; i2 > 1; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 2];
        }
        long j = jArr4[0] ^ jArr4[2];
        long j2 = jArr4[1] ^ jArr4[3];
        long j3 = jArr5[0] ^ jArr5[2];
        long j4 = jArr5[3] ^ jArr5[1];
        h(jArr6, j ^ j2, j3 ^ j4, jArr3, 3);
        long[] jArr7 = new long[3];
        h(jArr6, j, j3, jArr7, 0);
        h(jArr6, j2, j4, jArr7, 1);
        long j5 = jArr7[0];
        long j6 = jArr7[1];
        long j7 = jArr7[2];
        long j8 = jArr3[2] ^ j5;
        jArr3[2] = j8;
        long j9 = jArr3[3] ^ (j5 ^ j6);
        jArr3[3] = j9;
        long j10 = jArr3[4] ^ (j6 ^ j7);
        jArr3[4] = j10;
        long j11 = jArr3[5] ^ j7;
        jArr3[5] = j11;
        long j12 = jArr3[0];
        long j13 = jArr3[1];
        long j14 = jArr3[6];
        long j15 = jArr3[7];
        jArr3[0] = j12 ^ (j13 << 59);
        jArr3[1] = (j13 >>> 5) ^ (j8 << 54);
        jArr3[2] = (j8 >>> 10) ^ (j9 << 49);
        jArr3[3] = (j9 >>> 15) ^ (j10 << 44);
        jArr3[4] = (j10 >>> 20) ^ (j11 << 39);
        jArr3[5] = (j11 >>> 25) ^ (j14 << 34);
        jArr3[6] = (j14 >>> 30) ^ (j15 << 29);
        jArr3[7] = j15 >>> 35;
    }

    public static void h(long[] jArr, long j, long j2, long[] jArr2, int i) {
        jArr[1] = j2;
        long j3 = j2 << 1;
        jArr[2] = j3;
        long j4 = j3 ^ j2;
        jArr[3] = j4;
        long j5 = j2 << 2;
        jArr[4] = j5;
        jArr[5] = j5 ^ j2;
        long j6 = j4 << 1;
        jArr[6] = j6;
        jArr[7] = j6 ^ j2;
        int i2 = (int) j;
        long j7 = (jArr[(i2 >>> 3) & 7] << 3) ^ jArr[i2 & 7];
        long j8 = 0;
        int i3 = 54;
        do {
            int i4 = (int) (j >>> i3);
            long j9 = jArr[i4 & 7] ^ (jArr[(i4 >>> 3) & 7] << 3);
            j7 ^= j9 << i3;
            j8 ^= j9 >>> (-i3);
            i3 -= 6;
        } while (i3 > 0);
        jArr2[i] = jArr2[i] ^ (576460752303423487L & j7);
        int i5 = i + 1;
        jArr2[i5] = jArr2[i5] ^ ((j7 >>> 59) ^ (j8 << 5));
    }

    public static boolean i(int i) {
        return (i & 32768) != 0;
    }

    public static boolean j(int i) {
        if (i != 15 && i != 255) {
            if (i == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i != 32783) {
                return i == 33023 || i == 0;
            }
            return Build.VERSION.SDK_INT > 29;
        }
        return true;
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        g(jArr, jArr2, jArr4);
        m(jArr4, jArr3);
    }

    public static void l(String str, Object obj, Object obj2) {
        throw new RuntimeException(str + " expected: " + obj + ", but received: " + obj2);
    }

    public static void m(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = j6 ^ (j8 >>> 31);
        long j10 = (j5 ^ ((j8 >>> 41) ^ (j8 << 33))) ^ (j7 >>> 31);
        long j11 = ((j4 ^ (j8 << 23)) ^ ((j7 >>> 41) ^ (j7 << 33))) ^ (j9 >>> 31);
        long j12 = j ^ (j10 << 23);
        long j13 = (j2 ^ (j9 << 23)) ^ ((j10 >>> 41) ^ (j10 << 33));
        long j14 = ((j3 ^ (j7 << 23)) ^ ((j9 >>> 41) ^ (j9 << 33))) ^ (j10 >>> 31);
        long j15 = j11 >>> 41;
        jArr2[0] = j12 ^ j15;
        jArr2[1] = (j15 << 10) ^ j13;
        jArr2[2] = j14;
        jArr2[3] = 2199023255551L & j11;
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        wwe.b(4, jArr, jArr3);
        m(jArr3, jArr2);
    }

    public static void o(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        wwe.b(4, jArr, jArr3);
        while (true) {
            m(jArr3, jArr2);
            i--;
            if (i <= 0) {
                return;
            } else {
                wwe.b(4, jArr2, jArr3);
            }
        }
    }

    public static z71 p() {
        z71 z71VarA;
        z71 z71Var = b;
        if (z71Var != null) {
            return z71Var;
        }
        synchronized (i0e.class) {
            try {
                z71VarA = b;
                if (z71VarA == null) {
                    z5e z5eVarJ = z71.j();
                    z5eVarJ.c = a6e.a;
                    z5eVarJ.d = z71.i("google.internal.maps.gmpsdksbackend.v1.GmpSdksBackendService", "GetPlaceWidgetMetadata");
                    z5eVarJ.e = true;
                    g0e g0eVarQ = g0e.q();
                    dyd dydVar = jje.a;
                    z5eVarJ.a = new ije(g0eVarQ);
                    z5eVarJ.b = new ije(m0e.q());
                    z71VarA = z5eVarJ.a();
                    b = z71VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z71VarA;
    }
}
