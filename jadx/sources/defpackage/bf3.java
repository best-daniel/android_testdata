package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bf3 {
    public static final ye3 a;

    static {
        nf4 nf4Var = bp.a;
        long j = qv2.e;
        long j2 = qv2.b;
        a = new ye3(j, j2, j2, qv2.c(0.38f, j2), qv2.c(0.38f, j2));
    }

    public static final void a(ye3 ye3Var, Modifier modifier, z23 z23Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-527864079);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(ye3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.g(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(z23Var) ? 256 : 128;
        }
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            es0 es0Var = af3.a;
            p1a p1aVarB = q1a.b(4.0f);
            boolean z = ja4.a(3.0f, 0.0f) > 0;
            long j = si5.a;
            Modifier modifierI = ojf.i(xbf.j(v5f.f(dmd.b((ja4.a(3.0f, 0.0f) > 0 || z) ? modifier.e(new c3b(p1aVarB, z, j, j)) : modifier, ye3Var.a, cjf.a), kg6.b), 0.0f, af3.d, 1), ojf.g(qc5Var));
            int i3 = (i2 << 3) & 7168;
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierI);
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
            z23Var.invoke(kw2.a, qc5Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(i, 13, ye3Var, modifier, z23Var, false);
        }
    }

    public static final void b(Modifier modifier, ye3 ye3Var, Function1 function1, Composer composer, int i, int i2) {
        int i3;
        int i4;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (qc5Var.g(modifier) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (qc5Var.g(ye3Var) ? 32 : 16);
        }
        int i7 = i4 | (qc5Var.i(function1) ? 256 : 128);
        if (qc5Var.V(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                modifier = r08.b;
            }
            if (i6 != 0) {
                ye3Var = a;
            }
            a(ye3Var, modifier, xse.k(-250345048, new sq2(9, function1, ye3Var), qc5Var), qc5Var, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
        } else {
            qc5Var.Y();
        }
        Modifier modifier2 = modifier;
        ye3 ye3Var2 = ye3Var;
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(modifier2, ye3Var2, function1, i, i2);
        }
    }

    public static final void c(String str, boolean z, ye3 ye3Var, Modifier modifier, Function3 function3, ma5 ma5Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        boolean z2;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-2001167027);
        if ((i & 6) == 0) {
            i2 = (qc5Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var2.g(ye3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.g(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var2.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (qc5Var2.V(i3 & 1, (74899 & i3) != 74898)) {
            es0 es0Var = af3.a;
            float f = af3.c;
            z30 z30Var = new z30(f, true, new oq3(14));
            boolean z3 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object objS = qc5Var2.S();
            if (z3 || objS == s43.a) {
                objS = new pz1(z, ma5Var, 1);
                qc5Var2.o0(objS);
            }
            Modifier modifierJ = xbf.j(m8b.n(m8b.d(modifier.e(new vs2(null, null, true, z, str, null, (ma5) objS)), 1.0f), 112.0f, 48.0f, 280.0f, 48.0f), f, 0.0f, 2);
            z1a z1aVarA = y1a.a(z30Var, es0Var, qc5Var2, 54);
            int iHashCode = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierJ);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var2, z1aVarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var2, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var2, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var2, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var2, modifierF);
            if (function3 == null) {
                qc5Var2.e0(-1597947094);
                qc5Var2.q(false);
                z2 = true;
            } else {
                qc5Var2.e0(-1597947093);
                float f2 = af3.e;
                Modifier modifierJ2 = m8b.j(r08.b, f2, 0.0f, f2, f2, 2);
                js7 js7VarC = my0.c(mm5.a, false);
                int iHashCode2 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM2 = qc5Var2.m();
                Modifier modifierF2 = gjf.f(qc5Var2, modifierJ2);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar, qc5Var2, js7VarC);
                bjf.j(nrVar2, qc5Var2, gx8VarM2);
                ih1.o(iHashCode2, qc5Var2, nrVar3, qc5Var2, e43Var);
                bjf.j(nrVar4, qc5Var2, modifierF2);
                function3.invoke(new qv2(z ? ye3Var.c : ye3Var.e), qc5Var2, 0);
                z2 = true;
                qc5Var2.q(true);
                qc5Var2.q(false);
            }
            long j = z ? ye3Var.b : ye3Var.d;
            yue.b(str, new bx6(1.0f, z2), new i6c(j, af3.h, af3.i, null, null, af3.k, null, af3.b, af3.j, null, null, 0, 16613240), null, 0, false, 1, 0, null, qc5Var2, (i3 & 14) | 1572864, 952);
            qc5Var = qc5Var2;
            qc5Var.q(z2);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new hr0(str, z, ye3Var, modifier, function3, ma5Var, i, 2);
        }
    }
}
