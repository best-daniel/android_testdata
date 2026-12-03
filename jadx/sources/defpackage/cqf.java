package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cqf {
    public static final kse a = new kse(0);

    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        dqf mo4Var;
        Double dB;
        rd6 rd6Var = z80Var.d;
        g9c g9cVar = rd6Var.c;
        iz2 iz2Var = z80Var.a;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(366988316);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(z80Var) : qc5Var2.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 0;
        if (qc5Var2.V(i2 & 1, (i2 & 3) != 2)) {
            boolean zG = qc5Var2.g(iz2Var);
            Object objS = qc5Var2.S();
            if (zG || objS == s43.a) {
                objS = new ko4(iz2Var);
                qc5Var2.o0(objS);
            }
            ko4 ko4Var = (ko4) objS;
            nr4 nr4Var = z80Var.c;
            Double dB2 = ko4Var.b.b(nr4Var);
            Integer numValueOf = dB2 != null ? Integer.valueOf(qr7.n(dB2.doubleValue())) : null;
            int iOrdinal = ko4Var.c.ordinal();
            if (iOrdinal == 0) {
                mo4Var = lo4.b;
            } else if (iOrdinal == 1) {
                pif pifVar = ko4Var.a;
                mo4Var = new mo4(qr7.n((pifVar == null || (dB = pifVar.b(nr4Var)) == null) ? 0.0d : dB.doubleValue()));
            } else if (iOrdinal == 2) {
                mo4Var = no4.b;
            } else {
                if (iOrdinal != 3) {
                    x21.d();
                    return;
                }
                mo4Var = oo4.b;
            }
            dqf dqfVar = mo4Var;
            y28 y28Var = rd6Var.d;
            qc6 qc6Var = rd6Var.r;
            wg wgVar = new wg(new y5(i3), new vg(b, b), null, g9cVar, y28Var, qc6Var != null ? qc6Var.a : null);
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            qc5Var = qc5Var2;
            zo4.b(numValueOf, dqfVar, wgVar, modifier.e(ipb.d(z80Var.b, nr4Var, g9cVar, null, null, null, null, null, null, qc5Var, 0, 1016)), qc5Var, 576);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fg(z80Var, i, 28);
        }
    }

    public static final boolean b(b59 b59Var) {
        return (b59Var.b() || b59Var.h || !b59Var.d) ? false : true;
    }

    public static final boolean c(b59 b59Var) {
        return !b59Var.h && b59Var.d;
    }

    public static final boolean d(b59 b59Var) {
        return (b59Var.b() || !b59Var.h || b59Var.d) ? false : true;
    }

    public static final boolean e(b59 b59Var) {
        return b59Var.h && !b59Var.d;
    }

    public static final boolean f(b59 b59Var, long j, long j2) {
        int i = b59Var.i == 1 ? 1 : 0;
        long j3 = b59Var.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (fIntBitsToFloat > f2) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final long g(b59 b59Var, boolean z) {
        long jF = nh8.f(b59Var.c, b59Var.g);
        if (z || !b59Var.b()) {
            return jF;
        }
        return 0L;
    }

    public static int h(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
            default:
                return 0;
            case 16:
                return 17;
        }
    }
}
