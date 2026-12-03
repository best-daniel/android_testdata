package defpackage;

import android.view.KeyEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1f {
    public static final zv2 a = zv2.y1;
    public static final zv2 b = zv2.g;
    public static final float c = 0.1f;
    public static final zv2 d = zv2.X;
    public static final float e = 0.38f;
    public static final float f = 1.0f;
    public static final zv2 g = zv2.d;

    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        Modifier modifierB = z80Var.f;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(35571403);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            LinkedHashMap linkedHashMap = z80Var.a.b;
            r03 r03Var = (r03) linkedHashMap.get("min_length");
            Double dH = r03Var != null ? r03Var.h() : null;
            double dDoubleValue = dH != null ? dH.doubleValue() : 0.0d;
            wjb wjbVar = (wjb) qc5Var.k(ljb.a);
            if (dDoubleValue > 0.0d) {
                modifierB = wjbVar == wjb.H ? m8b.b(modifierB, (float) dDoubleValue, 0.0f, 2) : m8b.b(modifierB, 0.0f, (float) dDoubleValue, 1);
            }
            i1f.a(qc5Var, modifierB);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g5b(z80Var, i, 3);
        }
    }

    public static final long b(KeyEvent keyEvent) {
        return m2f.c(keyEvent.getKeyCode());
    }

    public static final int c(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static String d(int i) {
        return ksb.m(')', i, "OperatingMode(mode=");
    }
}
