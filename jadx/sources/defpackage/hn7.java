package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hn7 {
    public static final nf4 a = new nf4(1, new vn6(19));
    public static final nf4 b = new nf4(1, new vn6(20));

    public static final void a(boolean z, z23 z23Var, Composer composer, int i) {
        z23 z23Var2;
        qc5 qc5Var;
        qc5 qc5Var2;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(1662662694);
        int i2 = i | (qc5Var3.h(z) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= qc5Var3.i(z23Var) ? 32 : 16;
        }
        if (qc5Var3.V(i2 & 1, (i2 & 19) != 18)) {
            boolean z2 = (i2 & 14) == 4;
            Object objS = qc5Var3.S();
            j48 j48Var = s43.a;
            if (z2 || objS == j48Var) {
                if (z) {
                    nf4 nf4Var = aw2.a;
                    long j = rv2.z;
                    objS = new yv2(j, rv2.j, rv2.A, rv2.k, rv2.e, rv2.E, rv2.n, rv2.F, rv2.o, rv2.R, rv2.t, rv2.S, rv2.u, rv2.a, rv2.g, rv2.I, rv2.r, rv2.Q, rv2.s, j, rv2.f, rv2.d, rv2.b, rv2.h, rv2.c, rv2.i, rv2.x, rv2.y, rv2.D, rv2.J, rv2.P, rv2.K, rv2.L, rv2.M, rv2.N, rv2.O, rv2.B, rv2.C, rv2.l, rv2.m, rv2.G, rv2.H, rv2.p, rv2.q, rv2.T, rv2.U, rv2.v, rv2.w);
                } else {
                    objS = aw2.d();
                }
                qc5Var3.o0(objS);
            }
            yv2 yv2Var = (yv2) objS;
            i6c i6cVar = (i6c) qc5Var3.k(c5c.a);
            n76 n76Var = (n76) qc5Var3.k(k76.a);
            w5c w5cVar = (w5c) qc5Var3.k(x5c.a);
            tz8 tz8Var = tz8.a;
            w55 w55VarB = tz8.b();
            boolean zG = qc5Var3.g(w55VarB);
            Object objS2 = qc5Var3.S();
            if (zG || objS2 == j48Var) {
                i6c i6cVar2 = bgc.d;
                i6c i6cVar3 = bgc.e;
                i6c i6cVar4 = bgc.f;
                i6c i6cVar5 = bgc.g;
                i6c i6cVar6 = bgc.h;
                i6c i6cVar7 = bgc.i;
                i6c i6cVar8 = bgc.m;
                i6c i6cVar9 = bgc.n;
                i6c i6cVar10 = bgc.o;
                i6c i6cVar11 = bgc.a;
                i6c i6cVar12 = bgc.b;
                i6c i6cVar13 = bgc.c;
                i6c i6cVar14 = bgc.j;
                i6c i6cVar15 = bgc.k;
                i6c i6cVar16 = bgc.l;
                yfc yfcVar = new yfc(opf.e(i6cVar2, w55VarB), opf.e(i6cVar3, w55VarB), opf.e(i6cVar4, w55VarB), opf.e(i6cVar5, w55VarB), opf.e(i6cVar6, w55VarB), opf.e(i6cVar7, w55VarB), opf.e(i6cVar8, w55VarB), opf.e(i6cVar9, w55VarB), opf.e(i6cVar10, w55VarB), opf.e(i6cVar11, w55VarB), opf.e(i6cVar12, w55VarB), opf.e(i6cVar13, w55VarB), opf.e(i6cVar14, w55VarB), opf.e(i6cVar15, w55VarB), opf.e(i6cVar16, w55VarB), i6cVar2, i6cVar3, i6cVar4, i6cVar5, i6cVar6, i6cVar7, i6cVar8, i6cVar9, i6cVar10, i6cVar11, i6cVar12, i6cVar13, i6cVar14, i6cVar15, i6cVar16);
                qc5Var2 = qc5Var3;
                qc5Var2.o0(yfcVar);
                objS2 = yfcVar;
            } else {
                qc5Var2 = qc5Var3;
            }
            z23Var2 = z23Var;
            qc5 qc5Var4 = qc5Var2;
            or7.b(yv2Var, null, (yfc) objS2, xse.k(197436410, new gg(i6cVar, n76Var, w5cVar, z23Var, 14), qc5Var2), qc5Var4, 3072);
            qc5Var = qc5Var4;
        } else {
            z23Var2 = z23Var;
            qc5Var = qc5Var3;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bg5(z, z23Var2, i);
        }
    }

    public static final void b(long j, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-308920316);
        int i2 = (qc5Var.f(j) ? 32 : 16) | i;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            Modifier modifierD = m8b.d(xy0.a.a(r08.b, mm5.X), 1.0f);
            WeakHashMap weakHashMap = s0d.x;
            my0.a(dmd.a(modifierD.e(new y24(xlf.c(qc5Var).i)), ike.v(kv2.n(new qv2(qv2.c(0.0f, j)), new qv2(j)), 0.0f, 0.0f, 14)), qc5Var, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yw1(j, i, 3);
        }
    }
}
