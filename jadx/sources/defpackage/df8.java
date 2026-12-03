package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class df8 {
    public final iz2 a;
    public final nr4 b;
    public final rd6 c;
    public final a90 d;
    public final Modifier e;
    public final Modifier f;

    public df8(iz2 iz2Var, nr4 nr4Var, rd6 rd6Var, a90 a90Var, Modifier modifier, Modifier modifier2) {
        iz2Var.getClass();
        nr4Var.getClass();
        rd6Var.getClass();
        a90Var.getClass();
        modifier.getClass();
        modifier2.getClass();
        this.a = iz2Var;
        this.b = nr4Var;
        this.c = rd6Var;
        this.d = a90Var;
        this.e = modifier;
        this.f = modifier2;
    }

    public final void a(Modifier modifier, Modifier modifier2, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier3;
        Modifier modifier4;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-646933132);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && qc5Var.g(modifier)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && qc5Var.g(modifier2)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var.i(this) ? 256 : 128;
        }
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            qc5Var.a0();
            if ((i & 1) == 0 || qc5Var.D()) {
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                    modifier = this.e;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    modifier2 = this.f;
                }
            } else {
                qc5Var.Y();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            }
            Modifier modifier5 = modifier;
            Modifier modifier6 = modifier2;
            qc5Var.r();
            rd6 rd6Var = this.c;
            hb5 hb5Var = rd6Var.e;
            qi qiVar = rd6.C;
            int i4 = i3 << 12;
            hb5Var.l(this.a, this.b, rd6Var, this.d, modifier5, modifier6, qc5Var, Integer.valueOf((i4 & 458752) | (57344 & i4) | 512));
            modifier4 = modifier5;
            modifier3 = modifier6;
        } else {
            qc5Var.Y();
            modifier3 = modifier2;
            modifier4 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yy0(this, modifier4, modifier3, i, i2);
        }
    }
}
