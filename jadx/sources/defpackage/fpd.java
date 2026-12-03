package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.ExoPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fpd {
    public final /* synthetic */ int a;

    public /* synthetic */ fpd(int i) {
        this.a = i;
    }

    public static final void a(z80 z80Var, Composer composer, int i) throws IOException {
        sm9 sm9VarU;
        g5b g5bVar;
        String strD;
        String strD2;
        y68 y68Var;
        y68 y68Var2;
        ExoPlayer exoPlayer;
        y68 y68Var3;
        dt0 dt0Var;
        boolean z;
        j48 j48Var = s43.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1690672389);
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) : i;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            iz2 iz2Var = z80Var.a;
            x23 x23Var = new x23(iz2Var, 20);
            nr4 nr4Var = z80Var.c;
            rd6 rd6Var = z80Var.d;
            pc6 pc6Var = (pc6) qc5Var.k(sd6.a);
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            Modifier modifierE = modifier.e(ipb.d(z80Var.b, nr4Var, z80Var.d.c, null, null, null, null, null, null, qc5Var, 0, 1016));
            boolean zI = qc5Var.i(x23Var);
            Object objS = qc5Var.S();
            if (zI || objS == j48Var) {
                qc5Var = qc5Var;
                objS = new e4c(x23Var, 10);
                qc5Var.o0(objS);
            }
            Modifier modifierE2 = w2f.e(modifierE, (Function1) objS);
            xx2 xx2Var = (xx2) x23Var.e;
            if (xx2Var == null || (strD = bv4.d(bv4.b(xx2Var.a.a, nr4Var))) == null || strD.length() <= 0) {
                strD = null;
            }
            xx2 xx2Var2 = (xx2) x23Var.f;
            if (xx2Var2 == null || (strD2 = bv4.d(bv4.b(xx2Var2.a.a, nr4Var))) == null || strD2.length() <= 0) {
                strD2 = null;
            }
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            context.getClass();
            Set setA0 = tpd.a;
            if (setA0 == null) {
                String[] list = context.getApplicationContext().getAssets().list("pickle/video");
                if (list == null) {
                    list = new String[0];
                }
                ArrayList arrayList = new ArrayList(list.length);
                for (String str : list) {
                    str.getClass();
                    arrayList.add(sob.T(str, ".mp4"));
                }
                setA0 = jv2.A0(arrayList);
                tpd.a = setA0;
            }
            boolean zA = azc.a();
            String strM = strD2 != null ? oe9.m("asset:///pickle/video/", b(zA, setA0, strD2), ".mp4") : null;
            String strM2 = strD != null ? oe9.m("asset:///pickle/video/", b(zA, setA0, strD), ".mp4") : null;
            ay2 ay2Var = (ay2) x23Var.g;
            boolean z2 = (ay2Var != null ? ay2Var.a(nr4Var) : true) && pc6Var.d;
            dt0 dt0Var2 = rd6Var.a;
            String strM3 = oe9.m(strM2 == null ? "" : strM2, "|", strM != null ? strM : "");
            int i3 = 25;
            if (strM2 == null && strM == null) {
                qc5Var.e0(-258593230);
                Object[] objArr = {strM3};
                boolean zI2 = qc5Var.i(dt0Var2) | qc5Var.i(x23Var);
                Object objS2 = qc5Var.S();
                if (zI2 || objS2 == j48Var) {
                    objS2 = new wr9(i3, x23Var, dt0Var2);
                    qc5Var.o0(objS2);
                }
                v3f.a(objArr, true, (ma5) objS2, qc5Var, 48, 0);
                my0.a(modifierE2, qc5Var, 0);
                qc5Var.q(false);
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                } else {
                    g5bVar = new g5b(z80Var, i, 19);
                }
            } else {
                qc5Var.e0(-258398147);
                qc5Var.q(false);
                Context applicationContext = ((Context) qc5Var.k(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                boolean zG = qc5Var.g(strM3);
                Object objS3 = qc5Var.S();
                if (zG || objS3 == j48Var) {
                    objS3 = new lt4(applicationContext).a();
                    qc5Var.o0(objS3);
                }
                ExoPlayer exoPlayer2 = (ExoPlayer) objS3;
                exoPlayer2.getClass();
                boolean zG2 = qc5Var.g(strM3);
                Object objS4 = qc5Var.S();
                if (zG2 || objS4 == j48Var) {
                    objS4 = null;
                    qc5Var.o0(null);
                }
                kk1 kk1Var = (kk1) objS4;
                boolean zI3 = qc5Var.i(kk1Var);
                Object objS5 = qc5Var.S();
                if (zI3 || objS5 == j48Var) {
                    objS5 = new ihc(kk1Var, 25);
                    qc5Var.o0(objS5);
                }
                xze.c(kk1Var, (Function1) objS5, qc5Var);
                boolean zG3 = qc5Var.g(strM3);
                Object objS6 = qc5Var.S();
                if (zG3 || objS6 == j48Var) {
                    objS6 = j.f(Boolean.FALSE);
                    qc5Var.o0(objS6);
                }
                y68 y68Var4 = (y68) objS6;
                boolean zG4 = qc5Var.g(strM3);
                Object objS7 = qc5Var.S();
                if (zG4 || objS7 == j48Var) {
                    objS7 = j.f(Boolean.valueOf(strM2 == null));
                    qc5Var.o0(objS7);
                }
                y68 y68Var5 = (y68) objS7;
                boolean zG5 = qc5Var.g(strM3);
                Object objS8 = qc5Var.S();
                if (zG5 || objS8 == j48Var) {
                    objS8 = j.f(jrc.d);
                    qc5Var.o0(objS8);
                }
                y68 y68Var6 = (y68) objS8;
                boolean zG6 = qc5Var.g(strM) | qc5Var.i(exoPlayer2) | qc5Var.g(strM2) | qc5Var.g(y68Var5) | qc5Var.g(y68Var4) | qc5Var.i(kk1Var) | qc5Var.g(y68Var6) | qc5Var.i(x23Var);
                String str2 = strM2;
                Object objS9 = qc5Var.S();
                if (zG6 || objS9 == j48Var) {
                    y68Var = y68Var6;
                    y68Var2 = y68Var4;
                    objS9 = new i4c(exoPlayer2, x23Var, str2, strM, y68Var5, kk1Var, y68Var2, y68Var);
                    exoPlayer = exoPlayer2;
                    y68Var3 = y68Var5;
                    qc5Var.o0(objS9);
                } else {
                    y68Var = y68Var6;
                    y68Var3 = y68Var5;
                    y68Var2 = y68Var4;
                    exoPlayer = exoPlayer2;
                }
                xze.c(exoPlayer, (Function1) objS9, qc5Var);
                Object[] objArr2 = {strM3};
                boolean zI4 = qc5Var.i(dt0Var2) | qc5Var.i(x23Var) | qc5Var.g(str2);
                Object objS10 = qc5Var.S();
                if (zI4 || objS10 == j48Var) {
                    objS10 = new fc9(12, x23Var, str2, dt0Var2);
                    qc5Var.o0(objS10);
                }
                y68 y68Var7 = y68Var3;
                y68 y68Var8 = y68Var2;
                v3f.a(objArr2, true, (ma5) objS10, qc5Var, 48, 0);
                Boolean bool = (Boolean) y68Var7.getValue();
                bool.getClass();
                Object[] objArr3 = {bool};
                boolean zI5 = qc5Var.i(dt0Var2) | qc5Var.i(x23Var) | qc5Var.g(y68Var7) | qc5Var.g(str2) | qc5Var.i(iz2Var) | qc5Var.i(rd6Var) | qc5Var.i(nr4Var);
                Object objS11 = qc5Var.S();
                if (zI5 || objS11 == j48Var) {
                    objS11 = new g31(x23Var, str2, iz2Var, y68Var7, dt0Var2, rd6Var, nr4Var);
                    dt0Var = dt0Var2;
                    qc5Var.o0(objS11);
                } else {
                    dt0Var = dt0Var2;
                }
                v3f.a(objArr3, true, (ma5) objS11, qc5Var, 48, 0);
                Boolean bool2 = (Boolean) y68Var8.getValue();
                bool2.getClass();
                Object[] objArr4 = {bool2};
                boolean zG7 = qc5Var.g(y68Var8) | qc5Var.i(dt0Var) | qc5Var.i(x23Var);
                Object objS12 = qc5Var.S();
                if (zG7 || objS12 == j48Var) {
                    objS12 = new fc9(13, x23Var, y68Var8, dt0Var);
                    qc5Var.o0(objS12);
                }
                v3f.a(objArr4, true, (ma5) objS12, qc5Var, 48, 0);
                Object[] objArr5 = {Boolean.valueOf(z2), exoPlayer};
                boolean zI6 = qc5Var.i(exoPlayer) | qc5Var.h(z2);
                Object objS13 = qc5Var.S();
                if (zI6 || objS13 == j48Var) {
                    objS13 = new ds1(exoPlayer, z2, 2);
                    qc5Var.o0(objS13);
                }
                v3f.a(objArr5, true, (ma5) objS13, qc5Var, 48, 0);
                js7 js7VarC = my0.c(mm5.a, false);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF = gjf.f(qc5Var, modifierE2);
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
                if (((Boolean) y68Var8.getValue()).booleanValue()) {
                    z = false;
                    qc5Var.e0(-1223029373);
                } else {
                    qc5Var.e0(-593643997);
                    vqc.b(exoPlayer, (jrc) y68Var.getValue(), true, m8b.c, qc5Var, 3456);
                    qc5Var = qc5Var;
                    z = false;
                }
                qc5Var.q(z);
                qc5Var.q(true);
            }
            sm9VarU.d = g5bVar;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            g5bVar = new g5b(z80Var, i, 20);
            sm9VarU.d = g5bVar;
        }
    }

    public static final String b(boolean z, Set set, String str) {
        return (z && set.contains(str.concat("-dark"))) ? str.concat("-dark") : str;
    }

    public static final void c(dt0 dt0Var, String str, boolean z) {
        if (str != null) {
            dt0Var.h(str, tn6.a(Boolean.valueOf(z)), null);
        }
    }

    public static final boolean d(sa4 sa4Var, long j) {
        if (!sa4Var.a.B1) {
            return false;
        }
        v86 v86Var = (v86) anf.j(sa4Var).T1.d;
        if (!v86Var.g2.B1) {
            return false;
        }
        long jP = v86Var.P(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jP >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jP & 4294967295L));
        long j2 = sa4Var.F1;
        float f = ((int) (j2 >> 32)) + fIntBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f2;
    }

    public static final long e(dr8 dr8Var) {
        return qr7.p(dr8Var.k() * dr8Var.o()) + (((long) dr8Var.d.c()) * ((long) dr8Var.o()));
    }

    public final long f() {
        switch (this.a) {
            case 0:
                return SystemClock.elapsedRealtimeNanos();
            default:
                return SystemClock.elapsedRealtime() * 1000000;
        }
    }
}
