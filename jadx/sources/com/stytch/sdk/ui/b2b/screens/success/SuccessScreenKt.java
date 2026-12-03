package com.stytch.sdk.ui.b2b.screens.success;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.mm5;
import defpackage.nr;
import defpackage.pof;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.sm9;
import defpackage.vk4;
import defpackage.xse;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SuccessScreenKt {
    public static final void SuccessScreen(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-11508294);
        if (i == 0 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, r08.b);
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
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF);
            xse.a(pof.d(qc5Var, R.drawable.success), j5f.i(qc5Var, R.string.stytch_semantics_success), null, null, null, 0.0f, null, qc5Var, 0, 124);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vk4(i, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SuccessScreen$lambda$1(int i, Composer composer, int i2) {
        SuccessScreen(composer, bc3.h(i | 1));
        return iic.a;
    }
}
