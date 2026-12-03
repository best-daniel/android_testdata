package defpackage;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cw3 {
    public static final b69 a = new b69(true, 30);

    public static final void a(c2c c2cVar, q1c q1cVar, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1904307118);
        int i2 = (qc5Var.g(c2cVar) ? 4 : 2) | i | (qc5Var.i(q1cVar) ? 32 : 16);
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            qc5Var.e0(-1009482584);
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            qc5Var.q(false);
            boolean zI = qc5Var.i(q1cVar) | ((i2 & 14) == 4) | qc5Var.i(context);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new dz(28, q1cVar, context, c2cVar);
                qc5Var.o0(objS);
            }
            bf3.b(null, null, (Function1) objS, qc5Var, 0, 3);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zv3(c2cVar, q1cVar, i);
        }
    }

    public static final void b(final long j, final int i, Composer composer, final int i2) {
        final int i3;
        int i4;
        sm9 sm9VarU;
        bb5 bb5Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (qc5Var.e(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= qc5Var.f(j) ? 32 : 16;
        }
        if (qc5Var.V(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = ((i4 & 14) == 4) | qc5Var.g(context);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                objS = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                qc5Var.o0(objS);
            }
            int iIntValue = ((Number) objS).intValue();
            if (iIntValue == -1) {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                }
                final int i5 = 0;
                bb5Var = new bb5() { // from class: aw3
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = i5;
                        iic iicVar = iic.a;
                        int i7 = i2;
                        long j2 = j;
                        int i8 = i3;
                        Composer composer2 = (Composer) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                cw3.b(j2, i8, composer2, bc3.h(i7 | 1));
                                break;
                            default:
                                cw3.b(j2, i8, composer2, bc3.h(i7 | 1));
                                break;
                        }
                        return iicVar;
                    }
                };
            } else {
                ir8 ir8VarD = pof.d(qc5Var, iIntValue);
                boolean z = (i4 & 112) == 32;
                Object objS2 = qc5Var.S();
                if (z || objS2 == j48Var) {
                    objS2 = j == 16 ? null : new wu0(j, 5);
                    qc5Var.o0(objS2);
                }
                my0.a(acf.e(m8b.l(r08.b, af3.e), ir8VarD, null, re3.b, 0.0f, (wu0) objS2, 22), qc5Var, 0);
            }
            sm9VarU.d = bb5Var;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i6 = 1;
            bb5Var = new bb5() { // from class: aw3
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    iic iicVar = iic.a;
                    int i8 = i2;
                    long j2 = j;
                    int i9 = i;
                    Composer composer2 = (Composer) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            cw3.b(j2, i9, composer2, bc3.h(i8 | 1));
                            break;
                        default:
                            cw3.b(j2, i9, composer2, bc3.h(i8 | 1));
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    public static final void c(c2c c2cVar, r1c r1cVar, ma5 ma5Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(c2cVar) : qc5Var.i(c2cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(r1cVar) : qc5Var.i(r1cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 256 : 128;
        }
        int i3 = 0;
        boolean z = true;
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && qc5Var.g(r1cVar));
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z2 || objS == j48Var) {
                objS = new qn7(new h9d(new y53(7, r1cVar, ma5Var), 16));
                qc5Var.o0(objS);
            }
            qn7 qn7Var = (qn7) objS;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !qc5Var.i(c2cVar))) {
                z = false;
            }
            Object objS2 = qc5Var.S();
            if (z || objS2 == j48Var) {
                objS2 = new wi2(c2cVar, 13);
                qc5Var.o0(objS2);
            }
            bp.a(qn7Var, (ma5) objS2, a, xse.k(1315155414, new zv3(i3, r1cVar, c2cVar), qc5Var), qc5Var, 3456, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(c2cVar, r1cVar, ma5Var, i, 16);
        }
    }

    public static final void d(Modifier modifier, z23 z23Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1392105195);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(z23Var) ? 32 : 16;
        }
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            mue.a(modifier, a2c.a, z23Var, qc5Var, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new hq(modifier, z23Var, i, 2, (byte) 0);
        }
    }
}
